package a4;

/* loaded from: classes.dex */
public final class h0 extends X {

    /* renamed from: c, reason: collision with root package name */
    public static final h0 f8127c = new X(i0.f8130a);

    @Override // a4.AbstractC0481a
    public final int d(Object obj) {
        byte[] bArr = ((o3.r) obj).f13158n;
        C3.l.f(bArr, "$this$collectionSize");
        return bArr.length;
    }

    @Override // a4.AbstractC0494n, a4.AbstractC0481a
    public final void f(Z3.a aVar, int i5, Object obj, boolean z4) {
        g0 g0Var = (g0) obj;
        C3.l.f(g0Var, "builder");
        byte v4 = aVar.p(this.f8102b, i5).v();
        g0Var.b(g0Var.d() + 1);
        byte[] bArr = g0Var.f8124a;
        int i6 = g0Var.f8125b;
        g0Var.f8125b = i6 + 1;
        bArr[i6] = v4;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, a4.g0] */
    @Override // a4.AbstractC0481a
    public final Object g(Object obj) {
        byte[] bArr = ((o3.r) obj).f13158n;
        C3.l.f(bArr, "$this$toBuilder");
        ?? obj2 = new Object();
        obj2.f8124a = bArr;
        obj2.f8125b = bArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // a4.X
    public final Object j() {
        return new o3.r(new byte[0]);
    }

    @Override // a4.X
    public final void k(Z3.b bVar, Object obj, int i5) {
        byte[] bArr = ((o3.r) obj).f13158n;
        C3.l.f(bVar, "encoder");
        C3.l.f(bArr, "content");
        for (int i6 = 0; i6 < i5; i6++) {
            ((J2.a) bVar).V(this.f8102b, i6).k(bArr[i6]);
        }
    }
}
