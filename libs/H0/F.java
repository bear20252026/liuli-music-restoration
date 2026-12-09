package H0;

import f1.AbstractC0703a;
import java.util.List;
import p.AbstractC1254i;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public final C0205f f2826a;

    /* renamed from: b, reason: collision with root package name */
    public final J f2827b;

    /* renamed from: c, reason: collision with root package name */
    public final List f2828c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2829d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f2830e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2831f;

    /* renamed from: g, reason: collision with root package name */
    public final T0.b f2832g;

    /* renamed from: h, reason: collision with root package name */
    public final T0.k f2833h;

    /* renamed from: i, reason: collision with root package name */
    public final M0.d f2834i;

    /* renamed from: j, reason: collision with root package name */
    public final long f2835j;

    public F(C0205f c0205f, J j5, List list, int i5, boolean z4, int i6, T0.b bVar, T0.k kVar, M0.d dVar, long j6) {
        this.f2826a = c0205f;
        this.f2827b = j5;
        this.f2828c = list;
        this.f2829d = i5;
        this.f2830e = z4;
        this.f2831f = i6;
        this.f2832g = bVar;
        this.f2833h = kVar;
        this.f2834i = dVar;
        this.f2835j = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f5 = (F) obj;
        return C3.l.a(this.f2826a, f5.f2826a) && C3.l.a(this.f2827b, f5.f2827b) && C3.l.a(this.f2828c, f5.f2828c) && this.f2829d == f5.f2829d && this.f2830e == f5.f2830e && q0.c.q(this.f2831f, f5.f2831f) && C3.l.a(this.f2832g, f5.f2832g) && this.f2833h == f5.f2833h && C3.l.a(this.f2834i, f5.f2834i) && T0.a.b(this.f2835j, f5.f2835j);
    }

    public final int hashCode() {
        return Long.hashCode(this.f2835j) + ((this.f2834i.hashCode() + ((this.f2833h.hashCode() + ((this.f2832g.hashCode() + AbstractC1254i.a(this.f2831f, AbstractC0703a.d((AbstractC0703a.c((this.f2827b.hashCode() + (this.f2826a.hashCode() * 31)) * 31, 31, this.f2828c) + this.f2829d) * 31, 31, this.f2830e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.f2826a);
        sb.append(", style=");
        sb.append(this.f2827b);
        sb.append(", placeholders=");
        sb.append(this.f2828c);
        sb.append(", maxLines=");
        sb.append(this.f2829d);
        sb.append(", softWrap=");
        sb.append(this.f2830e);
        sb.append(", overflow=");
        int i5 = this.f2831f;
        sb.append((Object) (q0.c.q(i5, 1) ? "Clip" : q0.c.q(i5, 2) ? "Ellipsis" : q0.c.q(i5, 3) ? "Visible" : "Invalid"));
        sb.append(", density=");
        sb.append(this.f2832g);
        sb.append(", layoutDirection=");
        sb.append(this.f2833h);
        sb.append(", fontFamilyResolver=");
        sb.append(this.f2834i);
        sb.append(", constraints=");
        sb.append((Object) T0.a.l(this.f2835j));
        sb.append(')');
        return sb.toString();
    }
}
