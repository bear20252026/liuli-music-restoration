package J;

import N3.AbstractC0419y;
import f0.C0699c;
import f0.C0702f;
import f1.AbstractC0703a;
import g0.C0743u;
import h1.C0792h;
import i0.C0814g;
import i0.InterfaceC0811d;
import p.C1242c;
import y0.AbstractC1753f;

/* renamed from: J.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0219d extends x {

    /* renamed from: K, reason: collision with root package name */
    public final m.x f3279K;

    public C0219d(u.l lVar, boolean z4, float f5, K.E e5, K.F f6) {
        super(lVar, z4, f5, e5, f6);
        this.f3279K = new m.x();
    }

    @Override // Z.n
    public final void I0() {
        this.f3279K.a();
    }

    @Override // J.x
    public final void P0(u.n nVar, long j5, float f5) {
        m.x xVar = this.f3279K;
        Object[] objArr = xVar.f11631b;
        Object[] objArr2 = xVar.f11632c;
        long[] jArr = xVar.f11630a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                long j6 = jArr[i5];
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j6) < 128) {
                            int i8 = (i5 << 3) + i7;
                            Object obj = objArr[i8];
                            p pVar = (p) objArr2[i8];
                            pVar.f3318k.setValue(Boolean.TRUE);
                            pVar.f3316i.V(o3.z.f13166a);
                        }
                        j6 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    }
                }
                if (i5 == length) {
                    break;
                } else {
                    i5++;
                }
            }
        }
        boolean z4 = this.f3339B;
        p pVar2 = new p(z4 ? new C0699c(nVar.f14889a) : null, f5, z4);
        xVar.i(nVar, pVar2);
        AbstractC0419y.s(D0(), null, null, new C0218c(pVar2, this, nVar, null), 3);
        AbstractC1753f.m(this);
    }

    @Override // J.x
    public final void Q0(InterfaceC0811d interfaceC0811d) {
        float f5;
        long[] jArr;
        Object[] objArr;
        Object[] objArr2;
        float f6;
        long[] jArr2;
        Object[] objArr3;
        Object[] objArr4;
        int i5;
        C0219d c0219d = this;
        float f7 = ((h) c0219d.f3342E.a()).f3291d;
        if (f7 == 0.0f) {
            return;
        }
        m.x xVar = c0219d.f3279K;
        Object[] objArr5 = xVar.f11631b;
        Object[] objArr6 = xVar.f11632c;
        long[] jArr3 = xVar.f11630a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j5 = jArr3[i6];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8;
                int i8 = 8 - ((~(i6 - length)) >>> 31);
                int i9 = 0;
                while (i9 < i8) {
                    if ((255 & j5) < 128) {
                        int i10 = (i6 << 3) + i9;
                        Object obj = objArr5[i10];
                        p pVar = (p) objArr6[i10];
                        long c5 = C0743u.c(f7, c0219d.f3341D.a());
                        if (pVar.f3311d == null) {
                            long d5 = interfaceC0811d.d();
                            float f8 = q.f3319a;
                            pVar.f3311d = Float.valueOf(Math.max(C0702f.d(d5), C0702f.b(d5)) * 0.3f);
                        }
                        if (pVar.f3308a == null) {
                            f6 = f7;
                            pVar.f3308a = new C0699c(interfaceC0811d.Y());
                        } else {
                            f6 = f7;
                        }
                        if (pVar.f3312e == null) {
                            pVar.f3312e = new C0699c(e3.d.r(C0702f.d(interfaceC0811d.d()) / 2.0f, C0702f.b(interfaceC0811d.d()) / 2.0f));
                        }
                        float floatValue = (!((Boolean) pVar.f3318k.getValue()).booleanValue() || ((Boolean) pVar.f3317j.getValue()).booleanValue()) ? ((Number) pVar.f3313f.d()).floatValue() : 1.0f;
                        Float f9 = pVar.f3311d;
                        C3.l.c(f9);
                        jArr2 = jArr3;
                        float Z4 = E3.a.Z(f9.floatValue(), pVar.f3309b, ((Number) pVar.f3314g.d()).floatValue());
                        C0699c c0699c = pVar.f3308a;
                        C3.l.c(c0699c);
                        float d6 = C0699c.d(c0699c.f9515a);
                        C0699c c0699c2 = pVar.f3312e;
                        C3.l.c(c0699c2);
                        objArr3 = objArr5;
                        float d7 = C0699c.d(c0699c2.f9515a);
                        C1242c c1242c = pVar.f3315h;
                        objArr4 = objArr6;
                        float Z5 = E3.a.Z(d6, d7, ((Number) c1242c.d()).floatValue());
                        C0699c c0699c3 = pVar.f3308a;
                        C3.l.c(c0699c3);
                        i5 = length;
                        float e5 = C0699c.e(c0699c3.f9515a);
                        C0699c c0699c4 = pVar.f3312e;
                        C3.l.c(c0699c4);
                        long r5 = e3.d.r(Z5, E3.a.Z(e5, C0699c.e(c0699c4.f9515a), ((Number) c1242c.d()).floatValue()));
                        long c6 = C0743u.c(C0743u.e(c5) * floatValue, c5);
                        if (pVar.f3310c) {
                            float d8 = C0702f.d(interfaceC0811d.d());
                            float b5 = C0702f.b(interfaceC0811d.d());
                            B2.C H = interfaceC0811d.H();
                            long P4 = H.P();
                            H.I().n();
                            try {
                                ((B2.C) ((C0792h) H.f450o).f9926o).I().i(0.0f, 0.0f, d8, b5, 1);
                                interfaceC0811d.R(c6, Z4, (r19 & 4) != 0 ? interfaceC0811d.Y() : r5, 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : null, null, 3);
                            } finally {
                                AbstractC0703a.o(H, P4);
                            }
                        } else {
                            interfaceC0811d.R(c6, Z4, (r19 & 4) != 0 ? interfaceC0811d.Y() : r5, 1.0f, (r19 & 16) != 0 ? C0814g.f9978a : null, null, 3);
                        }
                    } else {
                        f6 = f7;
                        jArr2 = jArr3;
                        objArr3 = objArr5;
                        objArr4 = objArr6;
                        i5 = length;
                    }
                    j5 >>= 8;
                    i9++;
                    c0219d = this;
                    objArr5 = objArr3;
                    jArr3 = jArr2;
                    length = i5;
                    objArr6 = objArr4;
                    i7 = 8;
                    f7 = f6;
                }
                f5 = f7;
                jArr = jArr3;
                objArr2 = objArr6;
                int i11 = length;
                int i12 = i7;
                objArr = objArr5;
                if (i8 != i12) {
                    return;
                } else {
                    length = i11;
                }
            } else {
                f5 = f7;
                jArr = jArr3;
                objArr = objArr5;
                objArr2 = objArr6;
            }
            if (i6 == length) {
                return;
            }
            i6++;
            c0219d = this;
            f7 = f5;
            objArr5 = objArr;
            jArr3 = jArr;
            objArr6 = objArr2;
        }
    }

    @Override // J.x
    public final void S0(u.n nVar) {
        p pVar = (p) this.f3279K.e(nVar);
        if (pVar != null) {
            pVar.f3318k.setValue(Boolean.TRUE);
            pVar.f3316i.V(o3.z.f13166a);
        }
    }
}
