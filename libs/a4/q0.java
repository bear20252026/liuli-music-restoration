package a4;

/* loaded from: classes.dex */
public final class q0 extends X {

    /* renamed from: c, reason: collision with root package name */
    public static final q0 f8155c = new X(r0.f8158a);

    @Override // a4.AbstractC0481a
    public final int d(Object obj) {
        short[] sArr = ((o3.y) obj).f13165n;
        C3.l.f(sArr, "$this$collectionSize");
        return sArr.length;
    }

    @Override // a4.AbstractC0494n, a4.AbstractC0481a
    public final void f(Z3.a aVar, int i5, Object obj, boolean z4) {
        p0 p0Var = (p0) obj;
        C3.l.f(p0Var, "builder");
        short w4 = aVar.p(this.f8102b, i5).w();
        p0Var.b(p0Var.d() + 1);
        short[] sArr = p0Var.f8151a;
        int i6 = p0Var.f8152b;
        p0Var.f8152b = i6 + 1;
        sArr[i6] = w4;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [a4.p0, java.lang.Object] */
    @Override // a4.AbstractC0481a
    public final Object g(Object obj) {
        short[] sArr = ((o3.y) obj).f13165n;
        C3.l.f(sArr, "$this$toBuilder");
        ?? obj2 = new Object();
        obj2.f8151a = sArr;
        obj2.f8152b = sArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // a4.X
    public final Object j() {
        return new o3.y(new short[0]);
    }

    @Override // a4.X
    public final void k(Z3.b bVar, Object obj, int i5) {
        short[] sArr = ((o3.y) obj).f13165n;
        C3.l.f(bVar, "encoder");
        C3.l.f(sArr, "content");
        for (int i6 = 0; i6 < i5; i6++) {
            ((J2.a) bVar).V(this.f8102b, i6).i(sArr[i6]);
        }
    }
}
