package C;

import f0.C0699c;
import z0.C1823i0;

/* loaded from: classes.dex */
public final class D extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0081j0 f686o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ e0.o f687p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f688q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f689r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ G.P f690s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ N0.s f691t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(C0081j0 c0081j0, e0.o oVar, boolean z4, boolean z5, G.P p4, N0.s sVar) {
        super(1);
        this.f686o = c0081j0;
        this.f687p = oVar;
        this.f688q = z4;
        this.f689r = z5;
        this.f690s = p4;
        this.f691t = sVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        z0.K0 k02;
        long j5 = ((C0699c) obj).f9515a;
        boolean z4 = !this.f688q;
        C0081j0 c0081j0 = this.f686o;
        if (!c0081j0.b()) {
            this.f687p.b();
        } else if (z4 && (k02 = c0081j0.f917c) != null) {
            ((C1823i0) k02).b();
        }
        if (c0081j0.b() && this.f689r) {
            if (c0081j0.a() != W.f825o) {
                R0 d5 = c0081j0.d();
                if (d5 != null) {
                    int a5 = this.f691t.a(d5.b(j5, true));
                    c0081j0.f934t.invoke(N0.y.a((N0.y) c0081j0.f918d.f1834o, null, J2.a.w(a5, a5), 5));
                    if (c0081j0.f915a.f1017a.f2873a.length() > 0) {
                        c0081j0.f925k.setValue(W.f826p);
                    }
                }
            } else {
                this.f690s.g(new C0699c(j5));
            }
        }
        return o3.z.f13166a;
    }
}
