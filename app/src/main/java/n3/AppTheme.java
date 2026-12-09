/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】主题包装 AppTheme：主题模式、主题色、界面配置、内容槽
 * 【判断依据】界面文案 "海鲸蓝" "暖咖棕" "晴空蓝"
 * 【重命名】n3.AbstractC1161f → n3.AppTheme（语义推断，非原始命名）
 */
package n3;

import N.AbstractC0371p0;
import N.C0389z;
import N.U0;
import N.V;
import N.V0;
import g0.C0743u;
import g0.L;
import java.util.List;
import m3.C1104n1;
import p3.AbstractC1307o;

/* renamed from: n3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AppTheme {

    /* renamed from: a, reason: collision with root package name */
    public static final List f12780a = AbstractC1307o.W(new C1156a(L.d(4282085336L), L.d(4289251071L), "海鲸蓝"), new C1156a(L.d(4287388476L), L.d(4292920232L), "暖咖棕"), new C1156a(L.d(4283079679L), L.d(4289385215L), "晴空蓝"), new C1156a(L.d(4284116878L), L.d(4290234592L), "雾灰蓝"), new C1156a(L.d(4293954618L), L.d(4294954915L), "焦糖橙"));

    /* renamed from: b, reason: collision with root package name */
    public static final C0389z f12781b = new C0389z(new C1104n1(5), V.f5595s);

    /* renamed from: c, reason: collision with root package name */
    public static final V0 f12782c = new AbstractC0371p0(new C1104n1(6));

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v19 ??, still in use, count: 1, list:
          (r9v19 ?? I:java.lang.Object) from 0x0635: INVOKE (r117v0 ?? I:N.q), (r9v19 ?? I:java.lang.Object) VIRTUAL call: N.q.h0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:34)
        */
    public static final void a(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v19 ??, still in use, count: 1, list:
          (r9v19 ?? I:java.lang.Object) from 0x0635: INVOKE (r117v0 ?? I:N.q), (r9v19 ?? I:java.lang.Object) VIRTUAL call: N.q.h0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r113v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:237)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    public static final long b(U0 u02) {
        return ((C0743u) u02.getValue()).f9689a;
    }
}
