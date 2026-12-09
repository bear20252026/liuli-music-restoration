package J3;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class d implements k, e {

    /* renamed from: a, reason: collision with root package name */
    public final k f3393a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3394b;

    public d(k kVar, int i5) {
        C3.l.f(kVar, "sequence");
        this.f3393a = kVar;
        this.f3394b = i5;
        if (i5 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i5 + '.').toString());
    }

    @Override // J3.e
    public final k a(int i5) {
        int i6 = this.f3394b + i5;
        return i6 < 0 ? new d(this, i5) : new d(this.f3393a, i6);
    }

    @Override // J3.k
    public final Iterator iterator() {
        return new c(this);
    }
}
