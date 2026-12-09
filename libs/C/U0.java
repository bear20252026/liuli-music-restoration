package C;

import p.AbstractC1254i;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1652v;

/* loaded from: classes.dex */
public final class U0 implements InterfaceC1652v {

    /* renamed from: b, reason: collision with root package name */
    public final N0 f816b;

    /* renamed from: c, reason: collision with root package name */
    public final int f817c;

    /* renamed from: d, reason: collision with root package name */
    public final N0.E f818d;

    /* renamed from: e, reason: collision with root package name */
    public final B3.a f819e;

    public U0(N0 n02, int i5, N0.E e5, B3.a aVar) {
        this.f816b = n02;
        this.f817c = i5;
        this.f818d = e5;
        this.f819e = aVar;
    }

    @Override // w0.InterfaceC1652v
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        AbstractC1624S b5 = interfaceC1615I.b(T0.a.a(j5, 0, 0, 0, Integer.MAX_VALUE, 7));
        int min = Math.min(b5.f16035o, T0.a.g(j5));
        return interfaceC1618L.l(b5.f16034n, min, C1315w.f13648n, new Y(min, 1, interfaceC1618L, this, b5));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U0)) {
            return false;
        }
        U0 u02 = (U0) obj;
        return C3.l.a(this.f816b, u02.f816b) && this.f817c == u02.f817c && C3.l.a(this.f818d, u02.f818d) && C3.l.a(this.f819e, u02.f819e);
    }

    public final int hashCode() {
        return this.f819e.hashCode() + ((this.f818d.hashCode() + AbstractC1254i.a(this.f817c, this.f816b.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f816b + ", cursorOffset=" + this.f817c + ", transformedText=" + this.f818d + ", textLayoutResultProvider=" + this.f819e + ')';
    }
}
