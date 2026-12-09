package androidx.compose.ui.draw;

import B3.c;
import Z.b;
import Z.o;
import g0.C0735l;
import l0.AbstractC0944b;
import w0.InterfaceC1642l;

/* loaded from: classes.dex */
public abstract class a {
    public static final o a(o oVar, c cVar) {
        return oVar.i(new DrawBehindElement(cVar));
    }

    public static final o b(o oVar, c cVar) {
        return oVar.i(new DrawWithCacheElement(cVar));
    }

    public static final o c(o oVar, c cVar) {
        return oVar.i(new DrawWithContentElement(cVar));
    }

    public static o d(o oVar, AbstractC0944b abstractC0944b, Z.c cVar, InterfaceC1642l interfaceC1642l, float f5, C0735l c0735l, int i5) {
        if ((i5 & 4) != 0) {
            cVar = b.f7912r;
        }
        Z.c cVar2 = cVar;
        if ((i5 & 16) != 0) {
            f5 = 1.0f;
        }
        return oVar.i(new PainterElement(abstractC0944b, true, cVar2, interfaceC1642l, f5, c0735l));
    }
}
