package a4;

/* loaded from: classes.dex */
public final class n0 extends X {

    /* renamed from: c, reason: collision with root package name */
    public static final n0 f8145c = new X(o0.f8148a);

    @Override // a4.AbstractC0481a
    public final int d(Object obj) {
        long[] jArr = ((o3.v) obj).f13162n;
        C3.l.f(jArr, "$this$collectionSize");
        return jArr.length;
    }

    @Override // a4.AbstractC0494n, a4.AbstractC0481a
    public final void f(Z3.a aVar, int i5, Object obj, boolean z4) {
        m0 m0Var = (m0) obj;
        C3.l.f(m0Var, "builder");
        long f5 = aVar.p(this.f8102b, i5).f();
        m0Var.b(m0Var.d() + 1);
        long[] jArr = m0Var.f8142a;
        int i6 = m0Var.f8143b;
        m0Var.f8143b = i6 + 1;
        jArr[i6] = f5;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [a4.m0, java.lang.Object] */
    @Override // a4.AbstractC0481a
    public final Object g(Object obj) {
        long[] jArr = ((o3.v) obj).f13162n;
        C3.l.f(jArr, "$this$toBuilder");
        ?? obj2 = new Object();
        obj2.f8142a = jArr;
        obj2.f8143b = jArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // a4.X
    public final Object j() {
        return new o3.v(new long[0]);
    }

    @Override // a4.X
    public final void k(Z3.b bVar, Object obj, int i5) {
        long[] jArr = ((o3.v) obj).f13162n;
        C3.l.f(bVar, "encoder");
        C3.l.f(jArr, "content");
        for (int i6 = 0; i6 < i5; i6++) {
            ((J2.a) bVar).V(this.f8102b, i6).p(jArr[i6]);
        }
    }
}
