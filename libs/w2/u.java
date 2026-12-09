package w2;

import Q1.I;
import Q1.K;

/* loaded from: classes.dex */
public final class u implements InterfaceC1677h {

    /* renamed from: e, reason: collision with root package name */
    public String f16463e;

    /* renamed from: f, reason: collision with root package name */
    public I f16464f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f16467i;

    /* renamed from: k, reason: collision with root package name */
    public int f16469k;

    /* renamed from: l, reason: collision with root package name */
    public int f16470l;

    /* renamed from: n, reason: collision with root package name */
    public int f16472n;

    /* renamed from: o, reason: collision with root package name */
    public int f16473o;

    /* renamed from: s, reason: collision with root package name */
    public int f16477s;

    /* renamed from: u, reason: collision with root package name */
    public boolean f16479u;

    /* renamed from: d, reason: collision with root package name */
    public int f16462d = 0;

    /* renamed from: a, reason: collision with root package name */
    public final x1.r f16459a = new x1.r(new byte[15], 2);

    /* renamed from: b, reason: collision with root package name */
    public final K f16460b = new K();

    /* renamed from: c, reason: collision with root package name */
    public final x1.r f16461c = new x1.r();

    /* renamed from: p, reason: collision with root package name */
    public final v f16474p = new Object();

    /* renamed from: q, reason: collision with root package name */
    public int f16475q = -2147483647;

    /* renamed from: r, reason: collision with root package name */
    public int f16476r = -1;

    /* renamed from: t, reason: collision with root package name */
    public long f16478t = -1;

    /* renamed from: j, reason: collision with root package name */
    public boolean f16468j = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f16471m = true;

    /* renamed from: g, reason: collision with root package name */
    public double f16465g = -9.223372036854776E18d;

    /* renamed from: h, reason: collision with root package name */
    public double f16466h = -9.223372036854776E18d;

    @Override // w2.InterfaceC1677h
    public final void a() {
        this.f16462d = 0;
        this.f16470l = 0;
        this.f16459a.D(2);
        this.f16472n = 0;
        this.f16473o = 0;
        this.f16475q = -2147483647;
        this.f16476r = -1;
        this.f16477s = 0;
        this.f16478t = -1L;
        this.f16479u = false;
        this.f16467i = false;
        this.f16471m = true;
        this.f16468j = true;
        this.f16465g = -9.223372036854776E18d;
        this.f16466h = -9.223372036854776E18d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:210:0x027d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0466 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x044d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0400  */
    @Override // w2.InterfaceC1677h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(x1.r r23) {
        /*
            Method dump skipped, instructions count: 1340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.u.c(x1.r):void");
    }

    @Override // w2.InterfaceC1677h
    public final void d(boolean z4) {
    }

    @Override // w2.InterfaceC1677h
    public final void e(Q1.q qVar, C1668G c1668g) {
        c1668g.a();
        c1668g.b();
        this.f16463e = c1668g.f16220e;
        c1668g.b();
        this.f16464f = qVar.z(c1668g.f16219d, 1);
    }

    @Override // w2.InterfaceC1677h
    public final void f(long j5, int i5) {
        this.f16469k = i5;
        if (!this.f16468j && (this.f16473o != 0 || !this.f16471m)) {
            this.f16467i = true;
        }
        if (j5 != -9223372036854775807L) {
            if (this.f16467i) {
                this.f16466h = j5;
            } else {
                this.f16465g = j5;
            }
        }
    }
}
