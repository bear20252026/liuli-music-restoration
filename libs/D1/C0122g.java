package D1;

import android.text.TextUtils;
import u1.C1530q;

/* renamed from: D1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0122g {

    /* renamed from: a, reason: collision with root package name */
    public final String f1571a;

    /* renamed from: b, reason: collision with root package name */
    public final C1530q f1572b;

    /* renamed from: c, reason: collision with root package name */
    public final C1530q f1573c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1574d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1575e;

    public C0122g(String str, C1530q c1530q, C1530q c1530q2, int i5, int i6) {
        x1.c.d(i5 == 0 || i6 == 0);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.f1571a = str;
        c1530q.getClass();
        this.f1572b = c1530q;
        c1530q2.getClass();
        this.f1573c = c1530q2;
        this.f1574d = i5;
        this.f1575e = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0122g.class != obj.getClass()) {
            return false;
        }
        C0122g c0122g = (C0122g) obj;
        return this.f1574d == c0122g.f1574d && this.f1575e == c0122g.f1575e && this.f1571a.equals(c0122g.f1571a) && this.f1572b.equals(c0122g.f1572b) && this.f1573c.equals(c0122g.f1573c);
    }

    public final int hashCode() {
        return this.f1573c.hashCode() + ((this.f1572b.hashCode() + B1.s.a((((527 + this.f1574d) * 31) + this.f1575e) * 31, 31, this.f1571a)) * 31);
    }
}
