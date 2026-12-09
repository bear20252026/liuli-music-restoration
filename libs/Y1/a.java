package Y1;

import F1.Q;
import Q1.C0439k;
import Q1.o;
import Q1.p;
import Q1.q;
import Q1.t;
import f2.C0706a;
import k2.m;
import x1.r;

/* loaded from: classes.dex */
public final class a implements o {

    /* renamed from: b, reason: collision with root package name */
    public q f7834b;

    /* renamed from: c, reason: collision with root package name */
    public int f7835c;

    /* renamed from: d, reason: collision with root package name */
    public int f7836d;

    /* renamed from: e, reason: collision with root package name */
    public int f7837e;

    /* renamed from: g, reason: collision with root package name */
    public C0706a f7839g;

    /* renamed from: h, reason: collision with root package name */
    public p f7840h;

    /* renamed from: i, reason: collision with root package name */
    public Q f7841i;

    /* renamed from: j, reason: collision with root package name */
    public m f7842j;

    /* renamed from: a, reason: collision with root package name */
    public final r f7833a = new r(6);

    /* renamed from: f, reason: collision with root package name */
    public long f7838f = -1;

    @Override // Q1.o
    public final void a() {
        m mVar = this.f7842j;
        if (mVar != null) {
            mVar.getClass();
        }
    }

    public final void c() {
        q qVar = this.f7834b;
        qVar.getClass();
        qVar.k();
        this.f7834b.K(new t(-9223372036854775807L));
        this.f7835c = 6;
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        if (j5 == 0) {
            this.f7835c = 0;
            this.f7842j = null;
        } else if (this.f7835c == 5) {
            m mVar = this.f7842j;
            mVar.getClass();
            mVar.d(j5, j6);
        }
    }

    @Override // Q1.o
    public final boolean e(p pVar) {
        C0439k c0439k = (C0439k) pVar;
        r rVar = this.f7833a;
        rVar.D(2);
        c0439k.i(rVar.f16706a, 0, 2, false);
        if (rVar.A() != 65496) {
            return false;
        }
        rVar.D(2);
        c0439k.i(rVar.f16706a, 0, 2, false);
        int A4 = rVar.A();
        this.f7836d = A4;
        if (A4 == 65504) {
            rVar.D(2);
            c0439k.i(rVar.f16706a, 0, 2, false);
            c0439k.k(rVar.A() - 2, false);
            rVar.D(2);
            c0439k.i(rVar.f16706a, 0, 2, false);
            this.f7836d = rVar.A();
        }
        if (this.f7836d != 65505) {
            return false;
        }
        c0439k.k(2, false);
        rVar.D(6);
        c0439k.i(rVar.f16706a, 0, 6, false);
        return rVar.w() == 1165519206 && rVar.A() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x018a  */
    @Override // Q1.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(Q1.p r26, Q1.s r27) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.a.i(Q1.p, Q1.s):int");
    }

    @Override // Q1.o
    public final void m(q qVar) {
        this.f7834b = qVar;
    }
}
