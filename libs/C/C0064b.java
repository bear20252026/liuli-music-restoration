package C;

import K.S1;
import f1.AbstractC0703a;
import g0.C0730g;
import g0.C0735l;
import h1.C0792h;
import i0.C0814g;
import p.C1242c;
import p.C1258k;
import p.C1263n;
import s.InterfaceC1426g0;
import s.g1;
import w0.AbstractC1623Q;
import w0.AbstractC1624S;

/* renamed from: C.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0064b extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f843o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f844p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f845q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f846r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0064b(float f5, Object obj, Object obj2, int i5) {
        super(1);
        this.f843o = i5;
        this.f844p = f5;
        this.f845q = obj;
        this.f846r = obj2;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f843o) {
            case 0:
                y0.F f5 = (y0.F) obj;
                f5.b();
                float f6 = this.f844p;
                C0730g c0730g = (C0730g) this.f845q;
                C0735l c0735l = (C0735l) this.f846r;
                B2.C c5 = f5.f16988n.f9974o;
                long P4 = c5.P();
                c5.I().n();
                try {
                    C0792h c0792h = (C0792h) c5.f450o;
                    c0792h.y(f6, 0.0f);
                    c0792h.u(45.0f, 0L);
                    f5.F(c0730g, 0L, 1.0f, C0814g.f9978a, c0735l, 3);
                    AbstractC0703a.o(c5, P4);
                    return o3.z.f13166a;
                } catch (Throwable th) {
                    AbstractC0703a.o(c5, P4);
                    throw th;
                }
            case 1:
                AbstractC1623Q abstractC1623Q = (AbstractC1623Q) obj;
                C1242c c1242c = ((S1) this.f846r).f3785D;
                AbstractC1623Q.f(abstractC1623Q, (AbstractC1624S) this.f845q, (int) (c1242c != null ? ((Number) c1242c.d()).floatValue() : this.f844p), 0);
                return o3.z.f13166a;
            case 2:
                long longValue = ((Number) obj).longValue();
                g1 g1Var = (g1) this.f845q;
                if (g1Var.f14465b == Long.MIN_VALUE) {
                    g1Var.f14465b = longValue;
                }
                float f7 = g1Var.f14468e;
                C1263n c1263n = new C1263n(f7);
                float f8 = this.f844p;
                C1263n c1263n2 = g1.f14463f;
                long c6 = f8 == 0.0f ? g1Var.f14464a.c(new C1263n(f7), c1263n2, g1Var.f14466c) : E3.a.h0(((float) (longValue - g1Var.f14465b)) / f8);
                float f9 = ((C1263n) g1Var.f14464a.g(c6, c1263n, c1263n2, g1Var.f14466c)).f13438a;
                g1Var.f14466c = (C1263n) g1Var.f14464a.f(c6, c1263n, c1263n2, g1Var.f14466c);
                g1Var.f14465b = longValue;
                float f10 = g1Var.f14468e - f9;
                g1Var.f14468e = f9;
                ((B3.c) this.f846r).invoke(Float.valueOf(f10));
                return o3.z.f13166a;
            default:
                C1258k c1258k = (C1258k) obj;
                float f11 = this.f844p;
                float f12 = 0.0f;
                if (f11 > 0.0f) {
                    f12 = m4.d.n(((Number) c1258k.f13413e.getValue()).floatValue(), f11);
                } else if (f11 < 0.0f) {
                    f12 = m4.d.k(((Number) c1258k.f13413e.getValue()).floatValue(), f11);
                }
                C3.t tVar = (C3.t) this.f845q;
                float f13 = f12 - tVar.f1298n;
                if (f13 != ((InterfaceC1426g0) this.f846r).a(f13) || f12 != ((Number) c1258k.f13413e.getValue()).floatValue()) {
                    c1258k.a();
                }
                tVar.f1298n += f13;
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0064b(g1 g1Var, float f5, B3.c cVar) {
        super(1);
        this.f843o = 2;
        this.f845q = g1Var;
        this.f844p = f5;
        this.f846r = cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0064b(AbstractC1624S abstractC1624S, S1 s12, float f5) {
        super(1);
        this.f843o = 1;
        this.f845q = abstractC1624S;
        this.f846r = s12;
        this.f844p = f5;
    }
}
