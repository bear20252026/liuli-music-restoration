package N0;

/* loaded from: classes.dex */
public final class h implements i {

    /* renamed from: a, reason: collision with root package name */
    public final int f5871a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5872b;

    public h(int i5, int i6) {
        this.f5871a = i5;
        this.f5872b = i6;
        if (i5 < 0 || i6 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i5 + " and " + i6 + " respectively.").toString());
        }
    }

    @Override // N0.i
    public final void a(j jVar) {
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 < this.f5871a) {
                int i8 = i7 + 1;
                int i9 = jVar.f5874o;
                if (i9 <= i8) {
                    i7 = i9;
                    break;
                } else {
                    i7 = (Character.isHighSurrogate(jVar.c((i9 - i8) + (-1))) && Character.isLowSurrogate(jVar.c(jVar.f5874o - i8))) ? i7 + 2 : i8;
                    i6++;
                }
            } else {
                break;
            }
        }
        int i10 = 0;
        while (true) {
            if (i5 >= this.f5872b) {
                break;
            }
            int i11 = i10 + 1;
            int i12 = jVar.f5875p + i11;
            J0.g gVar = (J0.g) jVar.f5878s;
            if (i12 >= gVar.e()) {
                i10 = gVar.e() - jVar.f5875p;
                break;
            } else {
                i10 = (Character.isHighSurrogate(jVar.c((jVar.f5875p + i11) + (-1))) && Character.isLowSurrogate(jVar.c(jVar.f5875p + i11))) ? i10 + 2 : i11;
                i5++;
            }
        }
        int i13 = jVar.f5875p;
        jVar.b(i13, i10 + i13);
        int i14 = jVar.f5874o;
        jVar.b(i14 - i7, i14);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f5871a == hVar.f5871a && this.f5872b == hVar.f5872b;
    }

    public final int hashCode() {
        return (this.f5871a * 31) + this.f5872b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.f5871a);
        sb.append(", lengthAfterCursor=");
        return B1.s.j(sb, this.f5872b, ')');
    }
}
