package s3;

import B1.s;
import C3.l;
import java.io.Serializable;

/* renamed from: s3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1487c implements InterfaceC1493i, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1493i f14693n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC1491g f14694o;

    public C1487c(InterfaceC1491g interfaceC1491g, InterfaceC1493i interfaceC1493i) {
        l.f(interfaceC1493i, "left");
        l.f(interfaceC1491g, "element");
        this.f14693n = interfaceC1493i;
        this.f14694o = interfaceC1491g;
    }

    public final boolean equals(Object obj) {
        boolean z4;
        if (this != obj) {
            if (!(obj instanceof C1487c)) {
                return false;
            }
            C1487c c1487c = (C1487c) obj;
            c1487c.getClass();
            int i5 = 2;
            C1487c c1487c2 = c1487c;
            int i6 = 2;
            while (true) {
                InterfaceC1493i interfaceC1493i = c1487c2.f14693n;
                c1487c2 = interfaceC1493i instanceof C1487c ? (C1487c) interfaceC1493i : null;
                if (c1487c2 == null) {
                    break;
                }
                i6++;
            }
            C1487c c1487c3 = this;
            while (true) {
                InterfaceC1493i interfaceC1493i2 = c1487c3.f14693n;
                c1487c3 = interfaceC1493i2 instanceof C1487c ? (C1487c) interfaceC1493i2 : null;
                if (c1487c3 == null) {
                    break;
                }
                i5++;
            }
            if (i6 != i5) {
                return false;
            }
            C1487c c1487c4 = this;
            while (true) {
                InterfaceC1491g interfaceC1491g = c1487c4.f14694o;
                if (!l.a(c1487c.i(interfaceC1491g.getKey()), interfaceC1491g)) {
                    z4 = false;
                    break;
                }
                InterfaceC1493i interfaceC1493i3 = c1487c4.f14693n;
                if (!(interfaceC1493i3 instanceof C1487c)) {
                    l.d(interfaceC1493i3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    InterfaceC1491g interfaceC1491g2 = (InterfaceC1491g) interfaceC1493i3;
                    z4 = l.a(c1487c.i(interfaceC1491g2.getKey()), interfaceC1491g2);
                    break;
                }
                c1487c4 = (C1487c) interfaceC1493i3;
            }
            if (!z4) {
                return false;
            }
        }
        return true;
    }

    @Override // s3.InterfaceC1493i
    public final Object f(Object obj, B3.e eVar) {
        return eVar.invoke(this.f14693n.f(obj, eVar), this.f14694o);
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1493i g(InterfaceC1493i interfaceC1493i) {
        l.f(interfaceC1493i, "context");
        return interfaceC1493i == C1494j.f14697n ? this : (InterfaceC1493i) interfaceC1493i.f(this, C1486b.f14691q);
    }

    public final int hashCode() {
        return this.f14694o.hashCode() + this.f14693n.hashCode();
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1491g i(InterfaceC1492h interfaceC1492h) {
        l.f(interfaceC1492h, "key");
        C1487c c1487c = this;
        while (true) {
            InterfaceC1491g i5 = c1487c.f14694o.i(interfaceC1492h);
            if (i5 != null) {
                return i5;
            }
            InterfaceC1493i interfaceC1493i = c1487c.f14693n;
            if (!(interfaceC1493i instanceof C1487c)) {
                return interfaceC1493i.i(interfaceC1492h);
            }
            c1487c = (C1487c) interfaceC1493i;
        }
    }

    @Override // s3.InterfaceC1493i
    public final InterfaceC1493i q(InterfaceC1492h interfaceC1492h) {
        l.f(interfaceC1492h, "key");
        InterfaceC1491g interfaceC1491g = this.f14694o;
        InterfaceC1491g i5 = interfaceC1491g.i(interfaceC1492h);
        InterfaceC1493i interfaceC1493i = this.f14693n;
        if (i5 != null) {
            return interfaceC1493i;
        }
        InterfaceC1493i q5 = interfaceC1493i.q(interfaceC1492h);
        return q5 == interfaceC1493i ? this : q5 == C1494j.f14697n ? interfaceC1491g : new C1487c(interfaceC1491g, q5);
    }

    public final String toString() {
        return s.k(new StringBuilder("["), (String) f("", C1486b.f14690p), ']');
    }
}
