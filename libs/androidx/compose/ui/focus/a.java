package androidx.compose.ui.focus;

import B3.c;
import Z.o;

/* loaded from: classes.dex */
public abstract class a {
    public static final o a(o oVar, e0.o oVar2) {
        return oVar.i(new FocusRequesterElement(oVar2));
    }

    public static final o b(o oVar, c cVar) {
        return oVar.i(new FocusChangedElement(cVar));
    }
}
