package x1;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: c, reason: collision with root package name */
    public static final s f16709c = new s(-1, -1);

    /* renamed from: a, reason: collision with root package name */
    public final int f16710a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16711b;

    static {
        new s(0, 0);
    }

    public s(int i5, int i6) {
        c.d((i5 == -1 || i5 >= 0) && (i6 == -1 || i6 >= 0));
        this.f16710a = i5;
        this.f16711b = i6;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f16710a == sVar.f16710a && this.f16711b == sVar.f16711b;
    }

    public final int hashCode() {
        int i5 = this.f16710a;
        return ((i5 >>> 16) | (i5 << 16)) ^ this.f16711b;
    }

    public final String toString() {
        return this.f16710a + "x" + this.f16711b;
    }
}
