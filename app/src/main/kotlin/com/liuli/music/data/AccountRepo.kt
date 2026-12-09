/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】多平台账号池：Cookie 账号增删改、激活、持久化（pools_v2）
 * 【判断依据】SharedPreferences "pools_v2"、CookieAccount、PlatformAccounts
 * 【原始类名】com.liuli.music.data.AccountRepo
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import java.util.UUID

/**
 * 账号仓储。内部以 Compose [MutableState] 持有 [PlatformAccounts]，
 * 所有写操作经 [mutate] 串行化：先改内存状态、再落盘、最后刷新 State。
 */
class AccountRepo(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("liuli_accounts", Context.MODE_PRIVATE)

    private val _state: MutableState<PlatformAccounts> = mutableStateOf(load())
    val state: State<PlatformAccounts> = _state

    fun getValue(): PlatformAccounts = _state.value

    fun pool(platform: String): List<CookieAccount> = _state.value.pool(platform)

    // ---- 持久化 ----

    private fun load(): PlatformAccounts {
        val raw = prefs.getString(KEY_POOLS, null)
        if (!raw.isNullOrEmpty()) {
            val snapshot = try {
                appJson.decodeFromString(PoolSnapshot.serializer(), raw) as? PoolSnapshot
            } catch (t: Throwable) {
                null
            }
            if (snapshot != null) {
                return PlatformAccounts(snapshot.pools, snapshot.active)
            }
        }

        // 旧版本按平台单独存 cookie，首次启动时迁移进账号池
        val pools = LinkedHashMap<String, MutableList<CookieAccount>>()
        val active = LinkedHashMap<String, String>()
        for (platform in LEGACY_PLATFORMS) {
            val cookie = prefs.getString(platform, "") ?: ""
            if (cookie.isNotEmpty()) {
                val account = CookieAccount(
                    id = "legacy_$platform",
                    label = "默认账号",
                    cookie = cookie
                )
                pools[platform] = mutableListOf(account)
                active[platform] = account.id
            }
        }
        val migrated = PlatformAccounts(pools, active)
        save(migrated)
        return migrated
    }

    private fun save(accounts: PlatformAccounts) {
        val json = appJson.encodeToString(
            PoolSnapshot.serializer(),
            PoolSnapshot(accounts.pools, accounts.active)
        )
        prefs.edit().putString(KEY_POOLS, json).apply()
    }

    private fun mutate(action: (PlatformAccounts) -> PlatformAccounts) {
        val updated = action(_state.value)
        save(updated)
        _state.value = updated
    }

    // ---- 账号操作 ----

    fun activate(platform: String, id: String) {
        mutate { accounts ->
            accounts.copy(
                active = accounts.active + (platform to id)
            )
        }
    }

    /**
     * 新增账号。原方法体反编译失败（指令数较多），但注释中保留了完整 smali，
     * 据此还原：id = "acc_" + UUID；label 为空/空白时取「账号 N」；cookie 去首尾空白。
     */
    fun add(platform: String, cookie: String, label: String? = null): CookieAccount {
        val id = "acc_${UUID.randomUUID()}"
        val name = label?.takeIf { it.isNotBlank() }
            ?: "账号 ${pool(platform).size + 1}"
        val trimmedCookie = cookie.trim()
        val account = CookieAccount(id = id, label = name, cookie = trimmedCookie)
        mutate { accounts ->
            val newPool = accounts.pool(platform) + account
            val newActive = if (accounts.activeId(platform).isBlank()) {
                accounts.active + (platform to account.id)
            } else {
                accounts.active
            }
            accounts.copy(
                pools = accounts.pools + (platform to newPool),
                active = newActive
            )
        }
        return account
    }

    fun clear(platform: String) {
        mutate { accounts ->
            accounts.copy(
                pools = accounts.pools - platform,
                active = accounts.active - platform
            )
        }
    }

    fun remove(platform: String, id: String) {
        mutate { accounts ->
            val remaining = accounts.pool(platform).filterNot { it.id == id }
            val newActiveId = if (accounts.active[platform] != id) {
                accounts.active[platform]
            } else {
                remaining.firstOrNull()?.id
            }
            accounts.copy(
                pools = accounts.pools + (platform to remaining),
                active = accounts.active + (platform to (newActiveId ?: ""))
            )
        }
    }

    fun rename(platform: String, id: String, label: String) {
        mutate { accounts ->
            val updatedPool = accounts.pool(platform).map { account ->
                if (account.id == id) account.copy(label = label) else account
            }
            accounts.copy(pools = accounts.pools + (platform to updatedPool))
        }
    }

    fun set(platform: String, cookie: String) {
        val trimmed = cookie.trim()
        if (trimmed.isBlank()) {
            clear(platform)
            return
        }
        if (getValue().activeId(platform).isBlank()) {
            add(platform, trimmed)
            return
        }
        mutate { accounts ->
            val activeId = accounts.activeId(platform)
            val updatedPool = accounts.pool(platform).map { account ->
                if (account.id == activeId) {
                    account.copy(cookie = trimmed, status = "未测试")
                } else {
                    account
                }
            }
            accounts.copy(pools = accounts.pools + (platform to updatedPool))
        }
    }

    fun setStatus(platform: String, id: String, status: String) {
        mutate { accounts ->
            val updatedPool = accounts.pool(platform).map { account ->
                if (account.id == id) {
                    account.copy(status = status, lastTest = System.currentTimeMillis())
                } else {
                    account
                }
            }
            accounts.copy(pools = accounts.pools + (platform to updatedPool))
        }
    }

    companion object {
        private const val KEY_POOLS = "pools_v2"
        private val LEGACY_PLATFORMS = listOf("netease", "qq", "kugou", "kuwo")

        // ---- 跨批次桥（还原保真）：原字节码 public static synthetic 桥，Kotlin 化时被内联进实例方法而丢失。
        // 以下桥均为「纯状态变换」：入参末尾携带当前 PlatformAccounts，返回变换后的新状态，
        // 供合成 lambda 分派器 a.kt / b.kt 以 AccountRepo.x(...) 静态调用；不触碰实例 _state/落盘。
        // 签名（参数个数/顺序/类型、返回值）与 smali 描述符逐字一致，@JvmStatic 生成外层类静态方法。

        /**
         * 桥 a(String,String,PlatformAccounts):PlatformAccounts → remove$lambda$6（移除账号）。
         * 依据：_smali/com/liuli/music/data/AccountRepo.smali:L97-L105（static synthetic 桥 →
         *      remove$lambda$6 L600-L731）；调用点 a.kt:36 `AccountRepo.a(o, p, obj as PlatformAccounts)`。
         * 参数顺序 (platform, id, accounts)。语义：从该平台池过滤掉 id 命中的账号；
         * 若当前激活 id 正是被删 id，则激活位回退为剩余列表首个账号 id（无则 ""），否则保留原激活 id。
         */
        @JvmStatic
        fun a(platform: String, id: String, accounts: PlatformAccounts): PlatformAccounts {
            val remaining = accounts.pool(platform).filterNot { it.id == id }
            val activeId = accounts.active[platform]
            val newActiveId = if (activeId == id) {
                remaining.firstOrNull()?.id ?: ""
            } else {
                activeId ?: ""
            }
            return accounts.copy(
                pools = accounts.pools + (platform to remaining),
                active = accounts.active + (platform to newActiveId)
            )
        }

        /**
         * 桥 b(String,String,String,PlatformAccounts):PlatformAccounts → setStatus$lambda$11（更新账号状态）。
         * 依据：_smali/com/liuli/music/data/AccountRepo.smali:L222-L230（static synthetic 桥 →
         *      setStatus$lambda$11 L987-L1090）；调用点 b.kt:34 `AccountRepo.b(o, p, q, obj as PlatformAccounts)`。
         * 参数顺序 (platform, id, status, accounts)。语义：命中 id 的账号 copy(status=status, lastTest=当前时间)。
         */
        @JvmStatic
        fun b(platform: String, id: String, status: String, accounts: PlatformAccounts): PlatformAccounts {
            val updatedPool = accounts.pool(platform).map { account ->
                if (account.id == id) {
                    account.copy(status = status, lastTest = System.currentTimeMillis())
                } else {
                    account
                }
            }
            return accounts.copy(pools = accounts.pools + (platform to updatedPool))
        }

        /**
         * 桥 c(String,String,PlatformAccounts):PlatformAccounts → activate$lambda$7（激活账号）。
         * 依据：_smali/com/liuli/music/data/AccountRepo.smali:L232-L240（static synthetic 桥 →
         *      activate$lambda$7 L107-L135）；调用点 a.kt:37 `AccountRepo.c(o, p, obj as PlatformAccounts)`。
         * 参数顺序 (platform, id, accounts)。语义：active 映射写入 platform→id（pools 保持不变）。
         */
        @JvmStatic
        fun c(platform: String, id: String, accounts: PlatformAccounts): PlatformAccounts =
            accounts.copy(active = accounts.active + (platform to id))

        /**
         * 桥 e(String,String,String,PlatformAccounts):PlatformAccounts → set$lambda$13（更新激活账号 Cookie）。
         * 依据：_smali/com/liuli/music/data/AccountRepo.smali:L336-L344（static synthetic 桥 →
         *      set$lambda$13 L884-L985）；调用点 b.kt:35 `AccountRepo.e(o, p, q, obj as PlatformAccounts)`。
         * 参数顺序 (platform, activeId, cookie, accounts)。语义：命中 activeId 的账号 copy(cookie=cookie,
         * status="未测试")，lastTest 保持原值（smali mask=0x13 中 lastTest 位为默认）。
         */
        @JvmStatic
        fun e(platform: String, activeId: String, cookie: String, accounts: PlatformAccounts): PlatformAccounts {
            val updatedPool = accounts.pool(platform).map { account ->
                if (account.id == activeId) {
                    account.copy(cookie = cookie, status = "未测试")
                } else {
                    account
                }
            }
            return accounts.copy(pools = accounts.pools + (platform to updatedPool))
        }

        /**
         * 桥 f(String,String,String,PlatformAccounts):PlatformAccounts → rename$lambda$9（重命名账号）。
         * 依据：_smali/com/liuli/music/data/AccountRepo.smali:L346-L354（static synthetic 桥 →
         *      rename$lambda$9 L733-L834）；调用点 b.kt:33 `AccountRepo.f(o, p, q, obj as PlatformAccounts)`。
         * 参数顺序 (platform, id, label, accounts)。语义：命中 id 的账号 copy(label=label)，其余字段不变。
         */
        @JvmStatic
        fun f(platform: String, id: String, label: String, accounts: PlatformAccounts): PlatformAccounts {
            val updatedPool = accounts.pool(platform).map { account ->
                if (account.id == id) account.copy(label = label) else account
            }
            return accounts.copy(pools = accounts.pools + (platform to updatedPool))
        }

        fun cookieValue(cookie: String, key: String): String? {
            val token = cookie.split(';')
                .map { it.trim() }
                .firstOrNull { it.startsWith("$key=") }
                ?: return null
            val value = token.substringAfter('=', token)
            return value.takeIf { it.isNotEmpty() }
        }

        fun neteaseCsrf(cookie: String): String = cookieValue(cookie, "__csrf") ?: ""

        fun qqUin(cookie: String): String? {
            val raw = cookieValue(cookie, "uin") ?: cookieValue(cookie, "p_uin") ?: return null
            // K3/o.B0 即 removePrefix：先经 K3/v.g0（=startsWith）判断是否以 str2 开头，
            // 命中则返回 str.substring(str2.length())，否则原样返回。
            // 依据：libs/K3/o.java:L28-L36（B0 实现）；K3.v.g0=startsWith（已确认映射）；
            //      app/src/main/java/com/liuli/music/data/AccountRepo.java:L94（调用 o.B0(cookieValue, "o")）。
            val uin = raw.removePrefix("o")
            return uin.takeIf { it.isNotEmpty() }
        }
    }
}
