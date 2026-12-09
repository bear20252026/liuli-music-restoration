package W1;

import Q1.C0439k;
import Q1.m;
import Q1.o;
import Q1.p;
import Q1.q;
import x1.r;

/* loaded from: classes.dex */
public final class b implements o {

    /* renamed from: a, reason: collision with root package name */
    public final r f7635a = new r(4);

    /* renamed from: b, reason: collision with root package name */
    public final r f7636b = new r(9);

    /* renamed from: c, reason: collision with root package name */
    public final r f7637c = new r(11);

    /* renamed from: d, reason: collision with root package name */
    public final r f7638d = new r();

    /* renamed from: e, reason: collision with root package name */
    public final c f7639e;

    /* renamed from: f, reason: collision with root package name */
    public q f7640f;

    /* renamed from: g, reason: collision with root package name */
    public int f7641g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f7642h;

    /* renamed from: i, reason: collision with root package name */
    public long f7643i;

    /* renamed from: j, reason: collision with root package name */
    public int f7644j;

    /* renamed from: k, reason: collision with root package name */
    public int f7645k;

    /* renamed from: l, reason: collision with root package name */
    public int f7646l;

    /* renamed from: m, reason: collision with root package name */
    public long f7647m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f7648n;

    /* renamed from: o, reason: collision with root package name */
    public a f7649o;

    /* renamed from: p, reason: collision with root package name */
    public e f7650p;

    /* JADX WARN: Type inference failed for: r0v4, types: [W1.c, W1.d] */
    public b() {
        ?? dVar = new d(new m());
        dVar.f7651b = -9223372036854775807L;
        dVar.f7652c = new long[0];
        dVar.f7653d = new long[0];
        this.f7639e = dVar;
        this.f7641g = 1;
    }

    @Override // Q1.o
    public final void a() {
    }

    public final r c(C0439k c0439k) {
        int i5 = this.f7646l;
        r rVar = this.f7638d;
        byte[] bArr = rVar.f16706a;
        if (i5 > bArr.length) {
            rVar.E(new byte[Math.max(bArr.length * 2, i5)], 0);
        } else {
            rVar.G(0);
        }
        rVar.F(this.f7646l);
        c0439k.a(rVar.f16706a, 0, this.f7646l, false);
        return rVar;
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        if (j5 == 0) {
            this.f7641g = 1;
            this.f7642h = false;
        } else {
            this.f7641g = 3;
        }
        this.f7644j = 0;
    }

    @Override // Q1.o
    public final boolean e(p pVar) {
        r rVar = this.f7635a;
        C0439k c0439k = (C0439k) pVar;
        c0439k.i(rVar.f16706a, 0, 3, false);
        rVar.G(0);
        if (rVar.x() != 4607062) {
            return false;
        }
        c0439k.i(rVar.f16706a, 0, 2, false);
        rVar.G(0);
        if ((rVar.A() & 250) != 0) {
            return false;
        }
        c0439k.i(rVar.f16706a, 0, 4, false);
        rVar.G(0);
        int g5 = rVar.g();
        c0439k.f6624s = 0;
        c0439k.k(g5, false);
        c0439k.i(rVar.f16706a, 0, 4, false);
        rVar.G(0);
        return rVar.g() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v9, types: [W1.a, W1.d] */
    @Override // Q1.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(Q1.p r16, Q1.s r17) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W1.b.i(Q1.p, Q1.s):int");
    }

    @Override // Q1.o
    public final void m(q qVar) {
        this.f7640f = qVar;
    }
}
