package z0;

import android.R;
import i1.C0817b;
import i1.C0822g;

/* renamed from: z0.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1852x {
    public static final void a(C0822g c0822g, F0.m mVar) {
        if (AbstractC1798K.j(mVar)) {
            F0.t tVar = F0.h.f2127a;
            F0.t tVar2 = F0.h.f2149w;
            F0.i iVar = mVar.f2163d;
            F0.a aVar = (F0.a) m4.l.x(iVar, tVar2);
            if (aVar != null) {
                c0822g.a(new C0817b(aVar.f2111a, R.id.accessibilityActionPageUp));
            }
            F0.a aVar2 = (F0.a) m4.l.x(iVar, F0.h.f2151y);
            if (aVar2 != null) {
                c0822g.a(new C0817b(aVar2.f2111a, R.id.accessibilityActionPageDown));
            }
            F0.a aVar3 = (F0.a) m4.l.x(iVar, F0.h.f2150x);
            if (aVar3 != null) {
                c0822g.a(new C0817b(aVar3.f2111a, R.id.accessibilityActionPageLeft));
            }
            F0.a aVar4 = (F0.a) m4.l.x(iVar, F0.h.f2152z);
            if (aVar4 != null) {
                c0822g.a(new C0817b(aVar4.f2111a, R.id.accessibilityActionPageRight));
            }
        }
    }
}
