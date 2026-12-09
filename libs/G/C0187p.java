package G;

/* renamed from: G.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0187p {

    /* renamed from: a, reason: collision with root package name */
    public final C0186o f2644a;

    /* renamed from: b, reason: collision with root package name */
    public final C0186o f2645b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f2646c;

    public C0187p(C0186o c0186o, C0186o c0186o2, boolean z4) {
        this.f2644a = c0186o;
        this.f2645b = c0186o2;
        this.f2646c = z4;
    }

    public static C0187p a(C0187p c0187p, C0186o c0186o, C0186o c0186o2, boolean z4, int i5) {
        if ((i5 & 1) != 0) {
            c0186o = c0187p.f2644a;
        }
        if ((i5 & 2) != 0) {
            c0186o2 = c0187p.f2645b;
        }
        c0187p.getClass();
        return new C0187p(c0186o, c0186o2, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0187p)) {
            return false;
        }
        C0187p c0187p = (C0187p) obj;
        return C3.l.a(this.f2644a, c0187p.f2644a) && C3.l.a(this.f2645b, c0187p.f2645b) && this.f2646c == c0187p.f2646c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2646c) + ((this.f2645b.hashCode() + (this.f2644a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Selection(start=" + this.f2644a + ", end=" + this.f2645b + ", handlesCrossed=" + this.f2646c + ')';
    }
}
