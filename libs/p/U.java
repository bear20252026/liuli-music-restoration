package p;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class U extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public V3.c f13279n;

    /* renamed from: o, reason: collision with root package name */
    public C1245d0 f13280o;

    /* renamed from: p, reason: collision with root package name */
    public int f13281p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1245d0 f13282q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f13283r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ v0 f13284s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1233B f13285t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(Object obj, InterfaceC1233B interfaceC1233B, C1245d0 c1245d0, v0 v0Var, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13282q = c1245d0;
        this.f13283r = obj;
        this.f13284s = v0Var;
        this.f13285t = interfaceC1233B;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        v0 v0Var = this.f13284s;
        return new U(this.f13283r, this.f13285t, this.f13282q, v0Var, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((U) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x019c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x018f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9 A[RETURN] */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p.U.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
