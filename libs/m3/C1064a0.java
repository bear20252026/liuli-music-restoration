package m3;

import p.AbstractC1254i;

/* renamed from: m3.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1064a0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f12271a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12272b;

    /* renamed from: c, reason: collision with root package name */
    public final B3.a f12273c;

    /* renamed from: d, reason: collision with root package name */
    public final String f12274d;

    public C1064a0(String str, int i5, B3.a aVar, String str2) {
        C3.l.f(aVar, "onClick");
        this.f12271a = str;
        this.f12272b = i5;
        this.f12273c = aVar;
        this.f12274d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1064a0)) {
            return false;
        }
        C1064a0 c1064a0 = (C1064a0) obj;
        return C3.l.a(this.f12271a, c1064a0.f12271a) && this.f12272b == c1064a0.f12272b && C3.l.a(this.f12273c, c1064a0.f12273c) && C3.l.a(this.f12274d, c1064a0.f12274d);
    }

    public final int hashCode() {
        int hashCode = (this.f12273c.hashCode() + AbstractC1254i.a(this.f12272b, this.f12271a.hashCode() * 31, 31)) * 31;
        String str = this.f12274d;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "E(label=" + this.f12271a + ", icon=" + this.f12272b + ", onClick=" + this.f12273c + ", badge=" + this.f12274d + ")";
    }
}
