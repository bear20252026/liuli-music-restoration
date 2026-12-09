package c1;

import B1.s;
import android.graphics.Insets;

/* renamed from: c1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0563c {

    /* renamed from: e, reason: collision with root package name */
    public static final C0563c f8766e = new C0563c(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f8767a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8768b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8769c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8770d;

    public C0563c(int i5, int i6, int i7, int i8) {
        this.f8767a = i5;
        this.f8768b = i6;
        this.f8769c = i7;
        this.f8770d = i8;
    }

    public static C0563c a(C0563c c0563c, C0563c c0563c2) {
        return b(Math.max(c0563c.f8767a, c0563c2.f8767a), Math.max(c0563c.f8768b, c0563c2.f8768b), Math.max(c0563c.f8769c, c0563c2.f8769c), Math.max(c0563c.f8770d, c0563c2.f8770d));
    }

    public static C0563c b(int i5, int i6, int i7, int i8) {
        return (i5 == 0 && i6 == 0 && i7 == 0 && i8 == 0) ? f8766e : new C0563c(i5, i6, i7, i8);
    }

    public static C0563c c(Insets insets) {
        int i5;
        int i6;
        int i7;
        int i8;
        i5 = insets.left;
        i6 = insets.top;
        i7 = insets.right;
        i8 = insets.bottom;
        return b(i5, i6, i7, i8);
    }

    public final Insets d() {
        return AbstractC0562b.a(this.f8767a, this.f8768b, this.f8769c, this.f8770d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0563c.class != obj.getClass()) {
            return false;
        }
        C0563c c0563c = (C0563c) obj;
        return this.f8770d == c0563c.f8770d && this.f8767a == c0563c.f8767a && this.f8769c == c0563c.f8769c && this.f8768b == c0563c.f8768b;
    }

    public final int hashCode() {
        return (((((this.f8767a * 31) + this.f8768b) * 31) + this.f8769c) * 31) + this.f8770d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.f8767a);
        sb.append(", top=");
        sb.append(this.f8768b);
        sb.append(", right=");
        sb.append(this.f8769c);
        sb.append(", bottom=");
        return s.j(sb, this.f8770d, '}');
    }
}
