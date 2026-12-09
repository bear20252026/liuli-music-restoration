package M1;

import D1.AbstractC0120e;
import android.text.TextUtils;
import c3.AbstractC0572A;
import c3.AbstractC0582K;
import c3.c0;
import c3.d0;
import c3.m0;
import u1.C1530q;
import u1.h0;
import u1.k0;
import x1.y;

/* loaded from: classes.dex */
public final class e extends n implements Comparable {

    /* renamed from: A, reason: collision with root package name */
    public final boolean f5295A;

    /* renamed from: B, reason: collision with root package name */
    public final int f5296B;

    /* renamed from: C, reason: collision with root package name */
    public final int f5297C;

    /* renamed from: D, reason: collision with root package name */
    public final boolean f5298D;

    /* renamed from: E, reason: collision with root package name */
    public final int f5299E;

    /* renamed from: F, reason: collision with root package name */
    public final int f5300F;

    /* renamed from: G, reason: collision with root package name */
    public final int f5301G;
    public final int H;
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f5302J;

    /* renamed from: r, reason: collision with root package name */
    public final int f5303r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f5304s;

    /* renamed from: t, reason: collision with root package name */
    public final String f5305t;

    /* renamed from: u, reason: collision with root package name */
    public final i f5306u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f5307v;

    /* renamed from: w, reason: collision with root package name */
    public final int f5308w;

    /* renamed from: x, reason: collision with root package name */
    public final int f5309x;

    /* renamed from: y, reason: collision with root package name */
    public final int f5310y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f5311z;

