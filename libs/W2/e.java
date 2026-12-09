package W2;

import C3.l;

/* loaded from: classes.dex */
public final class e implements h {

    /* renamed from: b, reason: collision with root package name */
    public final g f7668b;

    public e(g gVar) {
        this.f7668b = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            if (l.a(this.f7668b, ((e) obj).f7668b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7668b.hashCode();
    }

    @Override // W2.h
    public final Object j(K2.i iVar) {
        return this.f7668b;
    }
}
