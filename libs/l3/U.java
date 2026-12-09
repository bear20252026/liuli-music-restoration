package l3;

import N.C0346d;
import N.C0372q;
import m3.NowPlayingScreen;
import m3.C1077e1;

/* loaded from: classes.dex */
public final /* synthetic */ class U implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11153n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f11154o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Z.o f11155p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.a f11156q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f11157r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f11158s;

    public /* synthetic */ U(Object obj, boolean z4, Z.o oVar, B3.a aVar, int i5, int i6) {
        this.f11153n = i6;
        this.f11158s = obj;
        this.f11154o = z4;
        this.f11155p = oVar;
        this.f11156q = aVar;
        this.f11157r = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11153n) {
            case 0:
                ((Integer) obj2).getClass();
                int c02 = C0346d.c0(this.f11157r | 1);
                Z.o oVar = this.f11155p;
                B3.a aVar = this.f11156q;
                w0.f((String) this.f11158s, this.f11154o, oVar, aVar, (C0372q) obj, c02);
                return o3.z.f13166a;
            default:
                ((Integer) obj2).getClass();
                int c03 = C0346d.c0(this.f11157r | 1);
                Z.o oVar2 = this.f11155p;
                B3.a aVar2 = this.f11156q;
                NowPlayingScreen.r((C1077e1) this.f11158s, this.f11154o, oVar2, aVar2, (C0372q) obj, c03);
                return o3.z.f13166a;
        }
    }
}
