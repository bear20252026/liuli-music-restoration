package G;

import f1.AbstractC0703a;
import g0.C0730g;
import g0.C0735l;
import h1.C0792h;
import i0.C0809b;
import i0.C0814g;

/* renamed from: G.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0178g extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.a f2619o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f2620p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0730g f2621q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0735l f2622r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0178g(B3.a aVar, boolean z4, C0730g c0730g, C0735l c0735l) {
        super(1);
        this.f2619o = aVar;
        this.f2620p = z4;
        this.f2621q = c0730g;
        this.f2622r = c0735l;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        y0.F f5 = (y0.F) obj;
        f5.b();
        if (((Boolean) this.f2619o.a()).booleanValue()) {
            boolean z4 = this.f2620p;
            C0735l c0735l = this.f2622r;
            C0730g c0730g = this.f2621q;
            if (z4) {
                C0809b c0809b = f5.f16988n;
                long Y4 = c0809b.Y();
                B2.C c5 = c0809b.f9974o;
                long P4 = c5.P();
                c5.I().n();
                try {
                    ((C0792h) c5.f450o).v(-1.0f, 1.0f, Y4);
                    f5.F(c0730g, 0L, 1.0f, C0814g.f9978a, c0735l, 3);
                } finally {
                    AbstractC0703a.o(c5, P4);
                }
            } else {
                f5.F(c0730g, 0L, 1.0f, C0814g.f9978a, c0735l, 3);
            }
        }
        return o3.z.f13166a;
    }
}
