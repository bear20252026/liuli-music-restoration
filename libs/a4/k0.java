package a4;

/* loaded from: classes.dex */
public final class k0 extends X {

    /* renamed from: c, reason: collision with root package name */
    public static final k0 f8136c = new X(l0.f8138a);

    @Override // a4.AbstractC0481a
    public final int d(Object obj) {
        int[] iArr = ((o3.t) obj).f13160n;
        C3.l.f(iArr, "$this$collectionSize");
        return iArr.length;
    }

    @Override // a4.AbstractC0494n, a4.AbstractC0481a
    public final void f(Z3.a aVar, int i5, Object obj, boolean z4) {
        j0 j0Var = (j0) obj;
        C3.l.f(j0Var, "builder");
        int s5 = aVar.p(this.f8102b, i5).s();
        j0Var.b(j0Var.d() + 1);
        int[] iArr = j0Var.f8132a;
        int i6 = j0Var.f8133b;
        j0Var.f8133b = i6 + 1;
        iArr[i6] = s5;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, a4.j0] */
    @Override // a4.AbstractC0481a
    public final Object g(Object obj) {
        int[] iArr = ((o3.t) obj).f13160n;
        C3.l.f(iArr, "$this$toBuilder");
        ?? obj2 = new Object();
        obj2.f8132a = iArr;
        obj2.f8133b = iArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // a4.X
    public final Object j() {
        return new o3.t(new int[0]);
    }

    @Override // a4.X
    public final void k(Z3.b bVar, Object obj, int i5) {
        int[] iArr = ((o3.t) obj).f13160n;
        C3.l.f(bVar, "encoder");
        C3.l.f(iArr, "content");
        for (int i6 = 0; i6 < i5; i6++) {
            ((J2.a) bVar).V(this.f8102b, i6).m(iArr[i6]);
        }
    }
}
