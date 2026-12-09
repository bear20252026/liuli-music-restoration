package s;

import s0.C1473h;
import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* renamed from: s.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1396A extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public C1473h f14198o;

    /* renamed from: p, reason: collision with root package name */
    public int f14199p;

    /* renamed from: q, reason: collision with root package name */
    public int f14200q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f14201r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C3.w f14202s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C3.w f14203t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1396A(C3.w wVar, C3.w wVar2, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14202s = wVar;
        this.f14203t = wVar2;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1396A c1396a = new C1396A(this.f14202s, this.f14203t, interfaceC1488d);
        c1396a.f14201r = obj;
        return c1396a;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1396A) create((s0.z) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0092, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3 A[EDGE_INSN: B:68:0x00c3->B:13:0x00c3 BREAK  A[LOOP:0: B:7:0x00b0->B:10:0x00c0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00b2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00a4 -> B:6:0x00a7). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.C1396A.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
