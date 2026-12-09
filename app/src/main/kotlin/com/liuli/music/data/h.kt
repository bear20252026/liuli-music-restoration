/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.h
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import kotlin.jvm.functions.Function1

/**
 * 合成 lambda 分派器（原 `h implements Function1`，即 Function1）。
 *
 * 按构造参数 `n` 分派两个互不相关的目标：
 * - `n = 0` → `LibraryRepo.addListen$lambda$23(o, libraryData)`（记录一次听歌，`o` 为时间戳 long）；
 * - `default` → Compose Canvas 绘制 lambda（入参为 `i0.InterfaceC0811d`，原字节码标注 `$this$Canvas`）：
 *   按画布尺寸生成四个角的矩形 `Offset`，循环调用 `R(...)`（画圆角矩形/背景）与
 *   `I(...)`（画高光/描边），颜色经 Compose `Color.copy(alpha=...)` 构造
 *   （原 `g0.C0743u.c(alpha,color)`；`g0.C0743u` 即 `androidx.compose.ui.graphics.Color`，
 *   证据 `_smali/g0/u.smali:L186-210`、`libs/g0/C0743u.java:L81-223`，详见 lib_map §3 第 5 条）。
 *
 * 字段 `o` 为 long（听歌时间戳或绘制用颜色/尺寸参数），`n` 为分支号。
 *
 * 原为编译器合成的 lambda 类；`default` 分支本质是 UI 绘制代码，因混淆的 Canvas 成员
 * 与 `$default` 位掩码无法完全还原，保留 FQN 占位。
 */
class h(
    private val o: Long,
    private val n: Int,
) : Function1<Any?, Any?> {

    override fun invoke(obj: Any?): Any? = when (n) {
        // 依据 h.smali :pswitch_c4（packed-switch case0）：LibraryRepo.f(o:J, data)。
        // 该静态桥在 LibraryRepo.kt 已内联为 addListen 实例方法，LibraryRepo.kt 非 WD 清单，见回执。
        0 -> LibraryRepo.f(o, obj as LibraryData)

        else -> {
            val canvas = obj as i0.InterfaceC0811d // $this$Canvas（Compose Canvas 混淆类型）
            val scale = canvas.B(3.2f)
            // h.smali L51-L55：const/4 v1,0x3 后 int-to-float 再 invoke-interface T0/b.B(F)F，
            // 即源码为 int 字面量经加宽转 float；Kotlin 不做 Int→Float 隐式加宽，显式 toFloat() 等价。
            val inset = canvas.B(3.toFloat())
            val size = canvas.d()
            val width = f0.C0702f.d(size)
            val height = f0.C0702f.b(size)
            // h.smali default 分支用 new f0/c + e3/d.r(x,y) 构造四个角点（f0/c 即混淆 Offset）。
            // 公开 Compose Offset 只有 (Float,Float) 构造，packedValue 为 internal，故直接用两浮点构造，
            // 与 e3.d.r 打包再解包等价；坐标经 rect.x/rect.y 取回。
            val rects = listOf(
                Offset(inset, inset),
                Offset(width - inset, inset),
                Offset(inset, height - inset),
                Offset(width - inset, height - inset),
            )
            for (rect in rects) {
                val x = rect.x
                val y = rect.y
                // 首次绘制对应 Canvas.R 的 $default 桥 i0/d.l0（h.smali 循环内 g0/u.c(0.55f,o) 后
                // invoke-static/range i0/d.l0）；R 第 4 参为打包坐标 long，用 e3.d.r(x,y) 还原。
                canvas.R(
                    Color(o.toULong()).copy(alpha = 0.55f).value.toLong(),
                    scale,
                    e3.d.r(x, y),
                    1.0f,
                    // R 第 5 参类型为 i0.AbstractC0812e（= smali Li0/e;，见 i0/d.smali L694 R 描述符）。
                    // 真实赋值路径：h.smali L166-L176 以 mask=0x78 调 i0/d.l0 桥；l0 内 mask bit4(0x10) 置位时
                    // （i0/d.smali L476-L482）执行 sget-object Li0/g;->a:Li0/g; 作为 R 的 i0/e 实参。
                    // 运行时单例 i0.g.a 在 jadx 桩中即 i0.C0814g.f9978a（libs/i0/C0814g.java 注释
                    // “renamed from: i0.g”，extends AbstractC0812e），故用该生成桩单例满足类型；
                    // 不向手写桩 i0.e/i0.g 编造 extends（_smali/i0/e.smali L2 明确 .super Ljava/lang/Object;）。
                    i0.C0814g.f9978a,
                    null,
                    3,
                )
                val half = 0.55f * scale
                // 第二次绘制对应 Canvas.I 的 $default 桥 i0/d.T：smali 用 f0/c.d/e 从打包 long 取 x/y，
                // 再 e3/d.r(x±half, y±half) 打包；这里直接用 rect.x/rect.y 等价计算。
                canvas.I(
                    Color.Black.copy(alpha = 0.28f).value.toLong(),
                    e3.d.r(x - half, y - half),
                    e3.d.r(x + half, y + half),
                    1.2f,
                    0,
                    1.0f,
                    null,
                    3,
                )
            }
            Unit
        }
    }
}
