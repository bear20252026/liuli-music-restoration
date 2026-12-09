package z0;

import N.C0381v;
import androidx.lifecycle.EnumC0519n;
import androidx.lifecycle.InterfaceC0524t;
import com.liuli.music.R;

/* loaded from: classes.dex */
public final class k1 implements N.r, androidx.lifecycle.r {

    /* renamed from: n, reason: collision with root package name */
    public final C1842s f17566n;

    /* renamed from: o, reason: collision with root package name */
    public final N.r f17567o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f17568p;

    /* renamed from: q, reason: collision with root package name */
    public androidx.lifecycle.J f17569q;

    /* renamed from: r, reason: collision with root package name */
    public B3.e f17570r = AbstractC1815e0.f17518a;

    public k1(C1842s c1842s, C0381v c0381v) {
        this.f17566n = c1842s;
        this.f17567o = c0381v;
    }

    @Override // N.r
    public final void a() {
        if (!this.f17568p) {
            this.f17568p = true;
            this.f17566n.getView().setTag(R.id.wrapped_composition_tag, null);
            androidx.lifecycle.J j5 = this.f17569q;
            if (j5 != null) {
                j5.n(this);
            }
        }
        this.f17567o.a();
    }

    @Override // N.r
    public final void d(B3.e eVar) {
        this.f17566n.setOnViewTreeOwnersAvailable(new q.r(this, 18, eVar));
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0524t interfaceC0524t, EnumC0519n enumC0519n) {
        if (enumC0519n == EnumC0519n.ON_DESTROY) {
            a();
        } else {
            if (enumC0519n != EnumC0519n.ON_CREATE || this.f17568p) {
                return;
            }
            d(this.f17570r);
        }
    }
}
