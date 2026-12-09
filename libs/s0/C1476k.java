package s0;

import B2.K;
import c0.C0559c;
import y0.AbstractC1753f;
import y0.InterfaceC1758k;
import y0.j0;
import y0.o0;
import z0.AbstractC1819g0;
import z0.C1796I;
import z0.C1836p;

/* renamed from: s0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1476k extends Z.n implements o0, j0, InterfaceC1758k {

    /* renamed from: A, reason: collision with root package name */
    public InterfaceC1478m f14630A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f14631B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f14632C;

    @Override // Z.n
    public final void I0() {
        R0();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [C3.w, java.lang.Object] */
    public final void P0() {
        InterfaceC1478m interfaceC1478m;
        ?? obj = new Object();
        AbstractC1753f.w(this, new K(obj, 3));
        C1476k c1476k = (C1476k) obj.f1301n;
        if (c1476k == null || (interfaceC1478m = c1476k.f14630A) == null) {
            interfaceC1478m = this.f14630A;
        }
        InterfaceC1479n interfaceC1479n = (InterfaceC1479n) AbstractC1753f.i(this, AbstractC1819g0.f17548s);
        if (interfaceC1479n != null) {
            C1836p c1836p = (C1836p) interfaceC1479n;
            if (interfaceC1478m == null) {
                InterfaceC1478m.f14634a.getClass();
                interfaceC1478m = AbstractC1480o.f14635a;
            }
            C1796I.f17374a.a(c1836p.f17594a, interfaceC1478m);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, C3.s] */
    public final void Q0() {
        ?? obj = new Object();
        obj.f1297n = true;
        if (!this.f14631B) {
            AbstractC1753f.x(this, new C0559c(obj));
        }
        if (obj.f1297n) {
            P0();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [C3.w, java.lang.Object] */
    public final void R0() {
        o3.z zVar;
        InterfaceC1479n interfaceC1479n;
        if (this.f14632C) {
            this.f14632C = false;
            if (this.f7945z) {
                ?? obj = new Object();
                AbstractC1753f.w(this, new K(obj, 1));
                C1476k c1476k = (C1476k) obj.f1301n;
                if (c1476k != null) {
                    c1476k.P0();
                    zVar = o3.z.f13166a;
                } else {
                    zVar = null;
                }
                if (zVar != null || (interfaceC1479n = (InterfaceC1479n) AbstractC1753f.i(this, AbstractC1819g0.f17548s)) == null) {
                    return;
                }
                InterfaceC1478m.f14634a.getClass();
                C1796I.f17374a.a(((C1836p) interfaceC1479n).f17594a, AbstractC1480o.f14635a);
            }
        }
    }

    @Override // y0.j0
    public final void Z(C1473h c1473h, EnumC1474i enumC1474i, long j5) {
        if (enumC1474i == EnumC1474i.f14627o) {
            if (AbstractC1480o.d(c1473h.f14625c, 4)) {
                this.f14632C = true;
                Q0();
            } else if (AbstractC1480o.d(c1473h.f14625c, 5)) {
                R0();
            }
        }
    }

    @Override // y0.j0
    public final void k0() {
        R0();
    }

    @Override // y0.o0
    public final /* bridge */ /* synthetic */ Object v() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }
}
