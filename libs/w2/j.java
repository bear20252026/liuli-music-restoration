package w2;

import D1.Q;
import Q1.I;

/* loaded from: classes.dex */
public final class j implements InterfaceC1677h {

    /* renamed from: q, reason: collision with root package name */
    public static final double[] f16304q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: a, reason: collision with root package name */
    public String f16305a;

    /* renamed from: b, reason: collision with root package name */
    public I f16306b;

    /* renamed from: c, reason: collision with root package name */
    public final C1664C f16307c;

    /* renamed from: d, reason: collision with root package name */
    public final x1.r f16308d;

    /* renamed from: e, reason: collision with root package name */
    public final Q f16309e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f16310f = new boolean[4];

    /* renamed from: g, reason: collision with root package name */
    public final C1678i f16311g;

    /* renamed from: h, reason: collision with root package name */
    public long f16312h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f16313i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f16314j;

    /* renamed from: k, reason: collision with root package name */
    public long f16315k;

    /* renamed from: l, reason: collision with root package name */
    public long f16316l;

    /* renamed from: m, reason: collision with root package name */
    public long f16317m;

    /* renamed from: n, reason: collision with root package name */
    public long f16318n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f16319o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f16320p;

    /* JADX WARN: Type inference failed for: r0v2, types: [w2.i, java.lang.Object] */
    public j(C1664C c1664c) {
        this.f16307c = c1664c;
        ?? obj = new Object();
        obj.f16303d = new byte[128];
        this.f16311g = obj;
        if (c1664c != null) {
            this.f16309e = new Q(178);
            this.f16308d = new x1.r();
        } else {
            this.f16309e = null;
            this.f16308d = null;
        }
        this.f16316l = -9223372036854775807L;
        this.f16318n = -9223372036854775807L;
    }

    @Override // w2.InterfaceC1677h
    public final void a() {
        y1.g.a(this.f16310f);
        C1678i c1678i = this.f16311g;
        c1678i.f16300a = false;
        c1678i.f16301b = 0;
        c1678i.f16302c = 0;
        Q q5 = this.f16309e;
        if (q5 != null) {
            q5.d();
        }
        this.f16312h = 0L;
        this.f16313i = false;
        this.f16316l = -9223372036854775807L;
        this.f16318n = -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ed  */
    @Override // w2.InterfaceC1677h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(x1.r r27) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.j.c(x1.r):void");
    }

    @Override // w2.InterfaceC1677h
    public final void d(boolean z4) {
        x1.c.j(this.f16306b);
        if (z4) {
            boolean z5 = this.f16319o;
            this.f16306b.b(this.f16318n, z5 ? 1 : 0, (int) (this.f16312h - this.f16317m), 0, null);
        }
    }

    @Override // w2.InterfaceC1677h
    public final void e(Q1.q qVar, C1668G c1668g) {
        c1668g.a();
        c1668g.b();
        this.f16305a = c1668g.f16220e;
        c1668g.b();
        this.f16306b = qVar.z(c1668g.f16219d, 2);
        C1664C c1664c = this.f16307c;
        if (c1664c != null) {
            c1664c.b(qVar, c1668g);
        }
    }

    @Override // w2.InterfaceC1677h
    public final void f(long j5, int i5) {
        this.f16316l = j5;
    }
}
