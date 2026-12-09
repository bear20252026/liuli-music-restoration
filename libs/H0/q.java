package H0;

import f1.AbstractC0703a;
import p.AbstractC1254i;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final C0200a f2911a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2912b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2913c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2914d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2915e;

    /* renamed from: f, reason: collision with root package name */
    public final float f2916f;

    /* renamed from: g, reason: collision with root package name */
    public final float f2917g;

    public q(C0200a c0200a, int i5, int i6, int i7, int i8, float f5, float f6) {
        this.f2911a = c0200a;
        this.f2912b = i5;
        this.f2913c = i6;
        this.f2914d = i7;
        this.f2915e = i8;
        this.f2916f = f5;
        this.f2917g = f6;
    }

    public final long a(long j5, boolean z4) {
        if (z4) {
            int i5 = I.f2847c;
            long j6 = I.f2846b;
            if (I.a(j5, j6)) {
                return j6;
            }
        }
        int i6 = I.f2847c;
        int i7 = (int) (j5 >> 32);
        int i8 = this.f2912b;
        return J2.a.w(i7 + i8, ((int) (j5 & 4294967295L)) + i8);
    }

    public final int b(int i5) {
        int i6 = this.f2913c;
        int i7 = this.f2912b;
        return m4.d.q(i5, i7, i6) - i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return C3.l.a(this.f2911a, qVar.f2911a) && this.f2912b == qVar.f2912b && this.f2913c == qVar.f2913c && this.f2914d == qVar.f2914d && this.f2915e == qVar.f2915e && Float.compare(this.f2916f, qVar.f2916f) == 0 && Float.compare(this.f2917g, qVar.f2917g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2917g) + AbstractC0703a.a(this.f2916f, AbstractC1254i.a(this.f2915e, AbstractC1254i.a(this.f2914d, AbstractC1254i.a(this.f2913c, AbstractC1254i.a(this.f2912b, this.f2911a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.f2911a);
        sb.append(", startIndex=");
        sb.append(this.f2912b);
        sb.append(", endIndex=");
        sb.append(this.f2913c);
        sb.append(", startLineIndex=");
        sb.append(this.f2914d);
        sb.append(", endLineIndex=");
        sb.append(this.f2915e);
        sb.append(", top=");
        sb.append(this.f2916f);
        sb.append(", bottom=");
        return AbstractC0703a.i(sb, this.f2917g, ')');
    }
}
