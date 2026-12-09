package p3;

import java.util.RandomAccess;

/* renamed from: p3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1296d extends AbstractC1297e implements RandomAccess {

    /* renamed from: n, reason: collision with root package name */
    public final AbstractC1297e f13635n;

    /* renamed from: o, reason: collision with root package name */
    public final int f13636o;

    /* renamed from: p, reason: collision with root package name */
    public final int f13637p;

    public C1296d(AbstractC1297e abstractC1297e, int i5, int i6) {
        C3.l.f(abstractC1297e, "list");
        this.f13635n = abstractC1297e;
        this.f13636o = i5;
        e3.g.v(i5, i6, abstractC1297e.a());
        this.f13637p = i6 - i5;
    }

    @Override // p3.AbstractC1293a
    public final int a() {
        return this.f13637p;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        int i6 = this.f13637p;
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException(B1.s.e(i5, i6, "index: ", ", size: "));
        }
        return this.f13635n.get(this.f13636o + i5);
    }
}
