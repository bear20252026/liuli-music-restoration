package P3;

import N3.x0;
import e1.AbstractC0672c;
import o3.z;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class r extends g {

    /* renamed from: y, reason: collision with root package name */
    public final a f6504y;

    public r(int i5, a aVar, B3.c cVar) {
        super(i5, cVar);
        this.f6504y = aVar;
        if (aVar != a.f6448n) {
            if (i5 < 1) {
                throw new IllegalArgumentException(B1.s.g("Buffered channel capacity must be at least 1, but ", i5, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + C3.x.a(g.class).b() + " instead").toString());
        }
    }

    @Override // P3.g
    public final boolean A() {
        return this.f6504y == a.f6449o;
    }

    public final Object M(Object obj, boolean z4) {
        o oVar;
        B3.c cVar;
        D0.e b5;
        a aVar = a.f6450p;
        z zVar = z.f13166a;
        if (this.f6504y == aVar) {
            Object p4 = super.p(obj);
            if ((!(p4 instanceof m)) || (p4 instanceof l)) {
                return p4;
            }
            if (!z4 || (cVar = this.f6475o) == null || (b5 = S3.a.b(cVar, obj, null)) == null) {
                return zVar;
            }
            throw b5;
        }
        g3.q qVar = i.f6480d;
        o oVar2 = (o) g.f6469t.get(this);
        while (true) {
            long andIncrement = g.f6465p.getAndIncrement(this);
            long j5 = andIncrement & 1152921504606846975L;
            boolean y2 = y(andIncrement, false);
            int i5 = i.f6478b;
            long j6 = i5;
            long j7 = j5 / j6;
            int i6 = (int) (j5 % j6);
            if (oVar2.f7176c != j7) {
                o b6 = g.b(this, j7, oVar2);
                if (b6 != null) {
                    oVar = b6;
                } else if (y2) {
                    return new l(v());
                }
            } else {
                oVar = oVar2;
            }
            int f5 = g.f(this, oVar, i6, obj, j5, qVar, y2);
            if (f5 == 0) {
                oVar.a();
                return zVar;
            }
            if (f5 == 1) {
                return zVar;
            }
            if (f5 == 2) {
                if (y2) {
                    oVar.h();
                    return new l(v());
                }
                x0 x0Var = qVar instanceof x0 ? (x0) qVar : null;
                if (x0Var != null) {
                    x0Var.a(oVar, i6 + i5);
                }
                o((oVar.f7176c * j6) + i6);
                return zVar;
            }
            if (f5 == 3) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (f5 == 4) {
                if (j5 < g.f6466q.get(this)) {
                    oVar.a();
                }
                return new l(v());
            }
            if (f5 == 5) {
                oVar.a();
            }
            oVar2 = oVar;
        }
    }

    @Override // P3.g, P3.w
    public final Object p(Object obj) {
        return M(obj, false);
    }

    @Override // P3.g, P3.w
    public final Object r(Object obj, InterfaceC1488d interfaceC1488d) {
        D0.e b5;
        if (!(M(obj, true) instanceof l)) {
            return z.f13166a;
        }
        B3.c cVar = this.f6475o;
        if (cVar == null || (b5 = S3.a.b(cVar, obj, null)) == null) {
            throw v();
        }
        AbstractC0672c.k(b5, v());
        throw b5;
    }
}
