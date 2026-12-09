package m3;

import N.InterfaceC0341a0;
import java.util.List;

/* renamed from: m3.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1105o implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12483n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f12484o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f12485p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f12486q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f12487r;

    public /* synthetic */ C1105o(Object obj, Object obj2, Object obj3, InterfaceC0341a0 interfaceC0341a0, int i5) {
        this.f12483n = i5;
        this.f12484o = obj;
        this.f12485p = obj2;
        this.f12486q = obj3;
        this.f12487r = interfaceC0341a0;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v72 ??, still in use, count: 1, list:
          (r2v72 ?? I:java.lang.Object) from 0x00ff: INVOKE (r1v8 ?? I:N.q), (r2v72 ?? I:java.lang.Object) VIRTUAL call: N.q.h0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:34)
        */
    @Override // B3.e
    public final java.lang.Object invoke(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v72 ??, still in use, count: 1, list:
          (r2v72 ?? I:java.lang.Object) from 0x00ff: INVOKE (r1v8 ?? I:N.q), (r2v72 ?? I:java.lang.Object) VIRTUAL call: N.q.h0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r33v0 ??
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

    public C1105o(List list, B3.c cVar, Object obj, B3.c cVar2) {
        this.f12483n = 0;
        this.f12484o = list;
        this.f12485p = cVar;
        this.f12487r = obj;
        this.f12486q = cVar2;
    }
}
