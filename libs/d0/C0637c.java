package d0;

import C.C0065b0;
import C.C0074g;
import C3.l;
import T0.k;
import Z.n;
import y0.AbstractC1753f;
import y0.F;
import y0.InterfaceC1762o;
import y0.a0;

/* renamed from: d0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0637c extends n implements a0, InterfaceC0636b, InterfaceC1762o {

    /* renamed from: A, reason: collision with root package name */
    public final C0638d f9148A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f9149B;

    /* renamed from: C, reason: collision with root package name */
    public B3.c f9150C;

    public C0637c(C0638d c0638d, B3.c cVar) {
        this.f9148A = c0638d;
        this.f9150C = cVar;
        c0638d.f9151n = this;
    }

    @Override // Z.n
    public final void I0() {
    }

    @Override // y0.a0
    public final void M() {
        P0();
    }

    public final void P0() {
        this.f9149B = false;
        this.f9148A.f9152o = null;
        AbstractC1753f.m(this);
    }

    @Override // d0.InterfaceC0636b
    public final T0.b a() {
        return AbstractC1753f.t(this).f16951D;
    }

    @Override // d0.InterfaceC0636b
    public final long d() {
        return q0.c.U(AbstractC1753f.r(this, 128).f16036p);
    }

    @Override // y0.InterfaceC1762o
    public final void g(F f5) {
        boolean z4 = this.f9149B;
        C0638d c0638d = this.f9148A;
        if (!z4) {
            c0638d.f9152o = null;
            AbstractC1753f.q(this, new C0074g(this, 6, c0638d));
            if (c0638d.f9152o == null) {
                e3.d.Z("DrawResult not defined, did you forget to call onDraw?");
                throw null;
            }
            this.f9149B = true;
        }
        C0065b0 c0065b0 = c0638d.f9152o;
        l.c(c0065b0);
        c0065b0.f847n.invoke(f5);
    }

    @Override // d0.InterfaceC0636b
    public final k getLayoutDirection() {
        return AbstractC1753f.t(this).f16952E;
    }

    @Override // y0.InterfaceC1762o
    public final void v0() {
        P0();
    }
}
