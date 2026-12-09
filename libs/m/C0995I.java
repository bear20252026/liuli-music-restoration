package m;

import p3.AbstractC1287A;

/* renamed from: m.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0995I extends AbstractC1287A {

    /* renamed from: n, reason: collision with root package name */
    public int f11549n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0994H f11550o;

    public C0995I(C0994H c0994h) {
        this.f11550o = c0994h;
    }

    @Override // p3.AbstractC1287A
    public final int a() {
        int i5 = this.f11549n;
        this.f11549n = i5 + 1;
        return this.f11550o.d(i5);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11549n < this.f11550o.f();
    }
}
