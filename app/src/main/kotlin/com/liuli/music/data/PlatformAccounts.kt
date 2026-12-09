/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.PlatformAccounts
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

/**
 * 各音源平台账号池与当前激活账号（原 `PlatformAccounts`，纯 POJO，无序列化器）。
 *
 * 字段顺序与主构造一致：pools / active；原无参构造等价于二者均为空 Map。
 * 原 `WhenMappings` 枚举 switch 还原为 [isLogged] 的 `when` 表达式；
 * `e4.l.x()` / `e4.l.q(...)` 集合工厂还原为 [buildList]。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
data class PlatformAccounts(
    /** 平台标识 -> 该平台的账号列表 */
    val pools: Map<String, List<CookieAccount>> = emptyMap(),
    /** 平台标识 -> 当前激活账号 id */
    val active: Map<String, String> = emptyMap(),
) {
    /** 全部平台账号总数（原 `accountCount()`） */
    fun accountCount(): Int = pools.values.sumOf { it.size }

    /** 取指定平台的账号池，缺失时返回空列表（原 `pool(String)`） */
    fun pool(platform: String): List<CookieAccount> = pools[platform] ?: emptyList()

    /**
     * 当前激活账号的 Cookie（原 `activeCookie(String)`）。
     * 先按 [activeId] 在池中匹配账号，匹配不到或 Cookie 为空时返回空串。
     */
    fun activeCookie(platform: String): String {
        val account = pool(platform).firstOrNull { it.id == activeId(platform) }
        return account?.cookie ?: ""
    }

    /**
     * 当前激活账号 id（原 `activeId(String)`）。
     * 优先取池中 id 等于 `active[platform]` 的账号；否则取池中第一个账号；都没有时返回空串。
     */
    fun activeId(platform: String): String {
        val matched = pool(platform).firstOrNull { it.id == active[platform] }
        if (matched != null) {
            return matched.id
        }
        val first = pool(platform).firstOrNull()
        return first?.id ?: ""
    }

    /**
     * 按请求 host 推断平台并返回其激活 Cookie（原 `cookieFor(String)`）。
     * 域名后缀匹配（原 `v.Y(false, ...)` 即 endsWith）优先于包含匹配；
     * Cookie 为 null 或空白时返回 null。
     */
    fun cookieFor(host: String): String? {
        val cookie = when {
            host.endsWith("163.com") || host.endsWith("163cn.tv") -> activeCookie("netease")
            host.contains("qq.com") -> activeCookie("qq")
            host.contains("kugou.com") -> activeCookie("kugou")
            host.contains("kuwo.cn") -> activeCookie("kuwo")
            host.contains("bilibili.com") -> activeCookie("bilibili")
            else -> null
        }
        return cookie?.takeIf { it.isNotBlank() }
    }

    /** 网易云激活 Cookie（原 `getNetease()`） */
    val netease: String
        get() = activeCookie("netease")

    /** QQ 音乐激活 Cookie（原 `getQq()`） */
    val qq: String
        get() = activeCookie("qq")

    /** 酷狗激活 Cookie（原 `getKugou()`） */
    val kugou: String
        get() = activeCookie("kugou")

    /** 酷我激活 Cookie（原 `getKuwo()`） */
    val kuwo: String
        get() = activeCookie("kuwo")

    /**
     * 指定音源是否已登录（原 `isLogged(Source)`）。
     * 仅网易云/QQ/酷狗/酷我/B站五家参与判定，对应激活 Cookie 非空白即已登录；
     * 其余音源（含汽水、本地等）原字节码直接返回 false。
     */
    fun isLogged(source: Source): Boolean = when (source) {
        Source.NETEASE -> activeCookie("netease").isNotBlank()
        Source.QQ -> activeCookie("qq").isNotBlank()
        Source.KUGOU -> activeCookie("kugou").isNotBlank()
        Source.KUWO -> activeCookie("kuwo").isNotBlank()
        Source.BILIBILI -> activeCookie("bilibili").isNotBlank()
        else -> false
    }

    /** 已登录平台数量（原 `loggedPlatforms()`） */
    fun loggedPlatforms(): Int = loggedSources().size

    /** 已登录音源列表，顺序固定为网易云、QQ、酷狗、酷我、B站（原 `loggedSources()`） */
    fun loggedSources(): List<Source> = buildList {
        if (activeCookie("netease").isNotBlank()) add(Source.NETEASE)
        if (activeCookie("qq").isNotBlank()) add(Source.QQ)
        if (activeCookie("kugou").isNotBlank()) add(Source.KUGOU)
        if (activeCookie("kuwo").isNotBlank()) add(Source.KUWO)
        if (activeCookie("bilibili").isNotBlank()) add(Source.BILIBILI)
    }
}
