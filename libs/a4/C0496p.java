package a4;

/* renamed from: a4.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0496p extends X {

    /* renamed from: c, reason: collision with root package name */
    public static final C0496p f8150c = new X(C0497q.f8153a);

    @Override // a4.AbstractC0481a
    public final int d(Object obj) {
        double[] dArr = (double[]) obj;
        C3.l.f(dArr, "<this>");
        return dArr.length;
    }

    @Override // a4.AbstractC0494n, a4.AbstractC0481a
    public final void f(Z3.a aVar, int i5, Object obj, boolean z4) {
        C0495o c0495o = (C0495o) obj;
        C3.l.f(c0495o, "builder");
        double o5 = aVar.o(this.f8102b, i5);
        c0495o.b(c0495o.d() + 1);
        double[] dArr = c0495o.f8146a;
        int i6 = c0495o.f8147b;
        c0495o.f8147b = i6 + 1;
        dArr[i6] = o5;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [a4.o, java.lang.Object] */
    @Override // a4.AbstractC0481a
    public final Object g(Object obj) {
        double[] dArr = (double[]) obj;
        C3.l.f(dArr, "<this>");
        ?? obj2 = new Object();
        obj2.f8146a = dArr;
        obj2.f8147b = dArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // a4.X
    public final Object j() {
        return new double[0];
    }

    @Override // a4.X
    public final void k(Z3.b bVar, Object obj, int i5) {
        double[] dArr = (double[]) obj;
        C3.l.f(bVar, "encoder");
        C3.l.f(dArr, "content");
        for (int i6 = 0; i6 < i5; i6++) {
            double d5 = dArr[i6];
            J2.a aVar = (J2.a) bVar;
            W w4 = this.f8102b;
            C3.l.f(w4, "descriptor");
            aVar.T(w4, i6);
            aVar.h(d5);
        }
    }
}
