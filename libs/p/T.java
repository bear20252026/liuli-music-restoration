package p;

import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class T extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f13277o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1245d0 f13278p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ T(C1245d0 c1245d0, int i5) {
        super(1);
        this.f13277o = i5;
        this.f13278p = c1245d0;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f13277o) {
            case 0:
                long longValue = ((Number) obj).longValue();
                C1245d0 c1245d0 = this.f13278p;
                long j5 = longValue - c1245d0.f13365l;
                c1245d0.f13365l = longValue;
                long h02 = E3.a.h0(j5 / c1245d0.f13369p);
                m.v vVar = c1245d0.f13366m;
                int i5 = vVar.f11623b;
                int i6 = 0;
                if (i5 != 0) {
                    Object[] objArr = vVar.f11622a;
                    for (int i7 = 0; i7 < i5; i7++) {
                        S s5 = (S) objArr[i7];
                        C1245d0.c1(c1245d0, s5, h02);
                        s5.f13271c = true;
                    }
                    v0 v0Var = c1245d0.f13358e;
                    if (v0Var != null) {
                        v0Var.p();
                    }
                    int i8 = vVar.f11623b;
                    Object[] objArr2 = vVar.f11622a;
                    H3.d S4 = m4.d.S(0, i8);
                    int i9 = S4.f3024n;
                    int i10 = S4.f3025o;
                    if (i9 <= i10) {
                        while (true) {
                            objArr2[i9 - i6] = objArr2[i9];
                            if (((S) objArr2[i9]).f13271c) {
                                i6++;
                            }
                            if (i9 != i10) {
                                i9++;
                            }
                        }
                    }
                    AbstractC1304l.O(i8 - i6, i8, null, objArr2);
                    vVar.f11623b -= i6;
                }
                S s6 = c1245d0.f13367n;
                if (s6 != null) {
                    s6.f13275g = c1245d0.f13359f;
                    C1245d0.c1(c1245d0, s6, h02);
                    c1245d0.k1(s6.f13272d);
                    if (s6.f13272d == 1.0f) {
                        c1245d0.f13367n = null;
                    }
                    c1245d0.j1();
                }
                return o3.z.f13166a;
            default:
                this.f13278p.f13365l = ((Number) obj).longValue();
                return o3.z.f13166a;
        }
    }
}
