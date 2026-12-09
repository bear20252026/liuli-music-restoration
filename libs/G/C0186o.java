package G;

import p.AbstractC1254i;

/* renamed from: G.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0186o {

    /* renamed from: a, reason: collision with root package name */
    public final S0.h f2641a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2642b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2643c;

    public C0186o(S0.h hVar, int i5, long j5) {
        this.f2641a = hVar;
        this.f2642b = i5;
        this.f2643c = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0186o)) {
            return false;
        }
        C0186o c0186o = (C0186o) obj;
        return this.f2641a == c0186o.f2641a && this.f2642b == c0186o.f2642b && this.f2643c == c0186o.f2643c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2643c) + AbstractC1254i.a(this.f2642b, this.f2641a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AnchorInfo(direction=" + this.f2641a + ", offset=" + this.f2642b + ", selectableId=" + this.f2643c + ')';
    }
}
