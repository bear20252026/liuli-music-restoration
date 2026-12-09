package g0;

import f0.C0700d;
import f0.C0701e;

/* loaded from: classes.dex */
public final class H extends I {

    /* renamed from: a, reason: collision with root package name */
    public final C0701e f9593a;

    /* renamed from: b, reason: collision with root package name */
    public final C0732i f9594b;

    public H(C0701e c0701e) {
        C0732i c0732i;
        this.f9593a = c0701e;
        if (e3.g.E(c0701e)) {
            c0732i = null;
        } else {
            c0732i = L.h();
            J.b(c0732i, c0701e);
        }
        this.f9594b = c0732i;
    }

    @Override // g0.I
    public final C0700d a() {
        C0701e c0701e = this.f9593a;
        return new C0700d(c0701e.f9521a, c0701e.f9522b, c0701e.f9523c, c0701e.f9524d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof H) {
            return C3.l.a(this.f9593a, ((H) obj).f9593a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9593a.hashCode();
    }
}
