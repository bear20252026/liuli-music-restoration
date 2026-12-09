package androidx.compose.foundation;

import C.I0;
import N.AbstractC0371p0;
import N.V0;
import Z.o;
import q.InterfaceC1328c0;
import q.X;
import q.Z;
import u.l;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final V0 f8296a = new AbstractC0371p0(Z.f13746p);

    public static final o a(o oVar, l lVar, X x4) {
        return x4 == null ? oVar : x4 instanceof InterfaceC1328c0 ? oVar.i(new IndicationModifierElement(lVar, (InterfaceC1328c0) x4)) : Z.a.b(oVar, new I0(x4, 5, lVar));
    }
}
