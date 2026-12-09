package W0;

import N.C0389z;
import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final int f7626a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f7627b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7628c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7629d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f7630e;

    public y(boolean z4, boolean z5, boolean z6, int i5, boolean z7, boolean z8) {
        C0389z c0389z = k.f7584a;
        int i6 = !z4 ? 262152 : 262144;
        i6 = i5 == 2 ? i6 | 8192 : i6;
        i6 = z8 ? i6 : i6 | 512;
        boolean z9 = i5 == 1;
        this.f7626a = i6;
        this.f7627b = z9;
        this.f7628c = z5;
        this.f7629d = z6;
        this.f7630e = z7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f7626a == yVar.f7626a && this.f7627b == yVar.f7627b && this.f7628c == yVar.f7628c && this.f7629d == yVar.f7629d && this.f7630e == yVar.f7630e;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.d(this.f7626a * 31, 31, this.f7627b), 31, this.f7628c), 31, this.f7629d), 31, this.f7630e);
    }
}
