package G;

import N.C0346d;
import N.C0372q;
import a.AbstractC0474a;

/* renamed from: G.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0177f extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2614o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f2615p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f2616q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f2617r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f2618s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0177f(Z.o oVar, B3.a aVar, boolean z4, int i5) {
        super(2);
        this.f2617r = oVar;
        this.f2618s = aVar;
        this.f2615p = z4;
        this.f2616q = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5 = this.f2614o;
        C0372q c0372q = (C0372q) obj;
        ((Number) obj2).intValue();
        switch (i5) {
            case 0:
                int c02 = C0346d.c0(this.f2616q | 1);
                AbstractC0474a.e((Z.o) this.f2617r, (B3.a) this.f2618s, this.f2615p, c0372q, c02);
                return o3.z.f13166a;
            default:
                int c03 = C0346d.c0(this.f2616q | 1);
                AbstractC0474a.f(this.f2615p, (S0.h) this.f2617r, (P) this.f2618s, c0372q, c03);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0177f(boolean z4, S0.h hVar, P p4, int i5) {
        super(2);
        this.f2615p = z4;
        this.f2617r = hVar;
        this.f2618s = p4;
        this.f2616q = i5;
    }
}
