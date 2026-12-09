package q;

import N3.AbstractC0419y;
import g0.C0743u;
import i0.C0809b;
import i0.InterfaceC0811d;
import y0.InterfaceC1762o;

/* renamed from: q.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1318B extends Z.n implements InterfaceC1762o {

    /* renamed from: A, reason: collision with root package name */
    public final u.l f13655A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f13656B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f13657C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f13658D;

    public C1318B(u.l lVar) {
        this.f13655A = lVar;
    }

    @Override // Z.n
    public final void H0() {
        AbstractC0419y.s(D0(), null, null, new C1317A(this, null), 3);
    }

    @Override // y0.InterfaceC1762o
    public final void g(y0.F f5) {
        f5.b();
        boolean z4 = this.f13656B;
        C0809b c0809b = f5.f16988n;
        if (z4) {
            InterfaceC0811d.c0(f5, C0743u.c(0.3f, C0743u.f9682b), 0L, c0809b.d(), 0.0f, 122);
        } else if (this.f13657C || this.f13658D) {
            InterfaceC0811d.c0(f5, C0743u.c(0.1f, C0743u.f9682b), 0L, c0809b.d(), 0.0f, 122);
        }
    }
}
