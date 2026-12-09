package N0;

/* loaded from: classes.dex */
public final class v implements i {

    /* renamed from: a, reason: collision with root package name */
    public final int f5900a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5901b;

    public v(int i5, int i6) {
        this.f5900a = i5;
        this.f5901b = i6;
    }

    @Override // N0.i
    public final void a(j jVar) {
        if (jVar.f5876q != -1) {
            jVar.f5876q = -1;
            jVar.f5877r = -1;
        }
        J0.g gVar = (J0.g) jVar.f5878s;
        int q5 = m4.d.q(this.f5900a, 0, gVar.e());
        int q6 = m4.d.q(this.f5901b, 0, gVar.e());
        if (q5 != q6) {
            if (q5 < q6) {
                jVar.g(q5, q6);
            } else {
                jVar.g(q6, q5);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f5900a == vVar.f5900a && this.f5901b == vVar.f5901b;
    }

    public final int hashCode() {
        return (this.f5900a * 31) + this.f5901b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.f5900a);
        sb.append(", end=");
        return B1.s.j(sb, this.f5901b, ')');
    }
}
