package C2;

import B2.C0049m;
import B2.P;
import B2.a0;
import B2.c0;
import java.util.Iterator;
import java.util.List;
import p3.AbstractC1306n;
import p3.AbstractC1307o;

@a0("dialog")
/* loaded from: classes.dex */
public final class r extends c0 {
    @Override // B2.c0
    public final B2.F a() {
        return new q(this, AbstractC0112e.f1196a);
    }

    @Override // B2.c0
    public final void d(List list, P p4) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b().f((C0049m) it.next());
        }
    }

    @Override // B2.c0
    public final void e(C0049m c0049m, boolean z4) {
        b().e(c0049m, z4);
        int p02 = AbstractC1306n.p0((Iterable) b().f619f.f6758n.getValue(), c0049m);
        int i5 = 0;
        for (Object obj : (Iterable) b().f619f.f6758n.getValue()) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                AbstractC1307o.b0();
                throw null;
            }
            C0049m c0049m2 = (C0049m) obj;
            if (i5 > p02) {
                b().b(c0049m2);
            }
            i5 = i6;
        }
    }
}
