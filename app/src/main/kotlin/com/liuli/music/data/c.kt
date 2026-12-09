/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.c
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import kotlin.jvm.functions.Function0

/**
 * 无参工厂分派器（原 `c implements B3.a`，即 Function0）。
 *
 * 按构造参数 `n` 调用 15 个数据/枚举类的无参静态工厂 `a()`（多为默认实例或
 * `values()`/Companion 入口），用于按索引惰性取默认模型：
 *
 * 0=AppIconPack、1=BaseStyle、2=DownloadRepo、3=HomeBlock、4=IconPack、
 * 5=MiniStyle、6=NavStyle、7=OriginTag、8=PlayerShortcut、9=PlayerStyle、
 * 10=Quality、11=RepeatMode、12=Source、13=ThemeMode、default=UiPreset。
 *
 * 原 Java 中 case 5/6/9/10 的标签写作 `v.AbstractC1557c.f15657f` 等混淆常量，
 * 其值即 5/6/9/10，这里直接用字面量。
 *
 * 原为编译器合成的 lambda 类；惯用等价写法为 `when (n) { ... }` 工厂函数。
 */
class c(private val n: Int) : Function0<Any?> {

    override fun invoke(): Any? = when (n) {
        // 依据 c.smali packed-switch（case0..13 + default）：各枚举/模型类的静态合成
        // `a()LW3/a;` 实际是 @Serializable 生成的 KSerializer（W3/a = kotlinx.serialization
        // KSerializer，见 _smali/W3/a.smali 的 deserialize/serialize/getDescriptor），
        // 方法体转调 `_init_$_anonymous_()`（a4/S.d(name, values) 枚举序列化器）。
        // Kotlin 序列化插件在同模块编译时生成 `X.serializer()`，与此等价。
        0 -> AppIconPack.serializer()
        1 -> BaseStyle.serializer()
        // case2 在 c.smali 中走 DownloadRepo.a()Lo3/z; → openOutput$lambda$22()，
        // 仅返回 o3.z.a 哨兵（W2 已裁定 o3.z.f13166a ≡ Unit），故此处返回 Unit。
        2 -> Unit
        3 -> HomeBlock.serializer()
        4 -> IconPack.serializer()
        5 -> MiniStyle.serializer()
        6 -> NavStyle.serializer()
        7 -> OriginTag.serializer()
        8 -> PlayerShortcut.serializer()
        9 -> PlayerStyle.serializer()
        10 -> Quality.serializer()
        11 -> RepeatMode.serializer()
        12 -> Source.serializer()
        13 -> ThemeMode.serializer()
        else -> UiPreset.serializer()
    }
}
