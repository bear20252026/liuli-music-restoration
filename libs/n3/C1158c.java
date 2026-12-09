package n3;

import f1.AbstractC0703a;
import p.AbstractC1254i;

/* renamed from: n3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1158c {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12763a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f12764b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f12765c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12766d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12767e;

    public C1158c(boolean z4, boolean z5, boolean z6, int i5, int i6) {
        this.f12763a = z4;
        this.f12764b = z5;
        this.f12765c = z6;
        this.f12766d = i5;
        this.f12767e = i6;
    }

    public final String a() {
        int i5 = this.f12767e;
        int i6 = this.f12766d;
        boolean z4 = this.f12763a;
        if (z4 && this.f12765c) {
            return "平板模式 · 横屏双栏 (" + i6 + "×" + i5 + "dp)";
        }
        if (z4) {
            return "平板模式 · 竖屏宽版 (" + i6 + "×" + i5 + "dp)";
        }
        if (this.f12764b) {
            return "大屏宽版模式 (" + i6 + "×" + i5 + "dp)";
        }
        return "手机模式 (" + i6 + "×" + i5 + "dp)";
    }

    public final boolean b() {
        return this.f12764b && (this.f12765c || this.f12766d >= 720);
    }

    public final int c(int i5) {
        int i6 = this.f12766d;
        return i6 >= 960 ? m4.d.q(i5 + 2, 4, 5) : i6 >= 600 ? m4.d.q(i5 + 1, 3, 4) : i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1158c)) {
            return false;
        }
        C1158c c1158c = (C1158c) obj;
        return this.f12763a == c1158c.f12763a && this.f12764b == c1158c.f12764b && this.f12765c == c1158c.f12765c && this.f12766d == c1158c.f12766d && this.f12767e == c1158c.f12767e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12767e) + AbstractC1254i.a(this.f12766d, AbstractC0703a.d(AbstractC0703a.d(Boolean.hashCode(this.f12763a) * 31, 31, this.f12764b), 31, this.f12765c), 31);
    }

    public final String toString() {
        return "DeviceInfo(isTablet=" + this.f12763a + ", isExpanded=" + this.f12764b + ", isLandscape=" + this.f12765c + ", widthDp=" + this.f12766d + ", heightDp=" + this.f12767e + ")";
    }
}
