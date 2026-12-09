package C;

import K.DialogC0227b0;
import d.InterfaceC0630c;
import e.C0648a;
import e.C0650c;
import e.C0656i;
import java.util.Iterator;
import v.AbstractC1557c;
import x.C1683D;
import x.C1687H;
import x.C1722w;
import z0.C1827k0;

/* loaded from: classes.dex */
public final class r implements N.H {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f989a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f990b;

    public /* synthetic */ r(int i5, Object obj) {
        this.f989a = i5;
        this.f990b = obj;
    }

    @Override // N.H
    public final void a() {
        o3.z zVar;
        switch (this.f989a) {
            case 0:
                ((G.P) this.f990b).m();
                return;
            case 1:
                DialogC0227b0 dialogC0227b0 = (DialogC0227b0) this.f990b;
                dialogC0227b0.dismiss();
                dialogC0227b0.f3871t.d();
                return;
            case 2:
                W0.r rVar = (W0.r) this.f990b;
                rVar.dismiss();
                rVar.f7600t.d();
                return;
            case 3:
                W0.u uVar = (W0.u) this.f990b;
                uVar.d();
                uVar.getClass();
                androidx.lifecycle.J.o(uVar, null);
                uVar.f7609A.removeViewImmediate(uVar);
                return;
            case 4:
                e3.d dVar = ((C0648a) this.f990b).f9176a;
                if (dVar != null) {
                    dVar.c0();
                    zVar = o3.z.f13166a;
                } else {
                    zVar = null;
                }
                if (zVar == null) {
                    throw new IllegalStateException("Launcher has not been initialized".toString());
                }
                return;
            case AbstractC1557c.f15657f /* 5 */:
                Iterator it = ((C0650c) this.f990b).f9127b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0630c) it.next()).cancel();
                }
                return;
            case AbstractC1557c.f15655d /* 6 */:
                Iterator it2 = ((C0656i) this.f990b).f9127b.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC0630c) it2.next()).cancel();
                }
                return;
            case 7:
                ((C1722w) this.f990b).f16642d = null;
                return;
            case 8:
                ((C1687H) this.f990b).f16540d = null;
                return;
            case AbstractC1557c.f15654c /* 9 */:
                C1683D c1683d = (C1683D) this.f990b;
                int a5 = c1683d.a();
                for (int i5 = 0; i5 < a5; i5++) {
                    c1683d.c();
                }
                return;
            default:
                ((C1827k0) this.f990b).f17564a.a();
                return;
        }
    }
}
