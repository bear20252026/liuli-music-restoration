package g0;

import h0.AbstractC0760c;
import h0.AbstractC0765h;
import h0.AbstractC0767j;
import h0.C0761d;
import h0.C0764g;
import m.C1011p;

/* renamed from: g0.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0743u {

    /* renamed from: b, reason: collision with root package name */
    public static final long f9682b = L.d(4278190080L);

    /* renamed from: c, reason: collision with root package name */
    public static final long f9683c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f9684d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f9685e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f9686f;

    /* renamed from: g, reason: collision with root package name */
    public static final long f9687g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f9688h = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f9689a;

    static {
        L.d(4282664004L);
        L.d(4287137928L);
        L.d(4291611852L);
        f9683c = L.d(4294967295L);
        f9684d = L.d(4294901760L);
        L.d(4278255360L);
        f9685e = L.d(4278190335L);
        L.d(4294967040L);
        L.d(4278255615L);
        L.d(4294902015L);
        f9686f = L.c(0);
        f9687g = L.b(0.0f, 0.0f, 0.0f, 0.0f, C0761d.f9818s);
    }

    public /* synthetic */ C0743u(long j5) {
        this.f9689a = j5;
    }

    public static final /* synthetic */ C0743u a(long j5) {
        return new C0743u(j5);
    }

    public static final long b(long j5, AbstractC0760c abstractC0760c) {
        C0764g c0764g;
        AbstractC0760c g5 = g(j5);
        int i5 = g5.f9799c;
        int i6 = abstractC0760c.f9799c;
        if ((i5 | i6) < 0) {
            c0764g = AbstractC0767j.e(g5, abstractC0760c, 0);
        } else {
            C1011p c1011p = AbstractC0765h.f9828a;
            int i7 = i5 | (i6 << 6);
            Object f5 = c1011p.f(i7);
            if (f5 == null) {
                f5 = AbstractC0767j.e(g5, abstractC0760c, 0);
                c1011p.i(i7, f5);
            }
            c0764g = (C0764g) f5;
        }
        return c0764g.a(j5);
    }

    public static long c(float f5, long j5) {
        return L.b(i(j5), h(j5), f(j5), f5, g(j5));
    }

    public static final boolean d(long j5, long j6) {
        return j5 == j6;
    }

    public static final float e(long j5) {
        float G4;
        float f5;
        if ((63 & j5) == 0) {
            G4 = (float) e3.f.G((j5 >>> 56) & 255);
            f5 = 255.0f;
        } else {
            G4 = (float) e3.f.G((j5 >>> 6) & 1023);
            f5 = 1023.0f;
        }
        return G4 / f5;
    }

    public static final float f(long j5) {
        int i5;
        int i6;
        int i7;
        if ((63 & j5) == 0) {
            return ((float) e3.f.G((j5 >>> 32) & 255)) / 255.0f;
        }
        short s5 = (short) ((j5 >>> 16) & 65535);
        int i8 = 32768 & s5;
        int i9 = ((65535 & s5) >>> 10) & 31;
        int i10 = s5 & 1023;
        if (i9 != 0) {
            int i11 = i10 << 13;
            if (i9 == 31) {
                i5 = 255;
                if (i11 != 0) {
                    i11 |= 4194304;
                }
            } else {
                i5 = i9 + 112;
            }
            int i12 = i5;
            i6 = i11;
            i7 = i12;
        } else {
            if (i10 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i10 + 1056964608) - z.f9694a;
                return i8 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i7 = 0;
            i6 = 0;
        }
        return Float.intBitsToFloat((i7 << 23) | (i8 << 16) | i6);
    }

    public static final AbstractC0760c g(long j5) {
        float[] fArr = C0761d.f9800a;
        return C0761d.f9820u[(int) (j5 & 63)];
    }

    public static final float h(long j5) {
        int i5;
        int i6;
        int i7;
        if ((63 & j5) == 0) {
            return ((float) e3.f.G((j5 >>> 40) & 255)) / 255.0f;
        }
        short s5 = (short) ((j5 >>> 32) & 65535);
        int i8 = 32768 & s5;
        int i9 = ((65535 & s5) >>> 10) & 31;
        int i10 = s5 & 1023;
        if (i9 != 0) {
            int i11 = i10 << 13;
            if (i9 == 31) {
                i5 = 255;
                if (i11 != 0) {
                    i11 |= 4194304;
                }
            } else {
                i5 = i9 + 112;
            }
            int i12 = i5;
            i6 = i11;
            i7 = i12;
        } else {
            if (i10 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i10 + 1056964608) - z.f9694a;
                return i8 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i7 = 0;
            i6 = 0;
        }
        return Float.intBitsToFloat((i7 << 23) | (i8 << 16) | i6);
    }

    public static final float i(long j5) {
        int i5;
        int i6;
        int i7;
        if ((63 & j5) == 0) {
            return ((float) e3.f.G((j5 >>> 48) & 255)) / 255.0f;
        }
        short s5 = (short) ((j5 >>> 48) & 65535);
        int i8 = 32768 & s5;
        int i9 = ((65535 & s5) >>> 10) & 31;
        int i10 = s5 & 1023;
        if (i9 != 0) {
            int i11 = i10 << 13;
            if (i9 == 31) {
                i5 = 255;
                if (i11 != 0) {
                    i11 |= 4194304;
                }
            } else {
                i5 = i9 + 112;
            }
            int i12 = i5;
            i6 = i11;
            i7 = i12;
        } else {
            if (i10 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i10 + 1056964608) - z.f9694a;
                return i8 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i7 = 0;
            i6 = 0;
        }
        return Float.intBitsToFloat((i7 << 23) | (i8 << 16) | i6);
    }

    public static String j(long j5) {
        StringBuilder sb = new StringBuilder("Color(");
        sb.append(i(j5));
        sb.append(", ");
        sb.append(h(j5));
        sb.append(", ");
        sb.append(f(j5));
        sb.append(", ");
        sb.append(e(j5));
        sb.append(", ");
        return B1.s.k(sb, g(j5).f9797a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0743u) {
            return this.f9689a == ((C0743u) obj).f9689a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9689a);
    }

    public final String toString() {
        return j(this.f9689a);
    }
}
