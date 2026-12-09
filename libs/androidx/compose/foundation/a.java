package androidx.compose.foundation;

import F0.f;
import Z.o;
import g0.L;
import g0.P;
import g0.S;
import q.AbstractC1340i0;
import q.C1352v;
import q.InterfaceC1328c0;
import q.X;
import u.l;

/* loaded from: classes.dex */
public abstract class a {
    public static o a(o oVar, P p4, S s5, int i5) {
        if ((i5 & 2) != 0) {
            s5 = L.f9599a;
        }
        return oVar.i(new BackgroundElement(0L, p4, 1.0f, s5, 1));
    }

    public static final o b(o oVar, long j5, S s5) {
        return oVar.i(new BackgroundElement(j5, null, 1.0f, s5, 2));
    }

    public static /* synthetic */ o c(o oVar, long j5) {
        return b(oVar, j5, L.f9599a);
    }

    public static o d() {
        return new MarqueeModifierElement(3, 0, 1200, 1200, AbstractC1340i0.f13802a, AbstractC1340i0.f13803b);
    }

    public static final o e(o oVar, l lVar, X x4, boolean z4, String str, f fVar, B3.a aVar) {
        o i5;
        if (x4 instanceof InterfaceC1328c0) {
            i5 = new ClickableElement(lVar, (InterfaceC1328c0) x4, z4, str, fVar, aVar);
        } else if (x4 == null) {
            i5 = new ClickableElement(lVar, null, z4, str, fVar, aVar);
        } else {
            Z.l lVar2 = Z.l.f7932b;
            i5 = lVar != null ? d.a(lVar2, lVar, x4).i(new ClickableElement(lVar, null, z4, str, fVar, aVar)) : Z.a.b(lVar2, new b(x4, z4, str, fVar, aVar));
        }
        return oVar.i(i5);
    }

    public static /* synthetic */ o f(o oVar, l lVar, X x4, boolean z4, f fVar, B3.a aVar, int i5) {
        if ((i5 & 4) != 0) {
            z4 = true;
        }
        boolean z5 = z4;
        if ((i5 & 16) != 0) {
            fVar = null;
        }
        return e(oVar, lVar, x4, z5, null, fVar, aVar);
    }

    public static o g(o oVar, boolean z4, String str, B3.a aVar, int i5) {
        if ((i5 & 1) != 0) {
            z4 = true;
        }
        if ((i5 & 2) != 0) {
            str = null;
        }
        return Z.a.b(oVar, new C1352v(z4, str, null, aVar));
    }

    public static o h(o oVar, l lVar) {
        return oVar.i(new HoverableElement(lVar));
    }
}
