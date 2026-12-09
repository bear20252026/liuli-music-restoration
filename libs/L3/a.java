package L3;

import C3.l;
import K3.o;
import m4.d;

/* loaded from: classes.dex */
public final class a implements Comparable {

    /* renamed from: o, reason: collision with root package name */
    public static final long f4992o;

    /* renamed from: p, reason: collision with root package name */
    public static final long f4993p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f4994q = 0;

    /* renamed from: n, reason: collision with root package name */
    public final long f4995n;

    static {
        int i5 = b.f4996a;
        f4992o = J2.a.Q(4611686018427387903L);
        f4993p = J2.a.Q(-4611686018427387903L);
    }

    public static final long a(long j5, long j6) {
        long j7 = 1000000;
        long j8 = j6 / j7;
        long j9 = j5 + j8;
        if (-4611686018426L > j9 || j9 >= 4611686018427L) {
            return J2.a.Q(d.r(j9, -4611686018427387903L, 4611686018427387903L));
        }
        long j10 = ((j9 * j7) + (j6 - (j8 * j7))) << 1;
        int i5 = b.f4996a;
        return j10;
    }

    public static final void b(StringBuilder sb, int i5, int i6, int i7, String str, boolean z4) {
        sb.append(i5);
        if (i6 != 0) {
            sb.append('.');
            String z02 = o.z0(i7, String.valueOf(i6));
            int i8 = -1;
            int length = z02.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i9 = length - 1;
                    if (z02.charAt(length) != '0') {
                        i8 = length;
                        break;
                    } else if (i9 < 0) {
                        break;
                    } else {
                        length = i9;
                    }
                }
            }
            int i10 = i8 + 1;
            if (z4 || i10 >= 3) {
                sb.append((CharSequence) z02, 0, ((i8 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) z02, 0, i10);
            }
        }
        sb.append(str);
    }

    public static final int c(long j5) {
        if (d(j5)) {
            return 0;
        }
        return (int) ((((int) j5) & 1) == 1 ? ((j5 >> 1) % 1000) * 1000000 : (j5 >> 1) % 1000000000);
    }

    public static final boolean d(long j5) {
        return j5 == f4992o || j5 == f4993p;
    }

    public static final long e(long j5, long j6) {
        if (d(j5)) {
            if ((!d(j6)) || (j6 ^ j5) >= 0) {
                return j5;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (d(j6)) {
            return j6;
        }
        int i5 = ((int) j5) & 1;
        if (i5 != (((int) j6) & 1)) {
            return i5 == 1 ? a(j5 >> 1, j6 >> 1) : a(j6 >> 1, j5 >> 1);
        }
        long j7 = (j5 >> 1) + (j6 >> 1);
        if (i5 != 0) {
            return J2.a.R(j7);
        }
        if (-4611686018426999999L > j7 || j7 >= 4611686018427000000L) {
            return J2.a.Q(j7 / 1000000);
        }
        long j8 = j7 << 1;
        int i6 = b.f4996a;
        return j8;
    }

    public static final long f(long j5, c cVar) {
        l.f(cVar, "unit");
        if (j5 == f4992o) {
            return Long.MAX_VALUE;
        }
        if (j5 == f4993p) {
            return Long.MIN_VALUE;
        }
        long j6 = j5 >> 1;
        c cVar2 = (((int) j5) & 1) == 0 ? c.f4997o : c.f4998p;
        l.f(cVar2, "sourceUnit");
        return cVar.f5004n.convert(j6, cVar2.f5004n);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j5 = ((a) obj).f4995n;
        long j6 = this.f4995n;
        long j7 = j6 ^ j5;
        int i5 = 1;
        if (j7 >= 0 && (((int) j7) & 1) != 0) {
            int i6 = (((int) j6) & 1) - (((int) j5) & 1);
            return j6 < 0 ? -i6 : i6;
        }
        if (j6 < j5) {
            i5 = -1;
        } else if (j6 == j5) {
            i5 = 0;
        }
        return i5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f4995n == ((a) obj).f4995n;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4995n);
    }

    public final String toString() {
        boolean z4;
        int f5;
        int i5;
        StringBuilder sb;
        long j5 = this.f4995n;
        if (j5 == 0) {
            return "0s";
        }
        if (j5 == f4992o) {
            return "Infinity";
        }
        if (j5 == f4993p) {
            return "-Infinity";
        }
        boolean z5 = j5 < 0;
        StringBuilder sb2 = new StringBuilder();
        if (z5) {
            sb2.append('-');
        }
        if (j5 < 0) {
            j5 = (((int) j5) & 1) + ((-(j5 >> 1)) << 1);
            int i6 = b.f4996a;
        }
        long f6 = f(j5, c.f5002t);
        if (d(j5)) {
            z4 = z5;
            f5 = 0;
        } else {
            z4 = z5;
            f5 = (int) (f(j5, c.f5001s) % 24);
        }
        int f7 = d(j5) ? 0 : (int) (f(j5, c.f5000r) % 60);
        int f8 = d(j5) ? 0 : (int) (f(j5, c.f4999q) % 60);
        int c5 = c(j5);
        boolean z6 = f6 != 0;
        boolean z7 = f5 != 0;
        boolean z8 = f7 != 0;
        boolean z9 = (f8 == 0 && c5 == 0) ? false : true;
        if (z6) {
            sb2.append(f6);
            sb2.append('d');
            i5 = 1;
        } else {
            i5 = 0;
        }
        if (z7 || (z6 && (z8 || z9))) {
            int i7 = i5 + 1;
            if (i5 > 0) {
                sb2.append(' ');
            }
            sb2.append(f5);
            sb2.append('h');
            i5 = i7;
        }
        if (z8 || (z9 && (z7 || z6))) {
            int i8 = i5 + 1;
            if (i5 > 0) {
                sb2.append(' ');
            }
            sb2.append(f7);
            sb2.append('m');
            i5 = i8;
        }
        if (z9) {
            int i9 = i5 + 1;
            if (i5 > 0) {
                sb2.append(' ');
            }
            if (f8 != 0 || z6 || z7 || z8) {
                sb = sb2;
                b(sb, f8, c5, 9, "s", false);
            } else if (c5 >= 1000000) {
                sb = sb2;
                b(sb2, c5 / 1000000, c5 % 1000000, 6, "ms", false);
            } else {
                sb = sb2;
                if (c5 >= 1000) {
                    b(sb, c5 / 1000, c5 % 1000, 3, "us", false);
                } else {
                    sb.append(c5);
                    sb.append("ns");
                }
            }
            i5 = i9;
        } else {
            sb = sb2;
        }
        if (z4 && i5 > 1) {
            sb.insert(1, '(').append(')');
        }
        String sb3 = sb.toString();
        l.e(sb3, "toString(...)");
        return sb3;
    }
}
