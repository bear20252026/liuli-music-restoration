package c3;

import java.util.AbstractMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class g0 extends AbstractC0582K {

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ h0 f8863p;

    public g0(h0 h0Var) {
        this.f8863p = h0Var;
    }

    @Override // c3.AbstractC0577F
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        h0 h0Var = this.f8863p;
        m4.l.l(i5, h0Var.f8867t);
        int i6 = i5 * 2;
        int i7 = h0Var.f8866s;
        Object[] objArr = h0Var.f8865r;
        Object obj = objArr[i6 + i7];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i6 + (i7 ^ 1)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8863p.f8867t;
    }
}
