package N0;

/* loaded from: classes.dex */
public final class x implements i {

    /* renamed from: a, reason: collision with root package name */
    public final int f5904a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5905b;

    public x(int i5, int i6) {
        this.f5904a = i5;
        this.f5905b = i6;
    }

    @Override // N0.i
    public final void a(j jVar) {
        int q5 = m4.d.q(this.f5904a, 0, ((J0.g) jVar.f5878s).e());
        int q6 = m4.d.q(this.f5905b, 0, ((J0.g) jVar.f5878s).e());
        if (q5 < q6) {
            jVar.i(q5, q6);
        } else {
            jVar.i(q6, q5);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f5904a == xVar.f5904a && this.f5905b == xVar.f5905b;
    }

    public final int hashCode() {
        return (this.f5904a * 31) + this.f5905b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetSelectionCommand(start=");
        sb.append(this.f5904a);
        sb.append(", end=");
        return B1.s.j(sb, this.f5905b, ')');
    }
}
