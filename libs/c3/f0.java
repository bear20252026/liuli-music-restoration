package c3;

import java.util.Objects;

/* loaded from: classes.dex */
public final class f0 extends AbstractC0582K {

    /* renamed from: r, reason: collision with root package name */
    public static final f0 f8859r = new f0(0, new Object[0]);

    /* renamed from: p, reason: collision with root package name */
    public final transient Object[] f8860p;

    /* renamed from: q, reason: collision with root package name */
    public final transient int f8861q;

    public f0(int i5, Object[] objArr) {
        this.f8860p = objArr;
        this.f8861q = i5;
    }

    @Override // c3.AbstractC0582K, c3.AbstractC0577F
    public final int c(int i5, Object[] objArr) {
        Object[] objArr2 = this.f8860p;
        int i6 = this.f8861q;
        System.arraycopy(objArr2, 0, objArr, i5, i6);
        return i5 + i6;
    }

    @Override // c3.AbstractC0577F
    public final Object[] d() {
        return this.f8860p;
    }

    @Override // c3.AbstractC0577F
    public final int e() {
        return this.f8861q;
    }

    @Override // c3.AbstractC0577F
    public final int f() {
        return 0;
    }

    @Override // c3.AbstractC0577F
    public final boolean g() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        m4.l.l(i5, this.f8861q);
        Object obj = this.f8860p[i5];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8861q;
    }
}
