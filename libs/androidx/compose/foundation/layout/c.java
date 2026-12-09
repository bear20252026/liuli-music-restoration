package androidx.compose.foundation.layout;

import C3.l;
import Z.g;
import Z.o;
import v.r;

/* loaded from: classes.dex */
public final class c implements r {

    /* renamed from: a, reason: collision with root package name */
    public final T0.b f8351a;

    /* renamed from: b, reason: collision with root package name */
    public final long f8352b;

    public c(long j5, T0.b bVar) {
        this.f8351a = bVar;
        this.f8352b = j5;
    }

    @Override // v.r
    public final o a(o oVar, g gVar) {
        return oVar.i(new BoxChildDataElement(gVar, false));
    }

    @Override // v.r
    public final o b() {
        return new BoxChildDataElement(Z.b.f7912r, true);
    }

    public final float c() {
        long j5 = this.f8352b;
        if (!T0.a.c(j5)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.f8351a.y0(T0.a.g(j5));
    }

    public final float d() {
        long j5 = this.f8352b;
        if (!T0.a.d(j5)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.f8351a.y0(T0.a.h(j5));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return l.a(this.f8351a, cVar.f8351a) && T0.a.b(this.f8352b, cVar.f8352b);
    }

    public final int hashCode() {
        return Long.hashCode(this.f8352b) + (this.f8351a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f8351a + ", constraints=" + ((Object) T0.a.l(this.f8352b)) + ')';
    }
}
