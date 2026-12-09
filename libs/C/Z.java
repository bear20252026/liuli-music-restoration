package C;

import p.AbstractC1254i;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1652v;

/* loaded from: classes.dex */
public final class Z implements InterfaceC1652v {

    /* renamed from: b, reason: collision with root package name */
    public final N0 f836b;

    /* renamed from: c, reason: collision with root package name */
    public final int f837c;

    /* renamed from: d, reason: collision with root package name */
    public final N0.E f838d;

    /* renamed from: e, reason: collision with root package name */
    public final B3.a f839e;

    public Z(N0 n02, int i5, N0.E e5, B3.a aVar) {
        this.f836b = n02;
        this.f837c = i5;
        this.f838d = e5;
        this.f839e = aVar;
    }

    @Override // w0.InterfaceC1652v
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        AbstractC1624S b5 = interfaceC1615I.b(interfaceC1615I.e0(T0.a.g(j5)) < T0.a.h(j5) ? j5 : T0.a.a(j5, 0, Integer.MAX_VALUE, 0, 0, 13));
        int min = Math.min(b5.f16034n, T0.a.h(j5));
        return interfaceC1618L.l(min, b5.f16035o, C1315w.f13648n, new Y(min, 0, interfaceC1618L, this, b5));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z4 = (Z) obj;
        return C3.l.a(this.f836b, z4.f836b) && this.f837c == z4.f837c && C3.l.a(this.f838d, z4.f838d) && C3.l.a(this.f839e, z4.f839e);
    }

    public final int hashCode() {
        return this.f839e.hashCode() + ((this.f838d.hashCode() + AbstractC1254i.a(this.f837c, this.f836b.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f836b + ", cursorOffset=" + this.f837c + ", transformedText=" + this.f838d + ", textLayoutResultProvider=" + this.f839e + ')';
    }
}
