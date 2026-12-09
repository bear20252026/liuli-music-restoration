package y;

import p.InterfaceC1260l;
import s.InterfaceC1421e;

/* loaded from: classes.dex */
public final class o implements InterfaceC1421e {

    /* renamed from: b, reason: collision with root package name */
    public final D f16892b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1421e f16893c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1260l f16894d;

    public o(C1739d c1739d, InterfaceC1421e interfaceC1421e) {
        this.f16892b = c1739d;
        this.f16893c = interfaceC1421e;
        this.f16894d = interfaceC1421e.b();
    }

    @Override // s.InterfaceC1421e
    public final float a(float f5, float f6, float f7) {
        float a5 = this.f16893c.a(f5, f6, f7);
        D d5 = this.f16892b;
        if (a5 == 0.0f) {
            int i5 = d5.f16797e;
            if (i5 == 0) {
                return 0.0f;
            }
            float f8 = i5 * (-1.0f);
            if (((Boolean) d5.f16791E.getValue()).booleanValue()) {
                f8 += d5.n();
            }
            return m4.d.p(f8, -f7, f7);
        }
        float f9 = d5.f16797e * (-1);
        while (a5 > 0.0f && f9 < a5) {
            f9 += d5.n();
        }
        float f10 = f9;
        while (a5 < 0.0f && f10 > a5) {
            f10 -= d5.n();
        }
        return f10;
    }

    @Override // s.InterfaceC1421e
    public final InterfaceC1260l b() {
        return this.f16894d;
    }
}
