package N0;

/* loaded from: classes.dex */
public final class g implements i {

    /* renamed from: a, reason: collision with root package name */
    public final int f5869a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5870b;

    public g(int i5, int i6) {
        this.f5869a = i5;
        this.f5870b = i6;
        if (i5 < 0 || i6 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i5 + " and " + i6 + " respectively.").toString());
        }
    }

    @Override // N0.i
    public final void a(j jVar) {
        int i5 = jVar.f5875p;
        int i6 = this.f5870b;
        int i7 = i5 + i6;
        int i8 = (i5 ^ i7) & (i6 ^ i7);
        J0.g gVar = (J0.g) jVar.f5878s;
        if (i8 < 0) {
            i7 = gVar.e();
        }
        jVar.b(jVar.f5875p, Math.min(i7, gVar.e()));
        int i9 = jVar.f5874o;
        int i10 = this.f5869a;
        int i11 = i9 - i10;
        if (((i9 ^ i11) & (i10 ^ i9)) < 0) {
            i11 = 0;
        }
        jVar.b(Math.max(0, i11), jVar.f5874o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f5869a == gVar.f5869a && this.f5870b == gVar.f5870b;
    }

    public final int hashCode() {
        return (this.f5869a * 31) + this.f5870b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb.append(this.f5869a);
        sb.append(", lengthAfterCursor=");
        return B1.s.j(sb, this.f5870b, ')');
    }
}
