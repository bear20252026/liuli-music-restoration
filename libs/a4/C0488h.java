package a4;

/* renamed from: a4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0488h extends X {

    /* renamed from: c, reason: collision with root package name */
    public static final C0488h f8126c = new X(C0489i.f8128a);

    @Override // a4.AbstractC0481a
    public final int d(Object obj) {
        byte[] bArr = (byte[]) obj;
        C3.l.f(bArr, "<this>");
        return bArr.length;
    }

    @Override // a4.AbstractC0494n, a4.AbstractC0481a
    public final void f(Z3.a aVar, int i5, Object obj, boolean z4) {
        C0487g c0487g = (C0487g) obj;
        C3.l.f(c0487g, "builder");
        byte A4 = aVar.A(this.f8102b, i5);
        c0487g.b(c0487g.d() + 1);
        byte[] bArr = c0487g.f8122a;
        int i6 = c0487g.f8123b;
        c0487g.f8123b = i6 + 1;
        bArr[i6] = A4;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [a4.g, java.lang.Object] */
    @Override // a4.AbstractC0481a
    public final Object g(Object obj) {
        byte[] bArr = (byte[]) obj;
        C3.l.f(bArr, "<this>");
        ?? obj2 = new Object();
        obj2.f8122a = bArr;
        obj2.f8123b = bArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // a4.X
    public final Object j() {
        return new byte[0];
    }

    @Override // a4.X
    public final void k(Z3.b bVar, Object obj, int i5) {
        byte[] bArr = (byte[]) obj;
        C3.l.f(bVar, "encoder");
        C3.l.f(bArr, "content");
        for (int i6 = 0; i6 < i5; i6++) {
            byte b5 = bArr[i6];
            J2.a aVar = (J2.a) bVar;
            W w4 = this.f8102b;
            C3.l.f(w4, "descriptor");
            aVar.T(w4, i6);
            aVar.k(b5);
        }
    }
}
