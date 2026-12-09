package Z;

import N.U;
import N3.AbstractC0419y;
import N3.C0414t;
import N3.InterfaceC0417w;
import N3.a0;
import q.G;
import y0.AbstractC1753f;
import y0.InterfaceC1759l;
import y0.Y;
import y0.b0;
import z0.C1842s;

/* loaded from: classes.dex */
public abstract class n implements InterfaceC1759l {

    /* renamed from: o, reason: collision with root package name */
    public S3.c f7934o;

    /* renamed from: p, reason: collision with root package name */
    public int f7935p;

    /* renamed from: r, reason: collision with root package name */
    public n f7937r;

    /* renamed from: s, reason: collision with root package name */
    public n f7938s;

    /* renamed from: t, reason: collision with root package name */
    public b0 f7939t;

    /* renamed from: u, reason: collision with root package name */
    public Y f7940u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f7941v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f7942w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f7943x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f7944y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f7945z;

    /* renamed from: n, reason: collision with root package name */
    public n f7933n = this;

    /* renamed from: q, reason: collision with root package name */
    public int f7936q = -1;

    public final InterfaceC0417w D0() {
        S3.c cVar = this.f7934o;
        if (cVar != null) {
            return cVar;
        }
        S3.c a5 = AbstractC0419y.a(((C1842s) AbstractC1753f.u(this)).getCoroutineContext().g(new a0((N3.Y) ((C1842s) AbstractC1753f.u(this)).getCoroutineContext().i(C0414t.f6098o))));
        this.f7934o = a5;
        return a5;
    }

    public boolean E0() {
        return !(this instanceof G);
    }

    public void F0() {
        if (!(!this.f7945z)) {
            e3.d.Y("node attached multiple times");
            throw null;
        }
        if (!(this.f7940u != null)) {
            e3.d.Y("attach invoked on a node without a coordinator");
            throw null;
        }
        this.f7945z = true;
        this.f7943x = true;
    }

    public void G0() {
        if (!this.f7945z) {
            e3.d.Y("Cannot detach a node that is not attached");
            throw null;
        }
        if (!(!this.f7943x)) {
            e3.d.Y("Must run runAttachLifecycle() before markAsDetached()");
            throw null;
        }
        if (!(!this.f7944y)) {
            e3.d.Y("Must run runDetachLifecycle() before markAsDetached()");
            throw null;
        }
        this.f7945z = false;
        S3.c cVar = this.f7934o;
        if (cVar != null) {
            AbstractC0419y.d(cVar, new U("The Modifier.Node was detached", 1));
            this.f7934o = null;
        }
    }

    public void H0() {
    }

    public void I0() {
    }

    public void J0() {
    }

    public void K0() {
        if (this.f7945z) {
            J0();
        } else {
            e3.d.Y("reset() called on an unattached node");
            throw null;
        }
    }

    public void L0() {
        if (!this.f7945z) {
            e3.d.Y("Must run markAsAttached() prior to runAttachLifecycle");
            throw null;
        }
        if (!this.f7943x) {
            e3.d.Y("Must run runAttachLifecycle() only once after markAsAttached()");
            throw null;
        }
        this.f7943x = false;
        H0();
        this.f7944y = true;
    }

    public void M0() {
        if (!this.f7945z) {
            e3.d.Y("node detached multiple times");
            throw null;
        }
        if (!(this.f7940u != null)) {
            e3.d.Y("detach invoked on a node without a coordinator");
            throw null;
        }
        if (!this.f7944y) {
            e3.d.Y("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            throw null;
        }
        this.f7944y = false;
        I0();
    }

    public void N0(n nVar) {
        this.f7933n = nVar;
    }

    public void O0(Y y2) {
        this.f7940u = y2;
    }
}
