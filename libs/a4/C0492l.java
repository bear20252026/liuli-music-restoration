package a4;

/* renamed from: a4.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0492l extends X {

    /* renamed from: c, reason: collision with root package name */
    public static final C0492l f8137c = new X(C0493m.f8140a);

    @Override // a4.AbstractC0481a
    public final int d(Object obj) {
        char[] cArr = (char[]) obj;
        C3.l.f(cArr, "<this>");
        return cArr.length;
    }

    @Override // a4.AbstractC0494n, a4.AbstractC0481a
    public final void f(Z3.a aVar, int i5, Object obj, boolean z4) {
        C0491k c0491k = (C0491k) obj;
        C3.l.f(c0491k, "builder");
        char l5 = aVar.l(this.f8102b, i5);
        c0491k.b(c0491k.d() + 1);
        char[] cArr = c0491k.f8134a;
        int i6 = c0491k.f8135b;
        c0491k.f8135b = i6 + 1;
        cArr[i6] = l5;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, a4.k] */
    @Override // a4.AbstractC0481a
    public final Object g(Object obj) {
        char[] cArr = (char[]) obj;
        C3.l.f(cArr, "<this>");
        ?? obj2 = new Object();
        obj2.f8134a = cArr;
        obj2.f8135b = cArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // a4.X
    public final Object j() {
        return new char[0];
    }

    @Override // a4.X
    public final void k(Z3.b bVar, Object obj, int i5) {
        char[] cArr = (char[]) obj;
        C3.l.f(bVar, "encoder");
        C3.l.f(cArr, "content");
        for (int i6 = 0; i6 < i5; i6++) {
            char c5 = cArr[i6];
            J2.a aVar = (J2.a) bVar;
            W w4 = this.f8102b;
            C3.l.f(w4, "descriptor");
            aVar.T(w4, i6);
            aVar.q(c5);
        }
    }
}
