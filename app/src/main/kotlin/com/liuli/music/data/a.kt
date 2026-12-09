/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.a
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import kotlin.jvm.functions.Function1

/**
 * 合成 lambda 分派器（原 `a implements B3.c`，即 Function1）。
 *
 * 按构造参数 `n` 分派账号仓库的两个变更 lambda（依据 a.smali invoke packed-switch）：
 * - `n = 0` → `AccountRepo.a(o, p, accounts)`（:pswitch_21，桥转 remove$lambda$6，移除账号）；
 * - `n = 1` → `AccountRepo.c(o, p, accounts)`（:pswitch_16，桥转 activate$lambda$7，激活账号）；
 * - `default` → `new m3.D1(o, p)`（UI 动作/导航；原字节码在 default 分支对入参做 `$this$viewModel` 判空）。
 *
 * 字段 `o`/`p` 为两个 String（账号标识、平台或 Cookie 键等）。
 *
 * 注：AccountRepo.a/c 为 public static 合成桥，当前 AccountRepo.kt（非 WD 清单）已把逻辑内联进
 * 实例方法而未保留桥，故这两处 unresolved 属跨批次内联桥缺失，详见 WD 回执。
 */
class a(
    private val o: String,
    private val n: Int,
    private val p: String,
) : Function1<Any?, Any?> {

    override fun invoke(obj: Any?): Any? = when (n) {
        // 依据 a.smali invoke 的 packed-switch（case0→:pswitch_21、case1→:pswitch_16，
        // default 顺序落到 new m3.D1(o,p)）：case0 调 AccountRepo.a、case1 调 AccountRepo.c。
        // 这两个 public static 合成桥在 AccountRepo.kt 已被内联进实例方法，当前源集未声明；
        // AccountRepo.kt 不在 WD 可改清单，属跨批次内联桥缺失（见回执），此处按 smali 保留真实 FQN。
        0 -> AccountRepo.a(o, p, obj as PlatformAccounts)
        1 -> AccountRepo.c(o, p, obj as PlatformAccounts)
        else -> m3.D1(o, p)
    }
}
