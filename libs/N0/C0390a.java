package N0;

import H0.C0205f;

/* renamed from: N0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0390a implements i {

    /* renamed from: a, reason: collision with root package name */
    public final C0205f f5842a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5843b;

    public C0390a(C0205f c0205f, int i5) {
        this.f5842a = c0205f;
        this.f5843b = i5;
    }

    @Override // N0.i
    public final void a(j jVar) {
        int i5 = jVar.f5876q;
        boolean z4 = i5 != -1;
        C0205f c0205f = this.f5842a;
        if (z4) {
            jVar.f(i5, jVar.f5877r, c0205f.f2873a);
        } else {
            jVar.f(jVar.f5874o, jVar.f5875p, c0205f.f2873a);
        }
        int i6 = jVar.f5874o;
        int i7 = jVar.f5875p;
        int i8 = i6 == i7 ? i7 : -1;
        int i9 = this.f5843b;
        int q5 = m4.d.q(i9 > 0 ? (i8 + i9) - 1 : (i8 + i9) - c0205f.f2873a.length(), 0, ((J0.g) jVar.f5878s).e());
        jVar.i(q5, q5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0390a)) {
            return false;
        }
        C0390a c0390a = (C0390a) obj;
        return C3.l.a(this.f5842a.f2873a, c0390a.f5842a.f2873a) && this.f5843b == c0390a.f5843b;
    }

    public final int hashCode() {
        return (this.f5842a.f2873a.hashCode() * 31) + this.f5843b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommitTextCommand(text='");
        sb.append(this.f5842a.f2873a);
        sb.append("', newCursorPosition=");
        return B1.s.j(sb, this.f5843b, ')');
    }

    public C0390a(String str, int i5) {
        this(new C0205f(str, null, 6), i5);
    }
}
