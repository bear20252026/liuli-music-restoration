package a4;

/* loaded from: classes.dex */
public final class t0 implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final t0 f8171a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Y f8172b = new Y("kotlin.uuid.Uuid", Y3.e.f7880u);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        String x4 = cVar.x();
        C3.l.f(x4, "uuidString");
        if (x4.length() != 36) {
            throw new IllegalArgumentException("Expected a 36-char string in the standard uuid format.".toString());
        }
        long b5 = K3.d.b(0, 8, x4);
        J2.a.y(8, x4);
        long b6 = K3.d.b(9, 13, x4);
        J2.a.y(13, x4);
        long b7 = K3.d.b(14, 18, x4);
        J2.a.y(18, x4);
        long b8 = K3.d.b(19, 23, x4);
        J2.a.y(23, x4);
        long j5 = (b5 << 32) | (b6 << 16) | b7;
        long b9 = K3.d.b(24, 36, x4) | (b8 << 48);
        return (j5 == 0 && b9 == 0) ? M3.a.f5455p : new M3.a(j5, b9);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8172b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        M3.a aVar = (M3.a) obj;
        C3.l.f(dVar, "encoder");
        C3.l.f(aVar, "value");
        dVar.r(aVar.toString());
    }
}
