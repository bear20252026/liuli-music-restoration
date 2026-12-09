package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;
import v.AbstractC1557c;

/* renamed from: androidx.lifecycle.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0512g implements r {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f8573n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final Object f8574o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f8575p;

    public C0512g(InterfaceC0510e interfaceC0510e, r rVar) {
        C3.l.f(interfaceC0510e, "defaultLifecycleObserver");
        this.f8574o = interfaceC0510e;
        this.f8575p = rVar;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0524t interfaceC0524t, EnumC0519n enumC0519n) {
        switch (this.f8573n) {
            case 0:
                int i5 = AbstractC0511f.f8572a[enumC0519n.ordinal()];
                InterfaceC0510e interfaceC0510e = (InterfaceC0510e) this.f8574o;
                switch (i5) {
                    case 1:
                        interfaceC0510e.getClass();
                        break;
                    case 2:
                        interfaceC0510e.g(interfaceC0524t);
                        break;
                    case 3:
                        interfaceC0510e.b(interfaceC0524t);
                        break;
                    case 4:
                        interfaceC0510e.getClass();
                        break;
                    case AbstractC1557c.f15657f /* 5 */:
                        interfaceC0510e.i(interfaceC0524t);
                        break;
                    case AbstractC1557c.f15655d /* 6 */:
                        interfaceC0510e.c(interfaceC0524t);
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                r rVar = (r) this.f8575p;
                if (rVar != null) {
                    rVar.f(interfaceC0524t, enumC0519n);
                    return;
                }
                return;
            case 1:
                if (enumC0519n == EnumC0519n.ON_START) {
                    ((J) this.f8574o).n(this);
                    ((F2.e) this.f8575p).d();
                    return;
                }
                return;
            default:
                HashMap hashMap = ((C0507b) this.f8575p).f8565a;
                List list = (List) hashMap.get(enumC0519n);
                Object obj = this.f8574o;
                C0507b.a(list, interfaceC0524t, enumC0519n, obj);
                C0507b.a((List) hashMap.get(EnumC0519n.ON_ANY), interfaceC0524t, enumC0519n, obj);
                return;
        }
    }

    public C0512g(Object obj) {
        this.f8574o = obj;
        C0509d c0509d = C0509d.f8569c;
        Class<?> cls = obj.getClass();
        C0507b c0507b = (C0507b) c0509d.f8570a.get(cls);
        this.f8575p = c0507b == null ? c0509d.a(cls, null) : c0507b;
    }

    public C0512g(F2.e eVar, J j5) {
        this.f8574o = j5;
        this.f8575p = eVar;
    }
}
