package a4;

/* loaded from: classes.dex */
public final class K extends X {

    /* renamed from: c, reason: collision with root package name */
    public static final K f8077c = new X(L.f8078a);

    @Override // a4.AbstractC0481a
    public final int d(Object obj) {
        long[] jArr = (long[]) obj;
        C3.l.f(jArr, "<this>");
        return jArr.length;
    }

    @Override // a4.AbstractC0494n, a4.AbstractC0481a
    public final void f(Z3.a aVar, int i5, Object obj, boolean z4) {
        J j5 = (J) obj;
        C3.l.f(j5, "builder");
        long e5 = aVar.e(this.f8102b, i5);
        j5.b(j5.d() + 1);
        long[] jArr = j5.f8075a;
        int i6 = j5.f8076b;
        j5.f8076b = i6 + 1;
        jArr[i6] = e5;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [a4.J, java.lang.Object] */
    @Override // a4.AbstractC0481a
    public final Object g(Object obj) {
        long[] jArr = (long[]) obj;
        C3.l.f(jArr, "<this>");
        ?? obj2 = new Object();
        obj2.f8075a = jArr;
        obj2.f8076b = jArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // a4.X
    public final Object j() {
        return new long[0];
    }

    @Override // a4.X
    public final void k(Z3.b bVar, Object obj, int i5) {
        long[] jArr = (long[]) obj;
        C3.l.f(bVar, "encoder");
        C3.l.f(jArr, "content");
        for (int i6 = 0; i6 < i5; i6++) {
            ((J2.a) bVar).X(this.f8102b, i6, jArr[i6]);
        }
    }
}
