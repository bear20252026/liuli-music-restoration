package c3;

import b3.InterfaceC0546e;
import java.io.Serializable;
import java.util.Arrays;

/* renamed from: c3.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0613q extends d0 implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0546e f8905n;

    /* renamed from: o, reason: collision with root package name */
    public final d0 f8906o;

    public C0613q(InterfaceC0546e interfaceC0546e, d0 d0Var) {
        this.f8905n = interfaceC0546e;
        d0Var.getClass();
        this.f8906o = d0Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        InterfaceC0546e interfaceC0546e = this.f8905n;
        return this.f8906o.compare(interfaceC0546e.apply(obj), interfaceC0546e.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0613q)) {
            return false;
        }
        C0613q c0613q = (C0613q) obj;
        return this.f8905n.equals(c0613q.f8905n) && this.f8906o.equals(c0613q.f8906o);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8905n, this.f8906o});
    }

    public final String toString() {
        return this.f8906o + ".onResultOf(" + this.f8905n + ")";
    }
}
