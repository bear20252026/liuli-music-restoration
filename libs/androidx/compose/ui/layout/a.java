package androidx.compose.ui.layout;

import B3.c;
import B3.f;
import Z.o;
import w0.C1651u;
import w0.InterfaceC1615I;

/* loaded from: classes.dex */
public abstract class a {
    public static final Object a(InterfaceC1615I interfaceC1615I) {
        Object h5 = interfaceC1615I.h();
        C1651u c1651u = h5 instanceof C1651u ? (C1651u) h5 : null;
        if (c1651u != null) {
            return c1651u.f16090A;
        }
        return null;
    }

    public static final o b(o oVar, f fVar) {
        return oVar.i(new LayoutElement(fVar));
    }

    public static final o c(o oVar, Object obj) {
        return oVar.i(new LayoutIdElement(obj));
    }

    public static final o d(o oVar, c cVar) {
        return oVar.i(new OnGloballyPositionedElement(cVar));
    }

    public static final o e(o oVar, c cVar) {
        return oVar.i(new OnSizeChangedModifier(cVar));
    }
}
