package O1;

import D1.C0128m;
import F1.I;
import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import c3.AbstractC0582K;
import c3.C0580I;
import c3.f0;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import u1.C1522i;
import u1.C1529p;
import u1.C1530q;
import u1.p0;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Context f6192a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6193b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f6194c;

    /* renamed from: d, reason: collision with root package name */
    public C1530q f6195d;

    /* renamed from: e, reason: collision with root package name */
    public long f6196e;

    /* renamed from: f, reason: collision with root package name */
    public long f6197f;

    /* renamed from: g, reason: collision with root package name */
    public long f6198g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6199h;

    /* renamed from: i, reason: collision with root package name */
    public long f6200i;

    /* renamed from: j, reason: collision with root package name */
    public y f6201j;

    /* renamed from: k, reason: collision with root package name */
    public Executor f6202k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e f6203l;

    public d(e eVar, Context context) {
        this.f6203l = eVar;
        this.f6192a = context;
        this.f6193b = x1.y.C(context) ? 1 : 5;
        this.f6194c = new ArrayList();
        this.f6198g = -9223372036854775807L;
        this.f6201j = y.f6335g;
        this.f6202k = e.f6204m;
    }

    public final void a(boolean z4) {
        this.f6199h = false;
        this.f6198g = -9223372036854775807L;
        e eVar = this.f6203l;
        if (eVar.f6216l == 1) {
            eVar.f6215k++;
            eVar.f6207c.a();
            x1.v vVar = eVar.f6213i;
            x1.c.j(vVar);
            vVar.c(new I(6, eVar));
        }
        if (z4) {
            p pVar = eVar.f6206b;
            t tVar = pVar.f6282b;
            tVar.f6312m = 0L;
            tVar.f6315p = -1L;
            tVar.f6313n = -1L;
            pVar.f6288h = -9223372036854775807L;
            pVar.f6286f = -9223372036854775807L;
            pVar.c(1);
            pVar.f6289i = -9223372036854775807L;
        }
    }

    public final void b(C1530q c1530q) {
        e eVar = this.f6203l;
        x1.c.i(eVar.f6216l == 0);
        C1522i c1522i = c1530q.f15455A;
        if (c1522i == null || !c1522i.d()) {
            c1522i = C1522i.f15240h;
        }
        if (c1522i.f15249c != 7 || x1.y.f16720a < 34) {
        }
        Looper myLooper = Looper.myLooper();
        x1.c.j(myLooper);
        eVar.f6213i = eVar.f6209e.a(myLooper, null);
        try {
            b bVar = eVar.f6208d;
            C0580I c0580i = AbstractC0582K.f8806o;
            f0 f0Var = f0.f8859r;
            bVar.a();
            Pair pair = eVar.f6214j;
            if (pair == null) {
                throw null;
            }
            int i5 = ((x1.s) pair.second).f16710a;
            throw null;
        } catch (p0 e5) {
            throw new z(e5, c1530q);
        }
    }

    public final void c() {
        if (this.f6195d == null) {
            return;
        }
        new ArrayList().addAll(this.f6194c);
        C1530q c1530q = this.f6195d;
        c1530q.getClass();
        x1.c.j(null);
        C1522i c1522i = c1530q.f15455A;
        if (c1522i == null || !c1522i.d()) {
            C1522i c1522i2 = C1522i.f15240h;
        }
        int i5 = c1530q.f15484t;
        x1.c.c("width must be positive, but is: " + i5, i5 > 0);
        int i6 = c1530q.f15485u;
        x1.c.c("height must be positive, but is: " + i6, i6 > 0);
        throw null;
    }

    public final void d(long j5, long j6) {
        try {
            this.f6203l.a(j5, j6);
        } catch (C0128m e5) {
            C1530q c1530q = this.f6195d;
            if (c1530q == null) {
                c1530q = new C1530q(new C1529p());
            }
            throw new z(e5, c1530q);
        }
    }

    public final void e(Surface surface, x1.s sVar) {
        e eVar = this.f6203l;
        Pair pair = eVar.f6214j;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((x1.s) eVar.f6214j.second).equals(sVar)) {
            return;
        }
        eVar.f6214j = Pair.create(surface, sVar);
        int i5 = sVar.f16710a;
    }
}
