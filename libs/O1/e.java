package O1;

import A2.C0032v;
import D1.K;
import G.C0185n;
import K1.C0307m;
import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArraySet;
import u1.C1529p;
import u1.C1530q;
import u1.M;
import u1.r0;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: m, reason: collision with root package name */
    public static final E2.c f6204m = new E2.c(1);

    /* renamed from: a, reason: collision with root package name */
    public final d f6205a;

    /* renamed from: b, reason: collision with root package name */
    public final p f6206b;

    /* renamed from: c, reason: collision with root package name */
    public final u f6207c;

    /* renamed from: d, reason: collision with root package name */
    public final b f6208d;

    /* renamed from: e, reason: collision with root package name */
    public final x1.t f6209e;

    /* renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArraySet f6210f;

    /* renamed from: g, reason: collision with root package name */
    public C1530q f6211g;

    /* renamed from: h, reason: collision with root package name */
    public K f6212h;

    /* renamed from: i, reason: collision with root package name */
    public x1.v f6213i;

    /* renamed from: j, reason: collision with root package name */
    public Pair f6214j;

    /* renamed from: k, reason: collision with root package name */
    public int f6215k;

    /* renamed from: l, reason: collision with root package name */
    public int f6216l;

    public e(C0307m c0307m) {
        d dVar = new d(this, (Context) c0307m.f4577b);
        this.f6205a = dVar;
        x1.t tVar = (x1.t) c0307m.f4581f;
        this.f6209e = tVar;
        p pVar = (p) c0307m.f4578c;
        this.f6206b = pVar;
        pVar.f6292l = tVar;
        this.f6207c = new u(new C0032v(this), pVar);
        b bVar = (b) c0307m.f4580e;
        x1.c.j(bVar);
        this.f6208d = bVar;
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.f6210f = copyOnWriteArraySet;
        this.f6216l = 0;
        copyOnWriteArraySet.add(dVar);
    }

    public final void a(long j5, long j6) {
        u uVar;
        C0185n c0185n;
        int i5;
        if (this.f6215k != 0 || (i5 = (c0185n = (uVar = this.f6207c).f6322f).f2638c) == 0) {
            return;
        }
        if (i5 == 0) {
            throw new NoSuchElementException();
        }
        long j7 = ((long[]) c0185n.f2640e)[c0185n.f2637b];
        Long l5 = (Long) uVar.f6321e.l(j7);
        p pVar = uVar.f6318b;
        if (l5 != null && l5.longValue() != uVar.f6325i) {
            uVar.f6325i = l5.longValue();
            pVar.c(2);
        }
        int a5 = uVar.f6318b.a(j7, j5, j6, uVar.f6325i, false, uVar.f6319c);
        C0032v c0032v = uVar.f6317a;
        if (a5 != 0 && a5 != 1) {
            if (a5 != 2 && a5 != 3 && a5 != 4) {
                if (a5 != 5) {
                    throw new IllegalStateException(String.valueOf(a5));
                }
                return;
            }
            uVar.f6326j = j7;
            c0185n.g();
            Iterator it = ((e) c0032v.f311n).f6210f.iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                dVar.f6202k.execute(new c(dVar, dVar.f6201j, 1));
            }
            x1.c.j(null);
            throw null;
        }
        uVar.f6326j = j7;
        boolean z4 = a5 == 0;
        long g5 = c0185n.g();
        r0 r0Var = (r0) uVar.f6320d.l(g5);
        if (r0Var != null && !r0Var.equals(r0.f15493e) && !r0Var.equals(uVar.f6324h)) {
            uVar.f6324h = r0Var;
            c0032v.getClass();
            C1529p c1529p = new C1529p();
            c1529p.f15412s = r0Var.f15498a;
            c1529p.f15413t = r0Var.f15499b;
            c1529p.f15406m = M.i("video/raw");
            C1530q c1530q = new C1530q(c1529p);
            e eVar = (e) c0032v.f311n;
            eVar.f6211g = c1530q;
            Iterator it2 = eVar.f6210f.iterator();
            while (it2.hasNext()) {
                d dVar2 = (d) it2.next();
                dVar2.f6202k.execute(new c(dVar2, dVar2.f6201j, r0Var));
            }
        }
        if (!z4) {
            long j8 = uVar.f6319c.f6280b;
        }
        boolean z5 = pVar.f6285e != 3;
        pVar.f6285e = 3;
        pVar.f6292l.getClass();
        pVar.f6287g = x1.y.F(SystemClock.elapsedRealtime());
        e eVar2 = (e) c0032v.f311n;
        if (z5 && eVar2.f6214j != null) {
            Iterator it3 = eVar2.f6210f.iterator();
            while (it3.hasNext()) {
                d dVar3 = (d) it3.next();
                dVar3.f6202k.execute(new c(dVar3, dVar3.f6201j, 2));
            }
        }
        if (eVar2.f6212h != null) {
            if (eVar2.f6211g == null) {
                new C1529p().a();
            }
            K k5 = eVar2.f6212h;
            eVar2.f6209e.getClass();
            k5.d(g5, System.nanoTime());
        }
        x1.c.j(null);
        throw null;
    }
}
