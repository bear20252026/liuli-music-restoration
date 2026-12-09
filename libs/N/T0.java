package N;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class T0 implements Iterable, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final E0 f5587n;

    /* renamed from: o, reason: collision with root package name */
    public final int f5588o;

    /* renamed from: p, reason: collision with root package name */
    public final C0346d f5589p;

    public T0(E0 e02, int i5, M m2, C0346d c0346d) {
        this.f5587n = e02;
        this.f5588o = i5;
        this.f5589p = c0346d;
        m2.getClass();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new L(this.f5587n, this.f5588o, null, this.f5589p);
    }
}
