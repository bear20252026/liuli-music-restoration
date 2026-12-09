package N0;

import H0.C0205f;

/* loaded from: classes.dex */
public final class w implements i {

    /* renamed from: a, reason: collision with root package name */
    public final C0205f f5902a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5903b;

    public w(String str, int i5) {
        this.f5902a = new C0205f(str, null, 6);
        this.f5903b = i5;
    }

    @Override // N0.i
    public final void a(j jVar) {
        int i5 = jVar.f5876q;
        boolean z4 = i5 != -1;
        C0205f c0205f = this.f5902a;
        if (z4) {
            jVar.f(i5, jVar.f5877r, c0205f.f2873a);
            String str = c0205f.f2873a;
            if (str.length() > 0) {
                jVar.g(i5, str.length() + i5);
            }
        } else {
            int i6 = jVar.f5874o;
            jVar.f(i6, jVar.f5875p, c0205f.f2873a);
            String str2 = c0205f.f2873a;
            if (str2.length() > 0) {
                jVar.g(i6, str2.length() + i6);
            }
        }
        int i7 = jVar.f5874o;
        int i8 = jVar.f5875p;
        int i9 = i7 == i8 ? i8 : -1;
        int i10 = this.f5903b;
        int q5 = m4.d.q(i10 > 0 ? (i9 + i10) - 1 : (i9 + i10) - c0205f.f2873a.length(), 0, ((J0.g) jVar.f5878s).e());
        jVar.i(q5, q5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return C3.l.a(this.f5902a.f2873a, wVar.f5902a.f2873a) && this.f5903b == wVar.f5903b;
    }

    public final int hashCode() {
        return (this.f5902a.f2873a.hashCode() * 31) + this.f5903b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.f5902a.f2873a);
        sb.append("', newCursorPosition=");
        return B1.s.j(sb, this.f5903b, ')');
    }
}
