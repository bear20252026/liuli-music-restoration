/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.source.a
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data.source

import kotlin.jvm.functions.Function1

/**
 * 原为合成 lambda 类（jadx 单字母类名 `a`，保留不重命名）。
 *
 * 实际职责：[NeteaseSource] 两个 weapi 请求参数构造回调 + 分页页码 clamp 回调的合成分发器，
 * 实现混淆函数接口 [B3.c]（原 `B3.c`，Function1）。构造参数顺序与原字节码一致：
 * `a(obj, i5, i6, i7)`，内部字段 `o=obj / p=i5 / q=i6 / n=i7`。
 *
 * - `n == 0`：调用 [NeteaseSource.`topPlaylists$lambda$17`]（歌单列表请求参数：cat/order/limit/offset/total）；
 * - `n == 1`：调用 [NeteaseSource.`search$lambda$3`]（搜索请求参数：s/type/limit/offset）；
 * - default：把入参 `Float` 转 `Int` 后经 `coerceIn(p, q)` 夹到 `[p, q]`（原 `m4.d.q(III)I`，
 *   已裁定为 `kotlin.Int.coerceIn`，证据 `_smali/m4/d.smali:L4981-5026`、`libs/m4/d.java:L702-707`；
 *   详见 `_parallel_kt/v5/lib_map.md` §3 第 3 条消解注记），再回调外部 `o`（[B3.c]）。
 */
class a(
    private val o: Any?,
    private val p: Int,
    private val q: Int,
    private val n: Int,
) : Function1<Any?, Any?> {

    override fun invoke(obj: Any?): Any? {
        return when (n) {
            0 -> NeteaseSource.`topPlaylists$lambda$17`(o as String, p, q, obj as WeapiParams)
            1 -> NeteaseSource.`search$lambda$3`(o as String, p, q, obj as WeapiParams)
            else -> {
                // 原：((c) this.f9034o).invoke(Integer.valueOf(d.q((int) ((Float) obj).floatValue(), p, q)))
                // m4.d.q(III)I = Int.coerceIn（smali L4981-5026 clamp + 空区间抛 "Cannot coerce value to an empty range"）
                val clamped = (obj as Float).toInt().coerceIn(p, q)
                (o as Function1<Any?, Any?>).invoke(clamped)
                Unit
            }
        }
    }
}
