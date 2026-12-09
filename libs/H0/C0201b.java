package H0;

import p.AbstractC1254i;

/* renamed from: H0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0201b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2861a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2862b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2863c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2864d;

    public /* synthetic */ C0201b(int i5, int i6, Object obj) {
        this(obj, i5, i6, "");
    }

    public final C0203d a(int i5) {
        int i6 = this.f2863c;
        if (i6 != Integer.MIN_VALUE) {
            i5 = i6;
        }
        if (i5 == Integer.MIN_VALUE) {
            throw new IllegalStateException("Item.end should be set first".toString());
        }
        return new C0203d(this.f2861a, this.f2862b, i5, this.f2864d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0201b)) {
            return false;
        }
        C0201b c0201b = (C0201b) obj;
        return C3.l.a(this.f2861a, c0201b.f2861a) && this.f2862b == c0201b.f2862b && this.f2863c == c0201b.f2863c && C3.l.a(this.f2864d, c0201b.f2864d);
    }

    public final int hashCode() {
        Object obj = this.f2861a;
        return this.f2864d.hashCode() + AbstractC1254i.a(this.f2863c, AbstractC1254i.a(this.f2862b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MutableRange(item=");
        sb.append(this.f2861a);
        sb.append(", start=");
        sb.append(this.f2862b);
        sb.append(", end=");
        sb.append(this.f2863c);
        sb.append(", tag=");
        return B1.s.k(sb, this.f2864d, ')');
    }

    public C0201b(Object obj, int i5, int i6, String str) {
        this.f2861a = obj;
        this.f2862b = i5;
        this.f2863c = i6;
        this.f2864d = str;
    }
}
