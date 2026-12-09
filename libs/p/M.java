package p;

import N.C0346d;
import N.C0357i0;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class M extends W1.d {

    /* renamed from: b, reason: collision with root package name */
    public final C0357i0 f13251b;

    /* renamed from: c, reason: collision with root package name */
    public final C0357i0 f13252c;

    public M(Serializable serializable) {
        super(2);
        N.V v4 = N.V.f5595s;
        this.f13251b = C0346d.Q(serializable, v4);
        this.f13252c = C0346d.Q(serializable, v4);
    }

    @Override // W1.d
    public final Object S0() {
        return this.f13252c.getValue();
    }

    @Override // W1.d
    public final void Y0(Object obj) {
        this.f13251b.setValue(obj);
    }

    @Override // W1.d
    public final void Z0(v0 v0Var) {
    }

    @Override // W1.d
    public final Object a() {
        return this.f13251b.getValue();
    }

    @Override // W1.d
    public final void a1() {
    }
}
