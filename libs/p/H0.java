package p;

/* loaded from: classes.dex */
public final class H0 {

    /* renamed from: a, reason: collision with root package name */
    public final r f13215a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1274z f13216b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13217c;

    public H0(r rVar, InterfaceC1274z interfaceC1274z, int i5) {
        this.f13215a = rVar;
        this.f13216b = interfaceC1274z;
        this.f13217c = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H0)) {
            return false;
        }
        H0 h02 = (H0) obj;
        return C3.l.a(this.f13215a, h02.f13215a) && C3.l.a(this.f13216b, h02.f13216b) && this.f13217c == h02.f13217c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f13217c) + ((this.f13216b.hashCode() + (this.f13215a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.f13215a + ", easing=" + this.f13216b + ", arcMode=" + ((Object) ("ArcMode(value=" + this.f13217c + ')')) + ')';
    }
}
