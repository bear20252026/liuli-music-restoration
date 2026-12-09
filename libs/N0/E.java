package N0;

import H0.C0205f;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public final C0205f f5839a;

    /* renamed from: b, reason: collision with root package name */
    public final s f5840b;

    public E(C0205f c0205f, s sVar) {
        this.f5839a = c0205f;
        this.f5840b = sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e5 = (E) obj;
        return C3.l.a(this.f5839a, e5.f5839a) && C3.l.a(this.f5840b, e5.f5840b);
    }

    public final int hashCode() {
        return this.f5840b.hashCode() + (this.f5839a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f5839a) + ", offsetMapping=" + this.f5840b + ')';
    }
}
