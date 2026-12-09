package G;

import r.C1377k;

/* loaded from: classes.dex */
public final class U extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2582o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ r.n f2583p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ P f2584q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U(r.n nVar, P p4, int i5) {
        super(0);
        this.f2582o = i5;
        this.f2583p = nVar;
        this.f2584q = p4;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f2582o) {
            case 0:
                this.f2584q.f();
                this.f2583p.f14041a.setValue(C1377k.f14039a);
                return o3.z.f13166a;
            case 1:
                this.f2584q.d(false);
                this.f2583p.f14041a.setValue(C1377k.f14039a);
                return o3.z.f13166a;
            case 2:
                this.f2584q.n();
                this.f2583p.f14041a.setValue(C1377k.f14039a);
                return o3.z.f13166a;
            default:
                this.f2584q.o();
                this.f2583p.f14041a.setValue(C1377k.f14039a);
                return o3.z.f13166a;
        }
    }
}
