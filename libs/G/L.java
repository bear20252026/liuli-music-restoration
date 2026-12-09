package G;

import N.C0346d;
import N.C0372q;
import w0.AbstractC1629X;

/* loaded from: classes.dex */
public final class L extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2537o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Z.o f2538p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.e f2539q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f2540r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ L(Z.o oVar, B3.e eVar, int i5, int i6) {
        super(2);
        this.f2537o = i6;
        this.f2538p = oVar;
        this.f2539q = eVar;
        this.f2540r = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5 = this.f2537o;
        C0372q c0372q = (C0372q) obj;
        ((Number) obj2).intValue();
        switch (i5) {
            case 0:
                int c02 = C0346d.c0(this.f2540r | 1);
                J2.a.v(this.f2538p, (V.a) this.f2539q, c0372q, c02);
                return o3.z.f13166a;
            case 1:
                int c03 = C0346d.c0(this.f2540r | 1);
                m4.d.c(this.f2538p, (V.a) this.f2539q, c0372q, c03);
                return o3.z.f13166a;
            default:
                AbstractC1629X.b(this.f2538p, this.f2539q, c0372q, C0346d.c0(this.f2540r | 1));
                return o3.z.f13166a;
        }
    }
}
