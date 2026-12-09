package a4;

/* loaded from: classes.dex */
public final class r implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final r f8156a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Y f8157b = new Y("kotlin.time.Duration", Y3.e.f7880u);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        int i5 = L3.a.f4994q;
        String x4 = cVar.x();
        C3.l.f(x4, "value");
        try {
            return new L3.a(J2.a.B(x4));
        } catch (IllegalArgumentException e5) {
            throw new IllegalArgumentException(B1.s.i("Invalid ISO duration string format: '", x4, "'."), e5);
        }
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8157b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        long j5;
        long j6 = ((L3.a) obj).f4995n;
        C3.l.f(dVar, "encoder");
        int i5 = L3.a.f4994q;
        StringBuilder sb = new StringBuilder();
        if (j6 < 0) {
            sb.append('-');
        }
        sb.append("PT");
        boolean z4 = true;
        if (j6 < 0) {
            j5 = ((-(j6 >> 1)) << 1) + (((int) j6) & 1);
            int i6 = L3.b.f4996a;
        } else {
            j5 = j6;
        }
        long f5 = L3.a.f(j5, L3.c.f5001s);
        int f6 = L3.a.d(j5) ? 0 : (int) (L3.a.f(j5, L3.c.f5000r) % 60);
        int f7 = L3.a.d(j5) ? 0 : (int) (L3.a.f(j5, L3.c.f4999q) % 60);
        int c5 = L3.a.c(j5);
        if (L3.a.d(j6)) {
            f5 = 9999999999999L;
        }
        boolean z5 = f5 != 0;
        boolean z6 = (f7 == 0 && c5 == 0) ? false : true;
        if (f6 == 0 && (!z6 || !z5)) {
            z4 = false;
        }
        if (z5) {
            sb.append(f5);
            sb.append('H');
        }
        if (z4) {
            sb.append(f6);
            sb.append('M');
        }
        if (z6 || (!z5 && !z4)) {
            L3.a.b(sb, f7, c5, 9, "S", true);
        }
        String sb2 = sb.toString();
        C3.l.e(sb2, "toString(...)");
        dVar.r(sb2);
    }
}
