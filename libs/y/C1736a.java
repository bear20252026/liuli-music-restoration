package y;

import K1.C0307m;
import N.C0349e0;
import f0.C0699c;
import java.util.concurrent.CancellationException;
import r0.InterfaceC1378a;
import s.EnumC1418c0;
import s3.InterfaceC1488d;

/* renamed from: y.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1736a implements InterfaceC1378a {

    /* renamed from: n, reason: collision with root package name */
    public final D f16837n;

    /* renamed from: o, reason: collision with root package name */
    public final EnumC1418c0 f16838o;

    public C1736a(C1739d c1739d) {
        EnumC1418c0 enumC1418c0 = EnumC1418c0.f14419o;
        this.f16837n = c1739d;
        this.f16838o = enumC1418c0;
    }

    @Override // r0.InterfaceC1378a
    public final long N(int i5, long j5, long j6) {
        if (i5 != 2) {
            return 0L;
        }
        if ((this.f16838o == EnumC1418c0.f14419o ? C0699c.d(j6) : C0699c.e(j6)) == 0.0f) {
            return 0L;
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // r0.InterfaceC1378a
    public final Object k(long j5, long j6, InterfaceC1488d interfaceC1488d) {
        return new T0.o(this.f16838o == EnumC1418c0.f14418n ? T0.o.a(0.0f, 0.0f, 2, j6) : T0.o.a(0.0f, 0.0f, 1, j6));
    }

    @Override // r0.InterfaceC1378a
    public final long q(long j5, int i5) {
        if (i5 == 1) {
            D d5 = this.f16837n;
            if (Math.abs(((C0349e0) d5.f16795c.f4579d).j()) > 1.0E-6d) {
                C0307m c0307m = d5.f16795c;
                float j6 = ((C0349e0) c0307m.f4579d).j() * d5.m();
                float f5 = ((d5.k().f16923b + d5.k().f16924c) * (-Math.signum(((C0349e0) c0307m.f4579d).j()))) + j6;
                if (((C0349e0) c0307m.f4579d).j() > 0.0f) {
                    f5 = j6;
                    j6 = f5;
                }
                EnumC1418c0 enumC1418c0 = EnumC1418c0.f14419o;
                EnumC1418c0 enumC1418c02 = this.f16838o;
                float f6 = -d5.f16802j.e(-m4.d.p(enumC1418c02 == enumC1418c0 ? C0699c.d(j5) : C0699c.e(j5), j6, f5));
                float d6 = enumC1418c02 == enumC1418c0 ? f6 : C0699c.d(j5);
                if (enumC1418c02 != EnumC1418c0.f14418n) {
                    f6 = C0699c.e(j5);
                }
                return (Float.floatToRawIntBits(d6) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L);
            }
        }
        return 0L;
    }
}
