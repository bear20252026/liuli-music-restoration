package a4;

/* loaded from: classes.dex */
public final class d0 extends X {

    /* renamed from: c, reason: collision with root package name */
    public static final d0 f8114c = new X(e0.f8116a);

    @Override // a4.AbstractC0481a
    public final int d(Object obj) {
        short[] sArr = (short[]) obj;
        C3.l.f(sArr, "<this>");
        return sArr.length;
    }

    @Override // a4.AbstractC0494n, a4.AbstractC0481a
    public final void f(Z3.a aVar, int i5, Object obj, boolean z4) {
        c0 c0Var = (c0) obj;
        C3.l.f(c0Var, "builder");
        short d5 = aVar.d(this.f8102b, i5);
        c0Var.b(c0Var.d() + 1);
        short[] sArr = c0Var.f8110a;
        int i6 = c0Var.f8111b;
        c0Var.f8111b = i6 + 1;
        sArr[i6] = d5;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [a4.c0, java.lang.Object] */
    @Override // a4.AbstractC0481a
    public final Object g(Object obj) {
        short[] sArr = (short[]) obj;
        C3.l.f(sArr, "<this>");
        ?? obj2 = new Object();
        obj2.f8110a = sArr;
        obj2.f8111b = sArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // a4.X
    public final Object j() {
        return new short[0];
    }

    @Override // a4.X
    public final void k(Z3.b bVar, Object obj, int i5) {
        short[] sArr = (short[]) obj;
        C3.l.f(bVar, "encoder");
        C3.l.f(sArr, "content");
        for (int i6 = 0; i6 < i5; i6++) {
            short s5 = sArr[i6];
            J2.a aVar = (J2.a) bVar;
            W w4 = this.f8102b;
            C3.l.f(w4, "descriptor");
            aVar.T(w4, i6);
            aVar.i(s5);
        }
    }
}
