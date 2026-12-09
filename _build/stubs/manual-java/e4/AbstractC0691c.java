// 手写签名桩（WD 批加固，compile.sh 不清理本目录）。
// e4.AbstractC0691c 在 libs/ 与 app/src/main/java 均无独立 .java（R8 合并/缺失），
// 但它被真实证据点名：
//   - libs/e4/z.java:69   public final void d(String str, AbstractC0691c abstractC0691c)
//   - libs/e4/n.java:9   public final class n extends AbstractC0691c
//   - libs/e4/B.java:4    public final class B extends AbstractC0691c
// 即 okhttp3 RequestBody 形态的抽象基类（e4.n=FormBody、e4.B=RequestBody）。
// 仅补一个空抽象类作为类型锚点，使 e4.z.d 形参可解析、e4.n/e4.B 可作为其子类型传入；
// 不编造任何方法（data 层只经 e4.z.d(String, e4.n/e4.B) 使用，不直接调用 AbstractC0691c 成员）。
package e4;

public abstract class AbstractC0691c {
}
