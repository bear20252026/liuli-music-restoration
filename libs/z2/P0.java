package z2;

import A2.C0029s;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class P0 extends A2.C {

    /* renamed from: w, reason: collision with root package name */
    public final A2.l0 f17888w;

    /* renamed from: x, reason: collision with root package name */
    public final B0 f17889x;

    /* renamed from: y, reason: collision with root package name */
    public final D2.a f17890y;

    public P0(B0 b02) {
        this.f17888w = A2.l0.a(b02.f17746f);
        this.f17889x = b02;
        this.f17890y = new D2.a(b02);
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [B2.e0, java.lang.Object] */
    @Override // A2.C
    public final E.v a(Bundle bundle) {
        C0029s c0029s = this.f139n;
        c0029s.getClass();
        A2.k0 a5 = c0029s.a();
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        C1912s0 c1912s0 = new C1912s0(a5, 0, 0, this.f17888w.b(a5), null, bundle);
        AtomicReference atomicReference = new AtomicReference();
        ?? obj = new Object();
        x1.y.I(this.f17889x.f17752l, new RunnableC1884e(this, atomicReference, c1912s0, obj, 2));
        try {
            obj.c();
            C1909q0 c1909q0 = (C1909q0) atomicReference.get();
            c1909q0.getClass();
            this.f17890y.d(a5, c1912s0, c1909q0.f18216a, c1909q0.f18217b);
            return k1.f18117a;
        } catch (InterruptedException e5) {
            x1.c.o("MSSLegacyStub", "Couldn't get a result from onConnect", e5);
            return null;
        }
    }

    public final void b(A2.d0 d0Var) {
        attachBaseContext(this.f17889x.f17746f);
        onCreate();
        if (d0Var == null) {
            throw new IllegalArgumentException("Session token may not be null");
        }
        if (this.f146u != null) {
            throw new IllegalStateException("The session token has already been set");
        }
        this.f146u = d0Var;
        C0029s c0029s = this.f139n;
        c0029s.getClass();
        c0029s.f271d.f145t.b(new g3.r(1, (Object) c0029s, (Object) d0Var, false));
    }
}
