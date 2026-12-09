package y;

import p3.AbstractC1291E;
import s.EnumC1418c0;

/* loaded from: classes.dex */
public final class p extends C3.m implements B3.f {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ D f16895o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ T0.k f16896p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f16897q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(C1739d c1739d, T0.k kVar, float f5) {
        super(3);
        this.f16895o = c1739d;
        this.f16896p = kVar;
        this.f16897q = f5;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean s5;
        float floatValue = ((Number) obj).floatValue();
        float floatValue2 = ((Number) obj2).floatValue();
        float floatValue3 = ((Number) obj3).floatValue();
        D d5 = this.f16895o;
        if (d5.k().f16926e == EnumC1418c0.f14418n) {
            s5 = AbstractC1291E.s(d5);
        } else {
            s5 = this.f16896p == T0.k.f7205n ? AbstractC1291E.s(d5) : !AbstractC1291E.s(d5);
        }
        int i5 = d5.k().f16923b;
        float o5 = i5 == 0 ? 0.0f : AbstractC1291E.o(d5) / i5;
        float f5 = o5 - ((int) o5);
        char c5 = Math.abs(floatValue) >= d5.f16808p.B(t.k.f14786a) ? floatValue > 0.0f ? (char) 1 : (char) 2 : (char) 0;
        if (c5 == 0) {
            floatValue2 = Math.abs(f5) > this.f16897q ? floatValue3 : floatValue3;
        } else {
            if (c5 != 1) {
                if (c5 != 2) {
                    floatValue2 = 0.0f;
                }
            }
        }
        return Float.valueOf(floatValue2);
    }
}
