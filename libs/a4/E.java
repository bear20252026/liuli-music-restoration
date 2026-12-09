package a4;

/* loaded from: classes.dex */
public final class E extends X {

    /* renamed from: c, reason: collision with root package name */
    public static final E f8065c = new X(F.f8066a);

    @Override // a4.AbstractC0481a
    public final int d(Object obj) {
        int[] iArr = (int[]) obj;
        C3.l.f(iArr, "<this>");
        return iArr.length;
    }

    @Override // a4.AbstractC0494n, a4.AbstractC0481a
    public final void f(Z3.a aVar, int i5, Object obj, boolean z4) {
        D d5 = (D) obj;
        C3.l.f(d5, "builder");
        int q5 = aVar.q(this.f8102b, i5);
        d5.b(d5.d() + 1);
        int[] iArr = d5.f8063a;
        int i6 = d5.f8064b;
        d5.f8064b = i6 + 1;
        iArr[i6] = q5;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [a4.D, java.lang.Object] */
    @Override // a4.AbstractC0481a
    public final Object g(Object obj) {
        int[] iArr = (int[]) obj;
        C3.l.f(iArr, "<this>");
        ?? obj2 = new Object();
        obj2.f8063a = iArr;
        obj2.f8064b = iArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // a4.X
    public final Object j() {
        return new int[0];
    }

    @Override // a4.X
    public final void k(Z3.b bVar, Object obj, int i5) {
        int[] iArr = (int[]) obj;
        C3.l.f(bVar, "encoder");
        C3.l.f(iArr, "content");
        for (int i6 = 0; i6 < i5; i6++) {
            ((J2.a) bVar).W(i6, iArr[i6], this.f8102b);
        }
    }
}
