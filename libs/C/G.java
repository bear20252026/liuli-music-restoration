package C;

import H0.C0205f;
import N.C0372q;
import r.C1368b;

/* loaded from: classes.dex */
public final class G extends C3.m implements B3.f {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f715o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f716p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f717q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f718r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f719s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f720t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(int i5, Object obj, Object obj2, Object obj3, Object obj4, boolean z4) {
        super(3);
        this.f715o = i5;
        this.f717q = obj;
        this.f716p = z4;
        this.f718r = obj2;
        this.f719s = obj3;
        this.f720t = obj4;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        Object obj4 = this.f720t;
        Object obj5 = this.f719s;
        Object obj6 = this.f718r;
        boolean z4 = true;
        Object obj7 = this.f717q;
        switch (this.f715o) {
            case 0:
                int intValue = ((Number) obj).intValue();
                int intValue2 = ((Number) obj2).intValue();
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                N0.s sVar = (N0.s) obj7;
                if (!booleanValue) {
                    intValue = sVar.a(intValue);
                }
                if (!booleanValue) {
                    intValue2 = sVar.a(intValue2);
                }
                if (this.f716p) {
                    N0.y yVar = (N0.y) obj6;
                    long j5 = yVar.f5907b;
                    int i5 = H0.I.f2847c;
                    if (intValue != ((int) (j5 >> 32)) || intValue2 != ((int) (j5 & 4294967295L))) {
                        int min = Math.min(intValue, intValue2);
                        W w4 = W.f824n;
                        G.P p4 = (G.P) obj5;
                        if (min >= 0) {
                            int max = Math.max(intValue, intValue2);
                            C0205f c0205f = yVar.f5906a;
                            if (max <= c0205f.f2873a.length()) {
                                if (booleanValue || intValue == intValue2) {
                                    p4.u(false);
                                    p4.r(w4);
                                } else {
                                    p4.h(true);
                                }
                                ((C0081j0) obj4).f934t.invoke(new N0.y(c0205f, J2.a.w(intValue, intValue2), (H0.I) null));
                                return Boolean.valueOf(z4);
                            }
                        }
                        p4.u(false);
                        p4.r(w4);
                    }
                }
                z4 = false;
                return Boolean.valueOf(z4);
            default:
                C1368b c1368b = (C1368b) obj;
                C0372q c0372q = (C0372q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= c0372q.g(c1368b) ? 4 : 2;
                }
                if ((intValue3 & 19) == 18 && c0372q.D()) {
                    c0372q.S();
                } else {
                    String str = (String) ((B3.e) obj7).invoke(c0372q, 0);
                    if (!(true ^ K3.o.u0(str))) {
                        throw new IllegalStateException("Label must not be blank".toString());
                    }
                    r.o.b(str, this.f716p, c1368b, (Z.o) obj6, (B3.f) obj5, (B3.a) obj4, c0372q, (intValue3 << 6) & 896);
                }
                return o3.z.f13166a;
        }
    }
}
