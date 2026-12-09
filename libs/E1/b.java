package E1;

import A2.Q;
import E.v;
import K1.A;
import K1.C0308n;
import K1.C0309o;
import K1.C0316w;
import M1.m;
import Q1.o;
import Q1.r;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import c3.AbstractC0582K;
import c3.C0579H;
import c3.u0;
import e4.AbstractC0691c;
import g3.w;
import java.util.List;
import n2.C1153h;
import u1.BinderC1520g;
import u1.C1530q;
import u1.G;
import u1.J;
import u1.f0;
import u1.g0;
import u1.h0;
import u1.i0;
import u1.l0;
import u1.m0;
import v.AbstractC1557c;
import x1.y;
import z2.B0;
import z2.C1862D;
import z2.C1863E;
import z2.C1875b;
import z2.C1912s0;
import z2.C1925z;
import z2.InterfaceC1885e0;
import z2.InterfaceC1906p;
import z2.K0;
import z2.L0;
import z2.R0;
import z2.T;
import z2.V;
import z2.g1;
import z2.h1;
import z2.i1;
import z2.k1;
import z2.l1;
import z2.n1;
import z2.r1;
import z2.v1;
import z2.w1;
import z2.z1;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements x1.l, x1.k, r, m, T, InterfaceC1885e0, K0, x1.e, h1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1913n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f1914o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f1915p;

    public /* synthetic */ b(Object obj, int i5, Object obj2) {
        this.f1913n = i5;
        this.f1914o = obj;
        this.f1915p = obj2;
    }

    @Override // z2.K0
    public void a(C1912s0 c1912s0) {
        switch (this.f1913n) {
            case 14:
                Bundle bundle = (Bundle) this.f1915p;
                L0 l02 = (L0) this.f1914o;
                if (bundle == null) {
                    l02.getClass();
                    Bundle bundle2 = Bundle.EMPTY;
                }
                l02.f17852g.m(c1912s0);
                return;
            default:
                L0 l03 = (L0) this.f1914o;
                l03.getClass();
                String str = ((Q) this.f1915p).f167n;
                if (TextUtils.isEmpty(str)) {
                    x1.c.x("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    return;
                }
                r1 r1Var = l03.f17852g.f17759s;
                if (!r1Var.M0(17)) {
                    x1.c.x("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                    return;
                }
                g0 p02 = r1Var.p0();
                f0 f0Var = new f0();
                for (int i5 = 0; i5 < p02.p(); i5++) {
                    if (TextUtils.equals(p02.n(i5, f0Var, 0L).f15208c.f14963a, str)) {
                        r1Var.r0(i5);
                        return;
                    }
                }
                return;
        }
    }

    @Override // x1.e
    public void b(Object obj) {
        r1 r1Var = (r1) obj;
        switch (this.f1913n) {
            case 16:
                i1 i1Var = (i1) this.f1914o;
                i1Var.getClass();
                m0 m0Var = (m0) this.f1915p;
                if (!m0Var.f15344A.isEmpty()) {
                    l0 c5 = m0Var.a().c();
                    u0 it = m0Var.f15344A.values().iterator();
                    while (it.hasNext()) {
                        i0 i0Var = (i0) it.next();
                        h0 h0Var = (h0) i1Var.f18082g.f8857u.get(i0Var.f15256a.f15236b);
                        if (h0Var == null || i0Var.f15256a.f15235a != h0Var.f15235a) {
                            c5.a(i0Var);
                        } else {
                            c5.a(new i0(h0Var, i0Var.f15257b));
                        }
                    }
                    m0Var = c5.b();
                }
                r1Var.u0(m0Var);
                return;
            default:
                B0 b02 = (B0) ((i1) this.f1914o).f18078c.get();
                if (b02 == null || b02.i()) {
                    return;
                }
                b02.g((C1912s0) this.f1915p, false);
                return;
        }
    }

    @Override // z2.T
    public void d(InterfaceC1906p interfaceC1906p, int i5) {
        switch (this.f1913n) {
            case AbstractC1557c.f15657f /* 5 */:
                V v4 = (V) this.f1914o;
                v4.getClass();
                interfaceC1906p.d(v4.f17914c, i5, ((J) this.f1915p).c());
                return;
            case AbstractC1557c.f15655d /* 6 */:
                interfaceC1906p.G(((V) this.f1914o).f17914c, i5, ((m0) this.f1915p).c());
                return;
            case 7:
                interfaceC1906p.J(((V) this.f1914o).f17914c, i5, (Surface) this.f1915p);
                return;
            case 8:
            default:
                V v5 = (V) this.f1914o;
                v5.getClass();
                u1.Q q5 = (u1.Q) this.f1915p;
                q5.getClass();
                Bundle bundle = new Bundle();
                bundle.putFloat(u1.Q.f15090e, q5.f15092a);
                bundle.putFloat(u1.Q.f15091f, q5.f15093b);
                interfaceC1906p.Z(v5.f17914c, i5, bundle);
                return;
            case AbstractC1557c.f15654c /* 9 */:
                V v6 = (V) this.f1914o;
                v6.getClass();
                C0579H j5 = AbstractC0582K.j();
                int i6 = 0;
                while (true) {
                    List list = (List) this.f1915p;
                    if (i6 >= list.size()) {
                        interfaceC1906p.b1(v6.f17914c, i5, new BinderC1520g(j5.h()));
                        return;
                    } else {
                        j5.a(((G) list.get(i6)).b(true));
                        i6++;
                    }
                }
        }
    }

    @Override // Q1.r
    public o[] e() {
        C0309o c0309o = (C0309o) this.f1914o;
        n2.k kVar = c0309o.f4586c;
        C1530q c1530q = (C1530q) this.f1915p;
        return new o[]{kVar.f(c1530q) ? new C1153h(c0309o.f4586c.g(c1530q), c1530q) : new C0308n(c1530q)};
    }

    @Override // z2.h1
    public Object f(B0 b02, C1912s0 c1912s0, int i5) {
        switch (this.f1913n) {
            case 18:
                return b02.i() ? AbstractC0691c.v(new z1(-100)) : y.P((w) ((h1) this.f1914o).f(b02, c1912s0, i5), new C1863E(b02, c1912s0, (R0) this.f1915p, 3));
            default:
                return b02.i() ? AbstractC0691c.v(new z1(-100)) : y.P((w) ((h1) this.f1914o).f(b02, c1912s0, i5), new C1863E(b02, c1912s0, (g1) this.f1915p, 4));
        }
    }

    @Override // z2.InterfaceC1885e0
    public void g(V v4) {
        l1 l1Var;
        boolean z4;
        boolean z5;
        switch (this.f1913n) {
            case 12:
                if (v4.K0()) {
                    n1 n1Var = v4.f17937z;
                    n1 n1Var2 = (n1) this.f1914o;
                    l1 l1Var2 = (l1) this.f1915p;
                    if (n1Var != null && (l1Var = v4.f17911A) != null) {
                        Pair i5 = k1.i(n1Var, l1Var, n1Var2, l1Var2, v4.f17931t);
                        n1Var2 = (n1) i5.first;
                        l1Var2 = (l1) i5.second;
                    }
                    v4.f17937z = null;
                    v4.f17911A = null;
                    if (!v4.f17921j.isEmpty()) {
                        v4.f17937z = n1Var2;
                        v4.f17911A = l1Var2;
                        return;
                    }
                    n1 n1Var3 = v4.f17925n;
                    n1 n1Var4 = (n1) k1.i(n1Var3, l1.f18118c, n1Var2, l1Var2, v4.f17931t).first;
                    v4.f17925n = n1Var4;
                    Integer valueOf = (n1Var3.f18176d.equals(n1Var2.f18176d) && n1Var3.f18177e.equals(n1Var2.f18177e)) ? null : Integer.valueOf(n1Var4.f18178f);
                    Integer valueOf2 = !y.a(n1Var3.s(), n1Var4.s()) ? Integer.valueOf(n1Var4.f18174b) : null;
                    Integer valueOf3 = !n1Var3.f18182j.equals(n1Var4.f18182j) ? Integer.valueOf(n1Var4.f18183k) : null;
                    int i6 = n1Var3.f18193u;
                    int i7 = n1Var4.f18193u;
                    v4.g1(n1Var3, n1Var4, valueOf3, (i6 == i7 && n1Var3.f18192t == n1Var4.f18192t) ? null : Integer.valueOf(i7), valueOf, valueOf2);
                    return;
                }
                return;
            default:
                if (v4.K0()) {
                    u1.T t4 = v4.f17929r;
                    u1.T t5 = (u1.T) this.f1915p;
                    boolean z6 = !y.a(t4, t5);
                    w1 w1Var = v4.f17928q;
                    w1 w1Var2 = (w1) this.f1914o;
                    boolean z7 = !y.a(w1Var, w1Var2);
                    if (z6 || z7) {
                        v4.f17928q = w1Var2;
                        if (z6) {
                            v4.f17929r = t5;
                            u1.T t6 = v4.f17931t;
                            u1.T Q02 = V.Q0(t5, v4.f17930s);
                            v4.f17931t = Q02;
                            z4 = !Q02.equals(t6);
                        } else {
                            z4 = false;
                        }
                        if (z7 || z4) {
                            c3.f0 f0Var = v4.f17927p;
                            c3.f0 a5 = C1875b.a(v4.f17926o, w1Var2, v4.f17931t);
                            v4.f17927p = a5;
                            z5 = !a5.equals(f0Var);
                        } else {
                            z5 = false;
                        }
                        if (z4) {
                            v4.f17919h.f(13, new C1862D(v4, 15));
                        }
                        C1925z c1925z = v4.f17912a;
                        if (z7) {
                            c1925z.getClass();
                            x1.c.i(Looper.myLooper() == c1925z.f18318e.getLooper());
                            c1925z.f18317d.u();
                        }
                        if (z5) {
                            c1925z.getClass();
                            x1.c.i(Looper.myLooper() == c1925z.f18318e.getLooper());
                            c1925z.f18317d.i();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    @Override // M1.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c3.f0 h(int r17, u1.h0 r18, int[] r19) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.b.h(int, u1.h0, int[]):c3.f0");
    }

    @Override // x1.k
    public void invoke(Object obj) {
        switch (this.f1913n) {
            case 1:
                j jVar = (j) obj;
                jVar.getClass();
                a aVar = (a) this.f1914o;
                if (aVar.f1906d == null) {
                    return;
                }
                C0316w c0316w = (C0316w) this.f1915p;
                C1530q c1530q = c0316w.f4621c;
                c1530q.getClass();
                A a5 = aVar.f1906d;
                a5.getClass();
                v vVar = new v(c1530q, 11, jVar.f1948b.c(aVar.f1904b, a5));
                int i5 = c0316w.f4620b;
                if (i5 != 0) {
                    if (i5 == 1) {
                        jVar.f1962p = vVar;
                        return;
                    } else if (i5 != 2) {
                        if (i5 != 3) {
                            return;
                        }
                        jVar.f1963q = vVar;
                        return;
                    }
                }
                jVar.f1961o = vVar;
                return;
            case 8:
                ((u1.V) obj).C(((Integer) this.f1915p).intValue(), (G) this.f1914o);
                return;
            default:
                ((u1.V) obj).C(((Integer) this.f1915p).intValue(), ((n1) ((B0.b) this.f1914o).f340a).s());
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x06de A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05ca  */
    /* JADX WARN: Type inference failed for: r14v19, types: [java.lang.Object, u1.q] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    @Override // x1.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void k(java.lang.Object r30, u1.C1527n r31) {
        /*
            Method dump skipped, instructions count: 1810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.b.k(java.lang.Object, u1.n):void");
    }

    public /* synthetic */ b(L0 l02, v1 v1Var, Bundle bundle) {
        this.f1913n = 14;
        this.f1914o = l02;
        this.f1915p = bundle;
    }
}
