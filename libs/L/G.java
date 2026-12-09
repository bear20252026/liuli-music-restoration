package L;

import H0.C0208i;
import N.C0372q;
import N.U0;
import g0.AbstractC0739p;
import g0.C0743u;
import g0.P;
import g0.Q;
import g0.U;
import i0.AbstractC0812e;
import p.t0;

/* loaded from: classes.dex */
public final class G extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ H0.J f4712o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ H0.J f4713p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f4714q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ U0 f4715r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B3.e f4716s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f4717t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ U0 f4718u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(H0.J j5, H0.J j6, float f5, t0 t0Var, B3.e eVar, boolean z4, t0 t0Var2) {
        super(2);
        this.f4712o = j5;
        this.f4713p = j6;
        this.f4714q = f5;
        this.f4715r = t0Var;
        this.f4716s = eVar;
        this.f4717t = z4;
        this.f4718u = t0Var2;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        H0.w wVar;
        H0.v vVar;
        C0372q c0372q = (C0372q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            H0.J j5 = this.f4712o;
            H0.C c5 = j5.f2850a;
            H0.J j6 = this.f4713p;
            H0.C c6 = j6.f2850a;
            S0.m mVar = H0.D.f2823d;
            S0.m mVar2 = c5.f2804a;
            S0.m mVar3 = c6.f2804a;
            boolean z4 = mVar2 instanceof S0.b;
            S0.m mVar4 = S0.l.f7080a;
            float f5 = this.f4714q;
            if (!z4 && !(mVar3 instanceof S0.b)) {
                long w4 = g0.L.w(mVar2.b(), mVar3.b(), f5);
                if (w4 != 16) {
                    mVar4 = new S0.c(w4);
                }
            } else if (z4 && (mVar3 instanceof S0.b)) {
                AbstractC0739p abstractC0739p = (AbstractC0739p) H0.D.b(((S0.b) mVar2).f7059a, ((S0.b) mVar3).f7059a, f5);
                float Z4 = E3.a.Z(((S0.b) mVar2).f7060b, ((S0.b) mVar3).f7060b, f5);
                if (abstractC0739p != null) {
                    if (abstractC0739p instanceof U) {
                        long G4 = m4.l.G(Z4, ((U) abstractC0739p).f9647a);
                        if (G4 != 16) {
                            mVar4 = new S0.c(G4);
                        }
                    } else {
                        if (!(abstractC0739p instanceof P)) {
                            throw new RuntimeException();
                        }
                        mVar4 = new S0.b((P) abstractC0739p, Z4);
                    }
                }
            } else {
                mVar4 = (S0.m) H0.D.b(mVar2, mVar3, f5);
            }
            S0.m mVar5 = mVar4;
            M0.q qVar = (M0.q) H0.D.b(c5.f2809f, c6.f2809f, f5);
            long c7 = H0.D.c(c5.f2805b, c6.f2805b, f5);
            M0.k kVar = c5.f2806c;
            if (kVar == null) {
                kVar = M0.k.f5261r;
            }
            M0.k kVar2 = c6.f2806c;
            if (kVar2 == null) {
                kVar2 = M0.k.f5261r;
            }
            M0.k kVar3 = new M0.k(m4.d.q(E3.a.a0(f5, kVar.f5266n, kVar2.f5266n), 1, 1000));
            M0.i iVar = (M0.i) H0.D.b(c5.f2807d, c6.f2807d, f5);
            M0.j jVar = (M0.j) H0.D.b(c5.f2808e, c6.f2808e, f5);
            String str = (String) H0.D.b(c5.f2810g, c6.f2810g, f5);
            long c8 = H0.D.c(c5.f2811h, c6.f2811h, f5);
            S0.a aVar = c5.f2812i;
            float f6 = aVar != null ? aVar.f7058a : 0.0f;
            S0.a aVar2 = c6.f2812i;
            float Z5 = E3.a.Z(f6, aVar2 != null ? aVar2.f7058a : 0.0f, f5);
            S0.n nVar = S0.n.f7081c;
            S0.n nVar2 = c5.f2813j;
            if (nVar2 == null) {
                nVar2 = nVar;
            }
            S0.n nVar3 = c6.f2813j;
            if (nVar3 != null) {
                nVar = nVar3;
            }
            S0.n nVar4 = new S0.n(E3.a.Z(nVar2.f7082a, nVar.f7082a, f5), E3.a.Z(nVar2.f7083b, nVar.f7083b, f5));
            O0.b bVar = (O0.b) H0.D.b(c5.f2814k, c6.f2814k, f5);
            long w5 = g0.L.w(c5.f2815l, c6.f2815l, f5);
            S0.j jVar2 = (S0.j) H0.D.b(c5.f2816m, c6.f2816m, f5);
            Q q5 = c5.f2817n;
            if (q5 == null) {
                q5 = new Q();
            }
            Q q6 = c6.f2817n;
            if (q6 == null) {
                q6 = new Q();
            }
            Q q7 = new Q(g0.L.w(q5.f9628a, q6.f9628a, f5), e3.d.S(q5.f9629b, q6.f9629b, f5), E3.a.Z(q5.f9630c, q6.f9630c, f5));
            H0.w wVar2 = c5.f2818o;
            if (wVar2 == null && c6.f2818o == null) {
                wVar = null;
            } else {
                if (wVar2 == null) {
                    wVar2 = H0.w.f2935a;
                }
                wVar = wVar2;
            }
            H0.C c9 = new H0.C(mVar5, c7, kVar3, iVar, jVar, qVar, str, c8, new S0.a(Z5), nVar4, bVar, w5, jVar2, q7, wVar, (AbstractC0812e) H0.D.b(c5.f2819p, c6.f2819p, f5));
            int i5 = H0.u.f2931b;
            H0.t tVar = j5.f2851b;
            S0.i iVar2 = new S0.i(tVar.f2921a);
            H0.t tVar2 = j6.f2851b;
            int i6 = ((S0.i) H0.D.b(iVar2, new S0.i(tVar2.f2921a), f5)).f7074a;
            int i7 = ((S0.k) H0.D.b(new S0.k(tVar.f2922b), new S0.k(tVar2.f2922b), f5)).f7079a;
            long c10 = H0.D.c(tVar.f2923c, tVar2.f2923c, f5);
            S0.o oVar = tVar.f2924d;
            if (oVar == null) {
                oVar = S0.o.f7084c;
            }
            S0.o oVar2 = tVar2.f2924d;
            if (oVar2 == null) {
                oVar2 = S0.o.f7084c;
            }
            S0.o oVar3 = new S0.o(H0.D.c(oVar.f7085a, oVar2.f7085a, f5), H0.D.c(oVar.f7086b, oVar2.f7086b, f5));
            H0.v vVar2 = tVar.f2925e;
            H0.v vVar3 = tVar2.f2925e;
            if (vVar2 == null && vVar3 == null) {
                vVar = null;
            } else {
                H0.v vVar4 = H0.v.f2932c;
                if (vVar2 == null) {
                    vVar2 = vVar4;
                }
                if (vVar3 == null) {
                    vVar3 = vVar4;
                }
                boolean z5 = vVar2.f2933a;
                boolean z6 = vVar3.f2933a;
                if (z5 != z6) {
                    vVar2 = new H0.v(((C0208i) H0.D.b(new C0208i(vVar2.f2934b), new C0208i(vVar3.f2934b), f5)).f2886a, ((Boolean) H0.D.b(Boolean.valueOf(z5), Boolean.valueOf(z6), f5)).booleanValue());
                }
                vVar = vVar2;
            }
            H0.J j7 = new H0.J(c9, new H0.t(i6, i7, c10, oVar3, vVar, (S0.g) H0.D.b(tVar.f2926f, tVar2.f2926f, f5), ((S0.e) H0.D.b(new S0.e(tVar.f2927g), new S0.e(tVar2.f2927g), f5)).f7064a, ((S0.d) H0.D.b(new S0.d(tVar.f2928h), new S0.d(tVar2.f2928h), f5)).f7062a, (S0.p) H0.D.b(tVar.f2929i, tVar2.f2929i, f5)));
            if (this.f4717t) {
                j7 = H0.J.a(j7, ((C0743u) this.f4718u.getValue()).f9689a, 0L, null, null, 0L, 0L, null, null, 16777214);
            }
            N.b(((C0743u) this.f4715r.getValue()).f9689a, j7, this.f4716s, c0372q, 0);
        }
        return o3.z.f13166a;
    }
}
