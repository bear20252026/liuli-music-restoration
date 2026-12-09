package k3;

import java.util.List;
import p.AbstractC1254i;

/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f10863a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10864b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10865c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10866d;

    /* renamed from: e, reason: collision with root package name */
    public final List f10867e;

    public d0(int i5, int i6, int i7, String str, List list) {
        this.f10863a = i5;
        this.f10864b = i6;
        this.f10865c = i7;
        this.f10866d = str;
        this.f10867e = list;
    }

    public final List a() {
        return this.f10867e;
    }

    public final int b() {
        return this.f10864b;
    }

    public final String c() {
        return this.f10866d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f10863a == d0Var.f10863a && this.f10864b == d0Var.f10864b && this.f10865c == d0Var.f10865c && C3.l.a(this.f10866d, d0Var.f10866d) && C3.l.a(this.f10867e, d0Var.f10867e);
    }

    public final int hashCode() {
        return this.f10867e.hashCode() + B1.s.a(AbstractC1254i.a(this.f10865c, AbstractC1254i.a(this.f10864b, Integer.hashCode(this.f10863a) * 31, 31), 31), 31, this.f10866d);
    }

    public final String toString() {
        return "LockThemeVisuals(heroRes=" + this.f10863a + ", portraitRes=" + this.f10864b + ", badgeRes=" + this.f10865c + ", tagLine=" + this.f10866d + ", gradientColors=" + this.f10867e + ")";
    }
}
