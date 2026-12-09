package a4;

/* renamed from: a4.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0504y extends X {

    /* renamed from: c, reason: collision with root package name */
    public static final C0504y f8182c = new X(C0505z.f8183a);

    @Override // a4.AbstractC0481a
    public final int d(Object obj) {
        float[] fArr = (float[]) obj;
        C3.l.f(fArr, "<this>");
        return fArr.length;
    }

    @Override // a4.AbstractC0494n, a4.AbstractC0481a
    public final void f(Z3.a aVar, int i5, Object obj, boolean z4) {
        C0503x c0503x = (C0503x) obj;
        C3.l.f(c0503x, "builder");
        float g5 = aVar.g(this.f8102b, i5);
        c0503x.b(c0503x.d() + 1);
        float[] fArr = c0503x.f8180a;
        int i6 = c0503x.f8181b;
        c0503x.f8181b = i6 + 1;
        fArr[i6] = g5;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [a4.x, java.lang.Object] */
    @Override // a4.AbstractC0481a
    public final Object g(Object obj) {
        float[] fArr = (float[]) obj;
        C3.l.f(fArr, "<this>");
        ?? obj2 = new Object();
        obj2.f8180a = fArr;
        obj2.f8181b = fArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // a4.X
    public final Object j() {
        return new float[0];
    }

    @Override // a4.X
    public final void k(Z3.b bVar, Object obj, int i5) {
        float[] fArr = (float[]) obj;
        C3.l.f(bVar, "encoder");
        C3.l.f(fArr, "content");
        for (int i6 = 0; i6 < i5; i6++) {
            ((J2.a) bVar).U(this.f8102b, i6, fArr[i6]);
        }
    }
}
