/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.SettingsRepo
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * 设置仓库（原 `SettingsRepo`）。
 *
 * 用 `SharedPreferences("settings")` 持久化 `AppSettings` 的 JSON，内存中以
 * `MutableStateFlow` 持有当前值，`update` 采用
 * CAS 自旋（原 `do { value = state.value } while (!state.compareAndSet(value, block(value)))`）
 * 后写回 JSON。
 *
 * 说明：本类**没有** suspend 函数，也不存在 `SettingsRepo$*.java` 状态机内部类；
 * `addSearchHistory` 通过 `update { ... }` 传入 lambda（原 `new L2.D(keyword, 4)`
 * 合成类，其函数体即静态方法 `addSearchHistory$lambda$3`）。
 */
class SettingsRepo(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences("settings", 0)

    // 依据：app/src/main/java/com/liuli/music/data/SettingsRepo.java:L34-L36；
    //      _smali/Q3/z.smali:L2-L7；_smali/Q3/T.smali:L2-L8；_smali/Q3/B.smali:L2-L8。
    private val _state: MutableStateFlow<AppSettings>
    private val state: StateFlow<AppSettings>

    init {
        val initial = MutableStateFlow(load())
        _state = initial
        state = initial.asStateFlow()
    }

    /** 暴露只读状态流（原 `getState()`，返回 `StateFlow`）。 */
    fun getState(): StateFlow<AppSettings> = state

    /** 当前设置快照（原 `getValue()`）。 */
    fun getValue(): AppSettings = _state.value

    /**
     * 以 lambda 变换当前设置并 CAS 提交，成功后持久化到 SharedPreferences。
     * 原 `update(Function1 block)`：`block.invoke(current)` 产出新值，`compareAndSet(old,new)` 为 CAS。
     */
    fun update(block: (AppSettings) -> AppSettings) {
        val flow = _state
        while (true) {
            val current = flow.value
            val next = block(current)
            if (flow.compareAndSet(current, next)) {
                break
            }
        }
        prefs.edit()
            .putString("json", appJson.encodeToString(AppSettings.Companion.serializer(), flow.value))
            .apply()
    }

    /**
     * 追加搜索历史（原 `addSearchHistory(String)`）。
     * 原 `addSearchHistory$lambda$3` 的位掩码 copy 已惯用化为 data class `copy`：
     * 先剔除与关键词相同的旧记录，再把关键词置于队首，截取前 15 条。
     */
    fun addSearchHistory(keyword: String) {
        update { current: AppSettings ->
            val filtered = current.searchHistory.filterNot { it == keyword }
            val merged = listOf(keyword) + filtered
            current.copy(searchHistory = merged.take(15))
        }
    }

    /**
     * 从 SharedPreferences 读取并做旧版本迁移（原 `load()`）。
     * - 无 JSON：返回 `AppSettings()`（原字节码显式传入 43 个默认值，等价于无参构造）；
     * - 解码失败：吞异常回退默认值（原 `e3.d.J(th)`）；
     * - 未自定义播放音质且当前非 HIRES：提升为 [Quality.HIRES]；
     * - JSON 中缺少 `uiPreset` 键：标记 `uiCustomized = true`（旧版数据迁移）。
     */
    private fun load(): AppSettings {
        val json = prefs.getString("json", null)
        if (json == null) {
            return AppSettings()
        }
        val parsed: AppSettings? = try {
            appJson.decodeFromString<AppSettings>(json)
        } catch (t: Throwable) {
            // 原 e3.d.J(th)：解码异常被吞掉，走默认设置
            null
        }
        if (parsed == null) {
            return AppSettings()
        }
        var settings = parsed
        if (!settings.playQualityCustomized && settings.playQuality != Quality.HIRES) {
            settings = settings.copy(playQuality = Quality.HIRES)
        }
        return if (json.contains("uiPreset")) {
            settings
        } else {
            settings.copy(uiCustomized = true)
        }
    }
}
