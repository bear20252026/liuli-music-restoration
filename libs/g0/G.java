package g0;

import f0.C0700d;

/* loaded from: classes.dex */
public final class G extends I {

    /* renamed from: a, reason: collision with root package name */
    public final C0700d f9592a;

    public G(C0700d c0700d) {
        this.f9592a = c0700d;
    }

    @Override // g0.I
    public final C0700d a() {
        return this.f9592a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof G) {
            return C3.l.a(this.f9592a, ((G) obj).f9592a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9592a.hashCode();
    }
}
