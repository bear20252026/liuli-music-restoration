package a4;

/* renamed from: a4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0485e extends X {

    /* renamed from: c, reason: collision with root package name */
    public static final C0485e f8115c = new X(C0486f.f8118a);

    @Override // a4.AbstractC0481a
    public final int d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        C3.l.f(zArr, "<this>");
        return zArr.length;
    }

    @Override // a4.AbstractC0494n, a4.AbstractC0481a
    public final void f(Z3.a aVar, int i5, Object obj, boolean z4) {
        C0484d c0484d = (C0484d) obj;
        C3.l.f(c0484d, "builder");
        boolean z5 = aVar.z(this.f8102b, i5);
        c0484d.b(c0484d.d() + 1);
        boolean[] zArr = c0484d.f8112a;
        int i6 = c0484d.f8113b;
        c0484d.f8113b = i6 + 1;
        zArr[i6] = z5;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [a4.d, java.lang.Object] */
    @Override // a4.AbstractC0481a
    public final Object g(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        C3.l.f(zArr, "<this>");
        ?? obj2 = new Object();
        obj2.f8112a = zArr;
        obj2.f8113b = zArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // a4.X
    public final Object j() {
        return new boolean[0];
    }

    @Override // a4.X
    public final void k(Z3.b bVar, Object obj, int i5) {
        boolean[] zArr = (boolean[]) obj;
        C3.l.f(bVar, "encoder");
        C3.l.f(zArr, "content");
        for (int i6 = 0; i6 < i5; i6++) {
            ((J2.a) bVar).S(this.f8102b, i6, zArr[i6]);
        }
    }
}
