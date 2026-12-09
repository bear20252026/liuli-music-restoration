package K;

/* renamed from: K.a1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0225a1 {

    /* renamed from: a, reason: collision with root package name */
    public final B.d f3861a;

    /* renamed from: b, reason: collision with root package name */
    public final B.d f3862b;

    /* renamed from: c, reason: collision with root package name */
    public final B.d f3863c;

    /* renamed from: d, reason: collision with root package name */
    public final B.d f3864d;

    /* renamed from: e, reason: collision with root package name */
    public final B.d f3865e;

    public C0225a1() {
        B.d dVar = Z0.f3853a;
        B.d dVar2 = Z0.f3854b;
        B.d dVar3 = Z0.f3855c;
        B.d dVar4 = Z0.f3856d;
        B.d dVar5 = Z0.f3857e;
        this.f3861a = dVar;
        this.f3862b = dVar2;
        this.f3863c = dVar3;
        this.f3864d = dVar4;
        this.f3865e = dVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0225a1)) {
            return false;
        }
        C0225a1 c0225a1 = (C0225a1) obj;
        return C3.l.a(this.f3861a, c0225a1.f3861a) && C3.l.a(this.f3862b, c0225a1.f3862b) && C3.l.a(this.f3863c, c0225a1.f3863c) && C3.l.a(this.f3864d, c0225a1.f3864d) && C3.l.a(this.f3865e, c0225a1.f3865e);
    }

    public final int hashCode() {
        return this.f3865e.hashCode() + ((this.f3864d.hashCode() + ((this.f3863c.hashCode() + ((this.f3862b.hashCode() + (this.f3861a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f3861a + ", small=" + this.f3862b + ", medium=" + this.f3863c + ", large=" + this.f3864d + ", extraLarge=" + this.f3865e + ')';
    }
}
