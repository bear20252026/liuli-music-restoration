package c3;

import java.util.Objects;

/* loaded from: classes.dex */
public final class j0 extends AbstractC0582K {

    /* renamed from: p, reason: collision with root package name */
    public final transient Object[] f8873p;

    /* renamed from: q, reason: collision with root package name */
    public final transient int f8874q;

    /* renamed from: r, reason: collision with root package name */
    public final transient int f8875r;

    public j0(Object[] objArr, int i5, int i6) {
        this.f8873p = objArr;
        this.f8874q = i5;
        this.f8875r = i6;
    }

    @Override // c3.AbstractC0577F
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        m4.l.l(i5, this.f8875r);
        Object obj = this.f8873p[(i5 * 2) + this.f8874q];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8875r;
    }
}
