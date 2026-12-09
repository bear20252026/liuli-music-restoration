package B2;

import androidx.lifecycle.EnumC0519n;
import androidx.lifecycle.InterfaceC0524t;
import java.util.Iterator;

/* renamed from: B2.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0051o implements androidx.lifecycle.r {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f612n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f613o;

    public /* synthetic */ C0051o(int i5, Object obj) {
        this.f612n = i5;
        this.f613o = obj;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0524t interfaceC0524t, EnumC0519n enumC0519n) {
        switch (this.f612n) {
            case 0:
                M m2 = (M) this.f613o;
                C3.l.f(m2, "this$0");
                m2.f511r = enumC0519n.a();
                if (m2.f496c != null) {
                    Iterator<E> it = m2.f500g.iterator();
                    while (it.hasNext()) {
                        C0049m c0049m = (C0049m) it.next();
                        c0049m.getClass();
                        c0049m.f599q = enumC0519n.a();
                        c0049m.i();
                    }
                    return;
                }
                return;
            default:
                F2.e eVar = (F2.e) this.f613o;
                C3.l.f(eVar, "this$0");
                if (enumC0519n == EnumC0519n.ON_START) {
                    eVar.f2491f = true;
                    return;
                } else {
                    if (enumC0519n == EnumC0519n.ON_STOP) {
                        eVar.f2491f = false;
                        return;
                    }
                    return;
                }
        }
    }
}
