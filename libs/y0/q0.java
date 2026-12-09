package y0;

import N.C0346d;
import N.InterfaceC0348e;
import java.util.ArrayList;
import z0.C1842s;

/* loaded from: classes.dex */
public final class q0 implements InterfaceC0348e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f17192a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f17193b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public Object f17194c;

    public q0(Object obj) {
        this.f17192a = obj;
        this.f17194c = obj;
    }

    @Override // N.InterfaceC0348e
    public final void a(int i5, Object obj) {
        ((D) this.f17194c).x(i5, (D) obj);
    }

    @Override // N.InterfaceC0348e
    public final void b(Object obj) {
        this.f17193b.add(this.f17194c);
        this.f17194c = obj;
    }

    @Override // N.InterfaceC0348e
    public final /* bridge */ /* synthetic */ void c(int i5, Object obj) {
    }

    @Override // N.InterfaceC0348e
    public final void clear() {
        this.f17193b.clear();
        this.f17194c = this.f17192a;
        ((D) this.f17192a).M();
    }

    @Override // N.InterfaceC0348e
    public final void d() {
        e0 e0Var = ((D) this.f17192a).f16973v;
        if (e0Var != null) {
            ((C1842s) e0Var).x();
        }
    }

    @Override // N.InterfaceC0348e
    public final void e(int i5, int i6, int i7) {
        ((D) this.f17194c).I(i5, i6, i7);
    }

    @Override // N.InterfaceC0348e
    public final Object f() {
        return this.f17194c;
    }

    @Override // N.InterfaceC0348e
    public final void g(int i5, int i6) {
        ((D) this.f17194c).N(i5, i6);
    }

    @Override // N.InterfaceC0348e
    public final void h() {
        ArrayList arrayList = this.f17193b;
        if (!arrayList.isEmpty()) {
            this.f17194c = arrayList.remove(arrayList.size() - 1);
        } else {
            C0346d.b0("empty stack");
            throw null;
        }
    }
}
