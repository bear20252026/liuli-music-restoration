package k3;

import N.C0346d;
import N.C0372q;
import e1.AbstractC0672c;
import m3.NowPlayingScreen;
import v.AbstractC1557c;

/* renamed from: k3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0913c implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10854n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.a f10855o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f10856p;

    public /* synthetic */ C0913c(B3.a aVar, int i5, int i6) {
        this.f10854n = i6;
        this.f10855o = aVar;
        this.f10856p = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5 = this.f10854n;
        C0372q c0372q = (C0372q) obj;
        ((Integer) obj2).intValue();
        switch (i5) {
            case 0:
                MainScreen.c(this.f10855o, c0372q, C0346d.c0(this.f10856p | 1));
                return o3.z.f13166a;
            case 1:
                MainScreen.c(this.f10855o, c0372q, C0346d.c0(this.f10856p | 1));
                return o3.z.f13166a;
            case 2:
                l3.w0.v(this.f10855o, c0372q, C0346d.c0(this.f10856p | 1));
                return o3.z.f13166a;
            case 3:
                l3.w0.m(this.f10855o, c0372q, C0346d.c0(this.f10856p | 1));
                return o3.z.f13166a;
            case 4:
                l3.w0.n(this.f10855o, c0372q, C0346d.c0(this.f10856p | 1));
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                l3.w0.r(this.f10855o, c0372q, C0346d.c0(this.f10856p | 1));
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                NowPlayingScreen.h(this.f10855o, c0372q, C0346d.c0(this.f10856p | 1));
                return o3.z.f13166a;
            case 7:
                NowPlayingScreen.h(this.f10855o, c0372q, C0346d.c0(this.f10856p | 1));
                return o3.z.f13166a;
            default:
                AbstractC0672c.c(this.f10855o, c0372q, C0346d.c0(this.f10856p | 1));
                return o3.z.f13166a;
        }
    }
}
