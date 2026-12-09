package X;

import N.C0346d;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f7768a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f7769b = new Object();

    public static final void a(int i5, int i6) {
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException("index (" + i5 + ") is out of bound of [0, " + i6 + ')');
        }
    }

    public static final int b(int[] iArr, int i5) {
        int length = iArr.length - 1;
        int i6 = 0;
        while (i6 <= length) {
            int i7 = (i6 + length) >>> 1;
            int i8 = iArr[i7];
            if (i5 > i8) {
                i6 = i7 + 1;
            } else {
                if (i5 >= i8) {
                    return i7;
                }
                length = i7 - 1;
            }
        }
        return -(i6 + 1);
    }

    public static AbstractC0472g c() {
        return (AbstractC0472g) n.f7748a.H();
    }

    public static AbstractC0472g d(AbstractC0472g abstractC0472g) {
        if (abstractC0472g instanceof G) {
            G g5 = (G) abstractC0472g;
            if (g5.f7699t == C0346d.C()) {
                g5.f7697r = null;
                return abstractC0472g;
            }
        }
        if (abstractC0472g instanceof H) {
            H h5 = (H) abstractC0472g;
            if (h5.f7704i == C0346d.C()) {
                h5.f7703h = null;
                return abstractC0472g;
            }
        }
        AbstractC0472g h6 = n.h(abstractC0472g, null, false);
        h6.j();
        return h6;
    }

    public static Object e(B3.a aVar, B3.c cVar) {
        AbstractC0472g g5;
        if (cVar == null) {
            return aVar.a();
        }
        AbstractC0472g abstractC0472g = (AbstractC0472g) n.f7748a.H();
        if (abstractC0472g instanceof G) {
            G g6 = (G) abstractC0472g;
            if (g6.f7699t == C0346d.C()) {
                B3.c cVar2 = g6.f7697r;
                B3.c cVar3 = g6.f7698s;
                try {
                    ((G) abstractC0472g).f7697r = n.l(cVar, cVar2, true);
                    ((G) abstractC0472g).f7698s = n.b(null, cVar3);
                    return aVar.a();
                } finally {
                    g6.f7697r = cVar2;
                    g6.f7698s = cVar3;
                }
            }
        }
        if (abstractC0472g == null || (abstractC0472g instanceof C0468c)) {
            g5 = new G(abstractC0472g instanceof C0468c ? (C0468c) abstractC0472g : null, cVar, null, true, false);
        } else {
            if (cVar == null) {
                return aVar.a();
            }
            g5 = abstractC0472g.t(cVar);
        }
        try {
            AbstractC0472g j5 = g5.j();
            try {
                return aVar.a();
            } finally {
                AbstractC0472g.p(j5);
            }
        } finally {
            g5.c();
        }
    }

    public static void f(AbstractC0472g abstractC0472g, AbstractC0472g abstractC0472g2, B3.c cVar) {
        if (abstractC0472g != abstractC0472g2) {
            abstractC0472g2.getClass();
            AbstractC0472g.p(abstractC0472g);
            abstractC0472g2.c();
        } else if (abstractC0472g instanceof G) {
            ((G) abstractC0472g).f7697r = cVar;
        } else if (abstractC0472g instanceof H) {
            ((H) abstractC0472g).f7703h = cVar;
        } else {
            throw new IllegalStateException(("Non-transparent snapshot was reused: " + abstractC0472g).toString());
        }
    }

    public static final void g() {
        throw new UnsupportedOperationException();
    }
}
