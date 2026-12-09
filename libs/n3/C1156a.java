package n3;

import B1.s;
import C3.l;
import f1.AbstractC0703a;
import g0.C0743u;

/* renamed from: n3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1156a {

    /* renamed from: a, reason: collision with root package name */
    public final String f12759a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12760b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12761c;

    public C1156a(long j5, long j6, String str) {
        this.f12759a = str;
        this.f12760b = j5;
        this.f12761c = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1156a)) {
            return false;
        }
        C1156a c1156a = (C1156a) obj;
        return l.a(this.f12759a, c1156a.f12759a) && C0743u.d(this.f12760b, c1156a.f12760b) && C0743u.d(this.f12761c, c1156a.f12761c);
    }

    public final int hashCode() {
        int hashCode = this.f12759a.hashCode() * 31;
        int i5 = C0743u.f9688h;
        return Long.hashCode(this.f12761c) + AbstractC0703a.b(hashCode, 31, this.f12760b);
    }

    public final String toString() {
        String j5 = C0743u.j(this.f12760b);
        String j6 = C0743u.j(this.f12761c);
        StringBuilder sb = new StringBuilder("Accent(name=");
        sb.append(this.f12759a);
        sb.append(", color=");
        sb.append(j5);
        sb.append(", soft=");
        return s.l(sb, j6, ")");
    }
}
