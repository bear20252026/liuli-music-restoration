package N0;

import H0.C0205f;
import H0.I;
import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final C0205f f5906a;

    /* renamed from: b, reason: collision with root package name */
    public final long f5907b;

    /* renamed from: c, reason: collision with root package name */
    public final I f5908c;

    static {
        E.v vVar = W.m.f7549a;
    }

    public y(C0205f c0205f, long j5, I i5) {
        I i6;
        this.f5906a = c0205f;
        this.f5907b = J2.a.I(j5, c0205f.f2873a.length());
        if (i5 != null) {
            i6 = new I(J2.a.I(i5.f2848a, c0205f.f2873a.length()));
        } else {
            i6 = null;
        }
        this.f5908c = i6;
    }

    public static y a(y yVar, C0205f c0205f, long j5, int i5) {
        if ((i5 & 1) != 0) {
            c0205f = yVar.f5906a;
        }
        if ((i5 & 2) != 0) {
            j5 = yVar.f5907b;
        }
        I i6 = (i5 & 4) != 0 ? yVar.f5908c : null;
        yVar.getClass();
        return new y(c0205f, j5, i6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return I.a(this.f5907b, yVar.f5907b) && C3.l.a(this.f5908c, yVar.f5908c) && C3.l.a(this.f5906a, yVar.f5906a);
    }

    public final int hashCode() {
        int hashCode = this.f5906a.hashCode() * 31;
        int i5 = I.f2847c;
        int b5 = AbstractC0703a.b(hashCode, 31, this.f5907b);
        I i6 = this.f5908c;
        return b5 + (i6 != null ? Long.hashCode(i6.f2848a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f5906a) + "', selection=" + ((Object) I.g(this.f5907b)) + ", composition=" + this.f5908c + ')';
    }

    public y(String str, long j5, int i5) {
        this(new C0205f((i5 & 1) != 0 ? "" : str, null, 6), (i5 & 2) != 0 ? I.f2846b : j5, (I) null);
    }
}
