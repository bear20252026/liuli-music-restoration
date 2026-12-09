// 手写签名桩（WD 批加固，compile.sh 不清理本目录）。
// i0.g 在 libs/ 无 .java（libs/i0/ 仅有 AbstractC0810c/AbstractC0812e/C0808a/C0809b/C0813f/C0814g/C0815h/InterfaceC0811d），
// 证据为 _smali/i0/g.smali L1-L20：
//   L1  .class public final Li0/g;
//   L2  .super Li0/e;
//   L7  .field public static final a:Li0/g;
//   L11-L20 <clinit>：new-instance Li0/g; invoke-direct Object.<init>; sput-object v0, Li0/g;->a:Li0/g;
// h.kt:66 以 `i0.g.a` 作为 canvas.R(...) 的第 5 个实参。
// 仅补签名：静态字段 a 不写初始化器（桩禁止返回假常量；运行期无实现）。
package i0;

public final class g extends e {
    public static final g a;
}
