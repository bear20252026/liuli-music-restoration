package x;

import N.C0346d;
import N.C0357i0;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.V;
import N.V0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* renamed from: x.P, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1695P implements W.i, W.c {

    /* renamed from: a, reason: collision with root package name */
    public final W.i f16560a;

    /* renamed from: b, reason: collision with root package name */
    public final C0357i0 f16561b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f16562c;

    public C1695P(W.i iVar, Map map) {
        C1693N c1693n = new C1693N(iVar, 0);
        V0 v0 = W.k.f7548a;
        this.f16560a = new W.j(map, c1693n);
        this.f16561b = C0346d.Q(null, V.f5595s);
        this.f16562c = new LinkedHashSet();
    }

    @Override // W.c
    public final void a(Object obj, V.a aVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-697180401);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(obj) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(aVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(this) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            W.c cVar = (W.c) this.f16561b.getValue();
            if (cVar == null) {
                throw new IllegalArgumentException("null wrappedHolder".toString());
            }
            cVar.a(obj, aVar, c0372q, i6 & 126);
            boolean i7 = c0372q.i(this) | c0372q.i(obj);
            Object N4 = c0372q.N();
            if (i7 || N4 == C0364m.f5651a) {
                N4 = new q.r(this, 10, obj);
                c0372q.h0(N4);
            }
            C0346d.c(obj, (B3.c) N4, c0372q);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C.K(i5, 8, this, obj, aVar);
        }
    }

    @Override // W.i
    public final boolean b(Object obj) {
        return this.f16560a.b(obj);
    }

    @Override // W.i
    public final Map c() {
        W.c cVar = (W.c) this.f16561b.getValue();
        if (cVar != null) {
            Iterator it = this.f16562c.iterator();
            while (it.hasNext()) {
                cVar.e(it.next());
            }
        }
        return this.f16560a.c();
    }

    @Override // W.i
    public final Object d(String str) {
        return this.f16560a.d(str);
    }

    @Override // W.c
    public final void e(Object obj) {
        W.c cVar = (W.c) this.f16561b.getValue();
        if (cVar == null) {
            throw new IllegalArgumentException("null wrappedHolder".toString());
        }
        cVar.e(obj);
    }

    @Override // W.i
    public final B2.C f(String str, B3.a aVar) {
        return this.f16560a.f(str, aVar);
    }
}
