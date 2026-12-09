package C;

import z0.C1823i0;

/* loaded from: classes.dex */
public final class H extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f723o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f724p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f725q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f726r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(C0081j0 c0081j0, e0.o oVar, boolean z4) {
        super(0);
        this.f725q = c0081j0;
        this.f726r = oVar;
        this.f724p = z4;
    }

    @Override // B3.a
    public final Object a() {
        z0.K0 k02;
        switch (this.f723o) {
            case 0:
                boolean z4 = !this.f724p;
                C0081j0 c0081j0 = (C0081j0) this.f725q;
                if (!c0081j0.b()) {
                    ((e0.o) this.f726r).b();
                } else if (z4 && (k02 = c0081j0.f917c) != null) {
                    ((C1823i0) k02).b();
                }
                return Boolean.TRUE;
            default:
                if (this.f724p) {
                    F2.e eVar = (F2.e) this.f725q;
                    eVar.getClass();
                    String str = (String) this.f726r;
                    C3.l.f(str, "key");
                    eVar.f2486a.c(str);
                }
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(boolean z4, F2.e eVar, String str) {
        super(0);
        this.f724p = z4;
        this.f725q = eVar;
        this.f726r = str;
    }
}
