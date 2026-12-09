package k2;

import G.C0182k;
import Q1.G;
import c3.AbstractC0582K;
import e2.AbstractC0683i;
import e2.C0675a;
import e2.C0679e;
import f1.AbstractC0703a;
import f3.C0710a;
import java.util.Arrays;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f10651a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static boolean a(int i5, boolean z4) {
        if ((i5 >>> 8) == 3368816) {
            return true;
        }
        if (i5 == 1751476579 && z4) {
            return true;
        }
        int[] iArr = f10651a;
        for (int i6 = 0; i6 < 29; i6++) {
            if (iArr[i6] == i5) {
                return true;
            }
        }
        return false;
    }

    public static C0679e b(int i5, x1.r rVar) {
        int g5 = rVar.g();
        if (rVar.g() == 1684108385) {
            rVar.H(8);
            String q5 = rVar.q(g5 - 16);
            return new C0679e("und", q5, q5);
        }
        x1.c.x("MetadataUtil", "Failed to parse comment attribute: " + C1.a.b(i5));
        return null;
    }

    public static C0675a c(x1.r rVar) {
        int g5 = rVar.g();
        if (rVar.g() != 1684108385) {
            x1.c.x("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int g6 = rVar.g() & 16777215;
        String str = g6 == 13 ? "image/jpeg" : g6 == 14 ? "image/png" : null;
        if (str == null) {
            AbstractC0703a.q("Unrecognized cover art flags: ", g6, "MetadataUtil");
            return null;
        }
        rVar.H(4);
        int i5 = g5 - 16;
        byte[] bArr = new byte[i5];
        rVar.e(bArr, 0, i5);
        return new C0675a(str, null, 3, bArr);
    }

    public static e2.o d(int i5, String str, x1.r rVar) {
        int g5 = rVar.g();
        if (rVar.g() == 1684108385 && g5 >= 22) {
            rVar.H(10);
            int A4 = rVar.A();
            if (A4 > 0) {
                String g6 = AbstractC0703a.g("", A4);
                int A5 = rVar.A();
                if (A5 > 0) {
                    g6 = g6 + "/" + A5;
                }
                return new e2.o(str, null, AbstractC0582K.p(g6));
            }
        }
        x1.c.x("MetadataUtil", "Failed to parse index/count attribute: " + C1.a.b(i5));
        return null;
    }

    public static int e(x1.r rVar) {
        int g5 = rVar.g();
        if (rVar.g() == 1684108385) {
            rVar.H(8);
            int i5 = g5 - 16;
            if (i5 == 1) {
                return rVar.u();
            }
            if (i5 == 2) {
                return rVar.A();
            }
            if (i5 == 3) {
                return rVar.x();
            }
            if (i5 == 4 && (rVar.f16706a[rVar.f16707b] & 128) == 0) {
                return rVar.y();
            }
        }
        x1.c.x("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static AbstractC0683i f(int i5, String str, x1.r rVar, boolean z4, boolean z5) {
        int e5 = e(rVar);
        if (z5) {
            e5 = Math.min(1, e5);
        }
        if (e5 >= 0) {
            return z4 ? new e2.o(str, null, AbstractC0582K.p(Integer.toString(e5))) : new C0679e("und", str, Integer.toString(e5));
        }
        x1.c.x("MetadataUtil", "Failed to parse uint8 attribute: " + C1.a.b(i5));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [byte[], java.io.Serializable] */
    public static C0182k g(byte[] bArr) {
        x1.r rVar = new x1.r(bArr);
        if (rVar.f16708c < 32) {
            return null;
        }
        rVar.G(0);
        int a5 = rVar.a();
        int g5 = rVar.g();
        if (g5 != a5) {
            x1.c.x("PsshAtomUtil", "Advertised atom size (" + g5 + ") does not match buffer size: " + a5);
            return null;
        }
        int g6 = rVar.g();
        if (g6 != 1886614376) {
            AbstractC0703a.q("Atom type is not pssh: ", g6, "PsshAtomUtil");
            return null;
        }
        int d5 = C1.a.d(rVar.g());
        if (d5 > 1) {
            AbstractC0703a.q("Unsupported pssh version: ", d5, "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(rVar.o(), rVar.o());
        if (d5 == 1) {
            int y2 = rVar.y();
            UUID[] uuidArr = new UUID[y2];
            for (int i5 = 0; i5 < y2; i5++) {
                uuidArr[i5] = new UUID(rVar.o(), rVar.o());
            }
        }
        int y4 = rVar.y();
        int a6 = rVar.a();
        if (y4 == a6) {
            ?? r22 = new byte[y4];
            rVar.e(r22, 0, y4);
            return new C0182k(uuid, d5, r22, 9);
        }
        x1.c.x("PsshAtomUtil", "Atom data size (" + y4 + ") does not match the bytes left: " + a6);
        return null;
    }

    public static byte[] h(UUID uuid, byte[] bArr) {
        C0182k g5 = g(bArr);
        if (g5 == null) {
            return null;
        }
        UUID uuid2 = (UUID) g5.f2631p;
        if (uuid.equals(uuid2)) {
            return (byte[]) g5.f2632q;
        }
        x1.c.x("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }

    public static e2.o i(int i5, String str, x1.r rVar) {
        int g5 = rVar.g();
        if (rVar.g() == 1684108385) {
            rVar.H(8);
            return new e2.o(str, null, AbstractC0582K.p(rVar.q(g5 - 16)));
        }
        x1.c.x("MetadataUtil", "Failed to parse text attribute: " + C1.a.b(i5));
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, Q1.G] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, Q1.G] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, Q1.G] */
    public static G j(Q1.p pVar, boolean z4, boolean z5) {
        int i5;
        long j5;
        long j6;
        int i6;
        int i7;
        boolean z6;
        int[] iArr;
        long j7;
        boolean z7 = true;
        long b5 = pVar.b();
        long j8 = -1;
        long j9 = 4096;
        if (b5 != -1 && b5 <= 4096) {
            j9 = b5;
        }
        int i8 = (int) j9;
        x1.r rVar = new x1.r(64);
        int i9 = 0;
        int i10 = 0;
        boolean z8 = false;
        while (i10 < i8) {
            rVar.D(8);
            if (!pVar.i(rVar.f16706a, i9, 8, z7)) {
                break;
            }
            long w4 = rVar.w();
            int g5 = rVar.g();
            if (w4 == 1) {
                pVar.l(rVar.f16706a, 8, 8);
                i6 = 16;
                rVar.F(16);
                j6 = rVar.o();
                j5 = b5;
            } else {
                if (w4 == 0) {
                    long b6 = pVar.b();
                    if (b6 != j8) {
                        w4 = (b6 - pVar.j()) + 8;
                    }
                }
                j5 = b5;
                j6 = w4;
                i6 = 8;
            }
            long j10 = i6;
            if (j6 < j10) {
                return new Object();
            }
            i10 += i6;
            if (g5 == 1836019574) {
                i8 += (int) j6;
                if (b5 == -1 || i8 <= j5) {
                    j7 = j5;
                } else {
                    j7 = j5;
                    i8 = (int) j7;
                }
                b5 = j7;
                z7 = true;
            } else {
                if (g5 == 1836019558 || g5 == 1836475768) {
                    i5 = 1;
                    break;
                }
                if (g5 == 1835295092) {
                    z8 = true;
                }
                if ((i10 + j6) - j10 >= i8) {
                    i5 = 0;
                    break;
                }
                int i11 = (int) (j6 - j10);
                i10 += i11;
                if (g5 != 1718909296) {
                    i7 = 0;
                    z6 = true;
                    if (i11 != 0) {
                        pVar.m(i11);
                    }
                } else {
                    if (i11 < 8) {
                        return new Object();
                    }
                    rVar.D(i11);
                    i7 = 0;
                    pVar.l(rVar.f16706a, 0, i11);
                    if (a(rVar.g(), z5)) {
                        z8 = true;
                    }
                    rVar.H(4);
                    int a5 = rVar.a() / 4;
                    if (!z8 && a5 > 0) {
                        iArr = new int[a5];
                        int i12 = 0;
                        while (true) {
                            if (i12 >= a5) {
                                z6 = true;
                                break;
                            }
                            int g6 = rVar.g();
                            iArr[i12] = g6;
                            if (a(g6, z5)) {
                                z6 = true;
                                z8 = true;
                                break;
                            }
                            i12++;
                        }
                    } else {
                        z6 = true;
                        iArr = null;
                    }
                    if (!z8) {
                        ?? obj = new Object();
                        if (iArr != null) {
                            int i13 = C0710a.f9547p;
                            if (iArr.length != 0) {
                                new C0710a(Arrays.copyOf(iArr, iArr.length));
                            }
                        } else {
                            int i14 = C0710a.f9547p;
                        }
                        return obj;
                    }
                }
                i9 = i7;
                z7 = z6;
                b5 = j5;
            }
            j8 = -1;
        }
        i5 = i9;
        if (!z8) {
            return C0888k.f10611c;
        }
        if (z4 != i5) {
            return i5 != 0 ? C0888k.f10609a : C0888k.f10610b;
        }
        return null;
    }
}
