package H0;

import g0.C0743u;

/* loaded from: classes.dex */
public abstract class D {

    /* renamed from: a, reason: collision with root package name */
    public static final long f2820a = E3.a.V(14);

    /* renamed from: b, reason: collision with root package name */
    public static final long f2821b = E3.a.V(0);

    /* renamed from: c, reason: collision with root package name */
    public static final long f2822c = C0743u.f9686f;

    /* renamed from: d, reason: collision with root package name */
    public static final S0.m f2823d;

    static {
        long j5 = C0743u.f9682b;
        f2823d = j5 != 16 ? new S0.c(j5) : S0.l.f7080a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0065, code lost:
    
        if (r29 != r19.f2809f) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0077, code lost:
    
        if (T0.m.a(r31, r19.f2811h) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x002e, code lost:
    
        if (T0.m.a(r24, r19.f2805b) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x004b, code lost:
    
        if (g0.C0743u.d(r20, r19.f2804a.b()) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0055, code lost:
    
        if (r27.equals(r19.f2807d) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x005f, code lost:
    
        if (r26.equals(r19.f2806c) == false) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final H0.C a(H0.C r19, long r20, g0.AbstractC0739p r22, float r23, long r24, M0.k r26, M0.i r27, M0.j r28, M0.q r29, java.lang.String r30, long r31, S0.a r33, S0.n r34, O0.b r35, long r36, S0.j r38, g0.Q r39, H0.w r40, i0.AbstractC0812e r41) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.D.a(H0.C, long, g0.p, float, long, M0.k, M0.i, M0.j, M0.q, java.lang.String, long, S0.a, S0.n, O0.b, long, S0.j, g0.Q, H0.w, i0.e):H0.C");
    }

    public static final Object b(Object obj, Object obj2, float f5) {
        return ((double) f5) < 0.5d ? obj : obj2;
    }

    public static final long c(long j5, long j6, float f5) {
        if (E3.a.Y(j5) || E3.a.Y(j6)) {
            return ((T0.m) b(new T0.m(j5), new T0.m(j6), f5)).f7211a;
        }
        if (E3.a.Y(j5) || E3.a.Y(j6)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.".toString());
        }
        if (T0.n.a(T0.m.b(j5), T0.m.b(j6))) {
            return E3.a.d0(E3.a.Z(T0.m.c(j5), T0.m.c(j6), f5), 1095216660480L & j5);
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) T0.n.b(T0.m.b(j5))) + " and " + ((Object) T0.n.b(T0.m.b(j6)))).toString());
    }
}
