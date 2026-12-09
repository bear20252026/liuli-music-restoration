package C;

import B2.C0049m;
import N.InterfaceC0341a0;
import android.content.Context;
import android.view.View;
import h1.AbstractC0797m;
import h1.AbstractC0803t;
import java.util.Iterator;
import java.util.List;
import v.AbstractC1557c;
import x.C1695P;
import z0.ComponentCallbacks2C1800M;
import z0.ComponentCallbacks2C1801N;

/* loaded from: classes.dex */
public final class C0 implements N.H {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f683a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f684b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f685c;

    public /* synthetic */ C0(Object obj, int i5, Object obj2) {
        this.f683a = i5;
        this.f684b = obj;
        this.f685c = obj2;
    }

    @Override // N.H
    public final void a() {
        p.t0 t0Var;
        Object obj = this.f685c;
        Object obj2 = this.f684b;
        switch (this.f683a) {
            case 0:
                InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) obj2;
                u.n nVar = (u.n) interfaceC0341a0.getValue();
                if (nVar != null) {
                    u.m mVar = new u.m(nVar);
                    u.l lVar = (u.l) obj;
                    if (lVar != null) {
                        lVar.b(mVar);
                    }
                    interfaceC0341a0.setValue(null);
                    return;
                }
                return;
            case 1:
                ((C0049m) obj2).f603u.n((androidx.lifecycle.r) obj);
                return;
            case 2:
                Iterator it = ((List) ((N.U0) obj2).getValue()).iterator();
                while (it.hasNext()) {
                    ((C2.i) obj).b().b((C0049m) it.next());
                }
                return;
            case 3:
                ((p.J) obj2).f13236a.m((p.G) obj);
                return;
            case 4:
                ((p.v0) obj2).f13540j.remove((p.v0) obj);
                return;
            case AbstractC1557c.f15657f /* 5 */:
                p.v0 v0Var = (p.v0) obj2;
                v0Var.getClass();
                p.p0 p0Var = (p.p0) ((p.q0) obj).f13482b.getValue();
                if (p0Var == null || (t0Var = p0Var.f13473n) == null) {
                    return;
                }
                v0Var.f13539i.remove(t0Var);
                return;
            case AbstractC1557c.f15655d /* 6 */:
                ((p.v0) obj2).f13539i.remove((p.t0) obj);
                return;
            case 7:
                v.Y y2 = (v.Y) obj2;
                int i5 = y2.f15642t - 1;
                y2.f15642t = i5;
                if (i5 == 0) {
                    int i6 = AbstractC0803t.f9936a;
                    View view = (View) obj;
                    AbstractC0797m.u(view, null);
                    AbstractC0803t.a(view, null);
                    view.removeOnAttachStateChangeListener(y2.f15643u);
                    return;
                }
                return;
            case 8:
                ((C1695P) obj2).f16562c.add(obj);
                return;
            case AbstractC1557c.f15654c /* 9 */:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C1800M) obj);
                return;
            default:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C1801N) obj);
                return;
        }
    }
}
