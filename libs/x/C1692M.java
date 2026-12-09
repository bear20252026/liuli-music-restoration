package x;

import s.EnumC1418c0;
import w.C1598e;
import y0.l0;

/* renamed from: x.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1692M extends Z.n implements l0 {

    /* renamed from: A, reason: collision with root package name */
    public B3.a f16550A;

    /* renamed from: B, reason: collision with root package name */
    public C1598e f16551B;

    /* renamed from: C, reason: collision with root package name */
    public EnumC1418c0 f16552C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f16553D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f16554E;

    /* renamed from: F, reason: collision with root package name */
    public F0.g f16555F;

    /* renamed from: G, reason: collision with root package name */
    public final C1690K f16556G = new C1690K(this, 0);
    public C1690K H;

    public C1692M(I3.c cVar, C1598e c1598e, EnumC1418c0 enumC1418c0, boolean z4, boolean z5) {
        this.f16550A = cVar;
        this.f16551B = c1598e;
        this.f16552C = enumC1418c0;
        this.f16553D = z4;
        this.f16554E = z5;
        P0();
    }

    @Override // y0.l0
    public final void C(F0.i iVar) {
        F0.s.g(iVar);
        iVar.e(F0.p.f2186E, this.f16556G);
        if (this.f16552C == EnumC1418c0.f14418n) {
            F0.g gVar = this.f16555F;
            if (gVar == null) {
                C3.l.j("scrollAxisRange");
                throw null;
            }
            F0.t tVar = F0.p.f2204p;
            I3.d dVar = F0.s.f2218a[11];
            tVar.a(iVar, gVar);
        } else {
            F0.g gVar2 = this.f16555F;
            if (gVar2 == null) {
                C3.l.j("scrollAxisRange");
                throw null;
            }
            F0.t tVar2 = F0.p.f2203o;
            I3.d dVar2 = F0.s.f2218a[10];
            tVar2.a(iVar, gVar2);
        }
        C1690K c1690k = this.H;
        if (c1690k != null) {
            iVar.e(F0.h.f2132f, new F0.a(null, c1690k));
        }
        iVar.e(F0.h.f2126A, new F0.a(null, new F0.r(new C1689J(this, 0), 0)));
        F0.b a5 = this.f16551B.a();
        F0.t tVar3 = F0.p.f2194f;
        I3.d dVar3 = F0.s.f2218a[20];
        tVar3.a(iVar, a5);
    }

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    public final void P0() {
        this.f16555F = new F0.g(new C1689J(this, 1), new C1689J(this, 2), this.f16554E);
        this.H = this.f16553D ? new C1690K(this, 1) : null;
    }
}
