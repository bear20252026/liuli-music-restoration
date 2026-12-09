package l3;

import f0.C0702f;
import g0.C0743u;
import i0.C0814g;
import i0.C0815h;
import i0.InterfaceC0811d;
import n3.C1159d;

/* renamed from: l3.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0977t implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11347n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1159d f11348o;

    public /* synthetic */ C0977t(C1159d c1159d, int i5) {
        this.f11347n = i5;
        this.f11348o = c1159d;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f11347n) {
            case 0:
                g0.O o5 = (g0.O) obj;
                C3.l.f(o5, "$this$graphicsLayer");
                o5.i(1.25f);
                o5.k(1.25f);
                o5.b(this.f11348o.f12768a ? 0.75f : 0.55f);
                return o3.z.f13166a;
            default:
                InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
                C3.l.f(interfaceC0811d, "$this$Canvas");
                float c5 = C0702f.c(interfaceC0811d.d()) / 2.0f;
                interfaceC0811d.R(C0743u.c(0.55f, C0743u.f9683c), c5 * 0.22f, (r19 & 4) != 0 ? interfaceC0811d.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : new C0815h(4.0f, 0.0f, 0, 0, 30), null, 3);
                interfaceC0811d.R(g0.L.c(1140850688), c5 * 0.14f, (r19 & 4) != 0 ? interfaceC0811d.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : null, null, 3);
                interfaceC0811d.R(g0.L.d(this.f11348o.f12768a ? 4279506980L : 4294112762L), c5 * 0.1f, (r19 & 4) != 0 ? interfaceC0811d.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : null, null, 3);
                return o3.z.f13166a;
        }
    }
}
