package l0;

import C3.l;
import T0.k;
import f0.C0702f;
import g0.C0735l;
import h1.C0792h;
import i0.InterfaceC0811d;
import x1.q;

/* renamed from: l0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0944b {

    /* renamed from: n, reason: collision with root package name */
    public q f11021n;

    /* renamed from: o, reason: collision with root package name */
    public C0735l f11022o;

    /* renamed from: p, reason: collision with root package name */
    public float f11023p = 1.0f;

    /* renamed from: q, reason: collision with root package name */
    public k f11024q = k.f7205n;

    public abstract void c(float f5);

    public abstract void e(C0735l c0735l);

    public void f(k kVar) {
    }

    public final void g(InterfaceC0811d interfaceC0811d, long j5, float f5, C0735l c0735l) {
        if (this.f11023p != f5) {
            c(f5);
            this.f11023p = f5;
        }
        if (!l.a(this.f11022o, c0735l)) {
            e(c0735l);
            this.f11022o = c0735l;
        }
        k layoutDirection = interfaceC0811d.getLayoutDirection();
        if (this.f11024q != layoutDirection) {
            f(layoutDirection);
            this.f11024q = layoutDirection;
        }
        float d5 = C0702f.d(interfaceC0811d.d()) - C0702f.d(j5);
        float b5 = C0702f.b(interfaceC0811d.d()) - C0702f.b(j5);
        ((C0792h) interfaceC0811d.H().f450o).q(0.0f, 0.0f, d5, b5);
        if (f5 > 0.0f) {
            try {
                if (C0702f.d(j5) > 0.0f && C0702f.b(j5) > 0.0f) {
                    i(interfaceC0811d);
                }
            } finally {
                ((C0792h) interfaceC0811d.H().f450o).q(-0.0f, -0.0f, -d5, -b5);
            }
        }
    }

    public abstract long h();

    public abstract void i(InterfaceC0811d interfaceC0811d);
}
