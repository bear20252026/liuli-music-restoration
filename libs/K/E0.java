package K;

import C.AbstractC0080j;
import C.C0077h0;
import C.C0079i0;
import G.C0188q;
import N.C0372q;
import com.liuli.music.R;

/* loaded from: classes.dex */
public final class E0 extends C3.m implements B3.e {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ boolean f3508A;

    /* renamed from: B, reason: collision with root package name */
    public final /* synthetic */ int f3509B;

    /* renamed from: C, reason: collision with root package name */
    public final /* synthetic */ int f3510C;

    /* renamed from: D, reason: collision with root package name */
    public final /* synthetic */ C0188q f3511D;

    /* renamed from: E, reason: collision with root package name */
    public final /* synthetic */ u.l f3512E;

    /* renamed from: F, reason: collision with root package name */
    public final /* synthetic */ B3.e f3513F;

    /* renamed from: G, reason: collision with root package name */
    public final /* synthetic */ B3.e f3514G;
    public final /* synthetic */ B3.e H;
    public final /* synthetic */ B3.e I;

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ B3.e f3515J;

    /* renamed from: K, reason: collision with root package name */
    public final /* synthetic */ B3.e f3516K;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ g0.S f3517L;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Z.o f3518o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.e f3519p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ T0.b f3520q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f3521r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ K1 f3522s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f3523t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.c f3524u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f3525v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ boolean f3526w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ H0.J f3527x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ C0079i0 f3528y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ C0077h0 f3529z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(Z.o oVar, B3.e eVar, T0.b bVar, boolean z4, K1 k12, String str, B3.c cVar, boolean z5, boolean z6, H0.J j5, C0079i0 c0079i0, C0077h0 c0077h0, boolean z7, int i5, int i6, C0188q c0188q, u.l lVar, B3.e eVar2, B3.e eVar3, B3.e eVar4, B3.e eVar5, B3.e eVar6, B3.e eVar7, g0.S s5) {
        super(2);
        this.f3518o = oVar;
        this.f3519p = eVar;
        this.f3520q = bVar;
        this.f3521r = z4;
        this.f3522s = k12;
        this.f3523t = str;
        this.f3524u = cVar;
        this.f3525v = z5;
        this.f3526w = z6;
        this.f3527x = j5;
        this.f3528y = c0079i0;
        this.f3529z = c0077h0;
        this.f3508A = z7;
        this.f3509B = i5;
        this.f3510C = i6;
        this.f3511D = c0188q;
        this.f3512E = lVar;
        this.f3513F = eVar2;
        this.f3514G = eVar3;
        this.H = eVar4;
        this.I = eVar5;
        this.f3515J = eVar6;
        this.f3516K = eVar7;
        this.f3517L = s5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            Z.o oVar = Z.l.f7932b;
            if (this.f3519p != null) {
                oVar = androidx.compose.foundation.layout.a.n(F0.j.a(oVar, true, C0282u.f4186t), 0.0f, this.f3520q.L(I0.f3609b), 0.0f, 0.0f, 13);
            }
            Z.o i5 = this.f3518o.i(oVar);
            String b5 = L.u.b(R.string.default_error_message, c0372q);
            float f5 = L.N.f4755b;
            if (this.f3521r) {
                i5 = F0.j.a(i5, false, new F0.k(b5, 5));
            }
            Z.o a5 = androidx.compose.foundation.layout.d.a(i5, B0.f3459c, B0.f3458b);
            K1 k12 = this.f3522s;
            boolean z4 = this.f3521r;
            g0.U u4 = new g0.U(z4 ? k12.f3687j : k12.f3686i);
            B3.e eVar = this.f3516K;
            g0.S s5 = this.f3517L;
            String str = this.f3523t;
            boolean z5 = this.f3525v;
            boolean z6 = this.f3508A;
            C0188q c0188q = this.f3511D;
            u.l lVar = this.f3512E;
            AbstractC0080j.a(str, this.f3524u, a5, z5, this.f3526w, this.f3527x, this.f3528y, this.f3529z, z6, this.f3509B, this.f3510C, c0188q, null, lVar, u4, V.f.b(1474611661, new D0(str, z5, z6, c0188q, lVar, z4, this.f3519p, this.f3513F, this.f3514G, this.H, this.I, this.f3515J, eVar, k12, s5), c0372q), c0372q, 0, 196608, 4096);
        }
        return o3.z.f13166a;
    }
}
