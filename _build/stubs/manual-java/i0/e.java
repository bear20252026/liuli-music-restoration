// 手写签名桩（WD 批加固，compile.sh 不清理本目录）。
// i0.e 在 libs/ 与 app/src/main/java 均无 .java；证据 _smali/i0/e.smali L1-L3：
//   .class public abstract Li0/e;
//   .super Ljava/lang/Object;
// 即空标记抽象类（无任何字段/方法）。补它仅为让 i0.g 的真实 extends 链可解析；data 层不直接访问 i0.e 成员。
package i0;

public abstract class e {
}
