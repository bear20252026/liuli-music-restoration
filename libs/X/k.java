package X;

import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* loaded from: classes.dex */
public final class k extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public int[] f7734o;

    /* renamed from: p, reason: collision with root package name */
    public int f7735p;

    /* renamed from: q, reason: collision with root package name */
    public int f7736q;

    /* renamed from: r, reason: collision with root package name */
    public int f7737r;

    /* renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f7738s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ l f7739t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f7739t = lVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        k kVar = new k(this.f7739t, interfaceC1488d);
        kVar.f7738s = obj;
        return kVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((J3.l) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00ac  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x00cd -> B:7:0x00ce). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0080 -> B:20:0x0098). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
