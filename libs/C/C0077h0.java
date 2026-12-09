package C;

/* renamed from: C.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0077h0 {

    /* renamed from: g, reason: collision with root package name */
    public static final C0077h0 f882g = new C0077h0(null, null, 63);

    /* renamed from: a, reason: collision with root package name */
    public final B3.c f883a;

    /* renamed from: b, reason: collision with root package name */
    public final B3.c f884b;

    /* renamed from: c, reason: collision with root package name */
    public final B3.c f885c;

    /* renamed from: d, reason: collision with root package name */
    public final B3.c f886d;

    /* renamed from: e, reason: collision with root package name */
    public final B3.c f887e;

    /* renamed from: f, reason: collision with root package name */
    public final B3.c f888f;

    public C0077h0(B3.c cVar, B3.c cVar2, int i5) {
        cVar = (i5 & 1) != 0 ? null : cVar;
        cVar2 = (i5 & 16) != 0 ? null : cVar2;
        this.f883a = cVar;
        this.f884b = null;
        this.f885c = null;
        this.f886d = null;
        this.f887e = cVar2;
        this.f888f = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0077h0)) {
            return false;
        }
        C0077h0 c0077h0 = (C0077h0) obj;
        return this.f883a == c0077h0.f883a && this.f884b == c0077h0.f884b && this.f885c == c0077h0.f885c && this.f886d == c0077h0.f886d && this.f887e == c0077h0.f887e && this.f888f == c0077h0.f888f;
    }

    public final int hashCode() {
        B3.c cVar = this.f883a;
        int hashCode = (cVar != null ? cVar.hashCode() : 0) * 31;
        B3.c cVar2 = this.f884b;
        int hashCode2 = (hashCode + (cVar2 != null ? cVar2.hashCode() : 0)) * 31;
        B3.c cVar3 = this.f885c;
        int hashCode3 = (hashCode2 + (cVar3 != null ? cVar3.hashCode() : 0)) * 31;
        B3.c cVar4 = this.f886d;
        int hashCode4 = (hashCode3 + (cVar4 != null ? cVar4.hashCode() : 0)) * 31;
        B3.c cVar5 = this.f887e;
        int hashCode5 = (hashCode4 + (cVar5 != null ? cVar5.hashCode() : 0)) * 31;
        B3.c cVar6 = this.f888f;
        return hashCode5 + (cVar6 != null ? cVar6.hashCode() : 0);
    }
}