    public e(int i5, h0 h0Var, int i6, i iVar, int i7, boolean z4, d dVar, int i8) {
        super(i5, h0Var, i6);
        int i9;
        int i10;
        int i11;
        boolean z5;
        this.f5306u = iVar;
        int i12 = iVar.f5358r0 ? 24 : 16;
        int i13 = 1;
        int i14 = 0;
        this.f5311z = iVar.f5354n0 && (i8 & i12) != 0;
        this.f5305t = p.g(this.f5378q.f15468d);
        this.f5307v = AbstractC0120e.p(i7, false);
        int i15 = 0;
        while (true) {
            AbstractC0582K abstractC0582K = iVar.f15359n;
            i9 = Integer.MAX_VALUE;
            if (i15 >= abstractC0582K.size()) {
                i10 = 0;
                i15 = Integer.MAX_VALUE;
                break;
            } else {
                i10 = p.d(this.f5378q, (String) abstractC0582K.get(i15), false);
                if (i10 > 0) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        this.f5309x = i15;
        this.f5308w = i10;
        this.f5310y = p.b(this.f5378q.f15470f, iVar.f15360o);
        C1530q c1530q = this.f5378q;
        int i16 = c1530q.f15470f;
        this.f5295A = i16 == 0 || (i16 & 1) != 0;
        this.f5298D = (c1530q.f15469e & 1) != 0;
        int i17 = c1530q.f15456B;
        this.f5299E = i17;
        this.f5300F = c1530q.f15457C;
        int i18 = c1530q.f15473i;
        this.f5301G = i18;
        this.f5304s = (i18 == -1 || i18 <= iVar.f15362q) && (i17 == -1 || i17 <= iVar.f15361p) && dVar.apply(c1530q);
        String[] w4 = y.w();
        int i19 = 0;
        while (true) {
            if (i19 >= w4.length) {
                i11 = 0;
                i19 = Integer.MAX_VALUE;
                break;
            } else {
                i11 = p.d(this.f5378q, w4[i19], false);
                if (i11 > 0) {
                    break;
                } else {
                    i19++;
                }
            }
        }
        this.f5296B = i19;
        this.f5297C = i11;
        int i20 = 0;
        while (true) {
            AbstractC0582K abstractC0582K2 = iVar.f15363r;
            if (i20 < abstractC0582K2.size()) {
                String str = this.f5378q.f15478n;
                if (str != null && str.equals(abstractC0582K2.get(i20))) {
                    i9 = i20;
                    break;
                }
                i20++;
            } else {
                break;
            }
        }
        this.H = i9;
        this.I = AbstractC0120e.g(i7) == 128;
        this.f5302J = AbstractC0120e.h(i7) == 64;
        i iVar2 = this.f5306u;
        if (AbstractC0120e.p(i7, iVar2.f5360t0) && ((z5 = this.f5304s) || iVar2.f5353m0)) {
            k0 k0Var = iVar2.f15364s;
            int i21 = k0Var.f15274a;
            C1530q c1530q2 = this.f5378q;
            if (i21 != 2 || p.h(iVar2, i7, c1530q2)) {
                if (AbstractC0120e.p(i7, false) && z5 && c1530q2.f15473i != -1 && !iVar2.f15371z && !iVar2.f15370y && ((iVar2.v0 || !z4) && k0Var.f15274a != 2 && (i12 & i7) != 0)) {
                    i13 = 2;
                }
                i14 = i13;
            }
        }
        this.f5303r = i14;
    }

    @Override // M1.n
    public final int a() {
        return this.f5303r;
    }

    @Override // M1.n
    public final boolean b(n nVar) {
        int i5;
        String str;
        int i6;
        e eVar = (e) nVar;
        i iVar = this.f5306u;
        boolean z4 = iVar.f5356p0;
        C1530q c1530q = eVar.f5378q;
        C1530q c1530q2 = this.f5378q;
        if ((z4 || ((i6 = c1530q2.f15456B) != -1 && i6 == c1530q.f15456B)) && ((this.f5311z || ((str = c1530q2.f15478n) != null && TextUtils.equals(str, c1530q.f15478n))) && (iVar.f5355o0 || ((i5 = c1530q2.f15457C) != -1 && i5 == c1530q.f15457C)))) {
            if (!iVar.f5357q0) {
                if (this.I != eVar.I || this.f5302J != eVar.f5302J) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(e eVar) {
        boolean z4 = this.f5307v;
        boolean z5 = this.f5304s;
        d0 a5 = (z5 && z4) ? p.f5394j : p.f5394j.a();
        AbstractC0572A c5 = AbstractC0572A.f8790a.c(z4, eVar.f5307v);
        Integer valueOf = Integer.valueOf(this.f5309x);
        Integer valueOf2 = Integer.valueOf(eVar.f5309x);
        c0.f8845n.getClass();
        m0 m0Var = m0.f8894n;
        AbstractC0572A b5 = c5.b(valueOf, valueOf2, m0Var).a(this.f5308w, eVar.f5308w).a(this.f5310y, eVar.f5310y).c(this.f5298D, eVar.f5298D).c(this.f5295A, eVar.f5295A).b(Integer.valueOf(this.f5296B), Integer.valueOf(eVar.f5296B), m0Var).a(this.f5297C, eVar.f5297C).c(z5, eVar.f5304s).b(Integer.valueOf(this.H), Integer.valueOf(eVar.H), m0Var);
        boolean z6 = this.f5306u.f15370y;
        int i5 = this.f5301G;
        int i6 = eVar.f5301G;
        if (z6) {
            b5 = b5.b(Integer.valueOf(i5), Integer.valueOf(i6), p.f5394j.a());
        }
        AbstractC0572A b6 = b5.c(this.I, eVar.I).c(this.f5302J, eVar.f5302J).b(Integer.valueOf(this.f5299E), Integer.valueOf(eVar.f5299E), a5).b(Integer.valueOf(this.f5300F), Integer.valueOf(eVar.f5300F), a5);
        if (y.a(this.f5305t, eVar.f5305t)) {
            b6 = b6.b(Integer.valueOf(i5), Integer.valueOf(i6), a5);
        }
        return b6.e();
    }
}
