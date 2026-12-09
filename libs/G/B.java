package G;

import f0.C0699c;
import f1.AbstractC0703a;
import p.AbstractC1254i;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public final C.V f2508a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2509b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2510c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2511d;

    public B(C.V v4, long j5, int i5, boolean z4) {
        this.f2508a = v4;
        this.f2509b = j5;
        this.f2510c = i5;
        this.f2511d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b5 = (B) obj;
        return this.f2508a == b5.f2508a && C0699c.b(this.f2509b, b5.f2509b) && this.f2510c == b5.f2510c && this.f2511d == b5.f2511d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2511d) + ((AbstractC1254i.c(this.f2510c) + AbstractC0703a.b(this.f2508a.hashCode() * 31, 31, this.f2509b)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionHandleInfo(handle=");
        sb.append(this.f2508a);
        sb.append(", position=");
        sb.append((Object) C0699c.j(this.f2509b));
        sb.append(", anchor=");
        int i5 = this.f2510c;
        sb.append(i5 != 1 ? i5 != 2 ? i5 != 3 ? "null" : "Right" : "Middle" : "Left");
        sb.append(", visible=");
        sb.append(this.f2511d);
        sb.append(')');
        return sb.toString();
    }
}
