package w2;

import D1.Q;
import Q1.I;

/* loaded from: classes.dex */
public final class p implements InterfaceC1677h {

    /* renamed from: a, reason: collision with root package name */
    public final C1664C f16382a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f16383b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f16384c;

    /* renamed from: g, reason: collision with root package name */
    public long f16388g;

    /* renamed from: i, reason: collision with root package name */
    public String f16390i;

    /* renamed from: j, reason: collision with root package name */
    public I f16391j;

    /* renamed from: k, reason: collision with root package name */
    public o f16392k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f16393l;

    /* renamed from: n, reason: collision with root package name */
    public boolean f16395n;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f16389h = new boolean[3];

    /* renamed from: d, reason: collision with root package name */
    public final Q f16385d = new Q(7);

    /* renamed from: e, reason: collision with root package name */
    public final Q f16386e = new Q(8);

    /* renamed from: f, reason: collision with root package name */
    public final Q f16387f = new Q(6);

    /* renamed from: m, reason: collision with root package name */
    public long f16394m = -9223372036854775807L;

    /* renamed from: o, reason: collision with root package name */
    public final x1.r f16396o = new x1.r();

    public p(C1664C c1664c, boolean z4, boolean z5) {
        this.f16382a = c1664c;
        this.f16383b = z4;
        this.f16384c = z5;
    }

    @Override // w2.InterfaceC1677h
    public final void a() {
        this.f16388g = 0L;
        this.f16395n = false;
        this.f16394m = -9223372036854775807L;
        y1.g.a(this.f16389h);
        this.f16385d.d();
        this.f16386e.d();
        this.f16387f.d();
        o oVar = this.f16392k;
        if (oVar != null) {
            oVar.f16373k = false;
            oVar.f16377o = false;
            n nVar = oVar.f16376n;
            nVar.f16348b = false;
            nVar.f16347a = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(byte[] r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.p.b(byte[], int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0238, code lost:
    
        if (r5.f16360n != r6.f16360n) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0249, code lost:
    
        if (r5.f16362p != r6.f16362p) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0257, code lost:
    
        if (r5.f16358l != r6.f16358l) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x02cf, code lost:
    
        if (r5 != 1) goto L107;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0275  */
    @Override // w2.InterfaceC1677h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(x1.r r31) {
        /*
            Method dump skipped, instructions count: 766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.p.c(x1.r):void");
    }

    @Override // w2.InterfaceC1677h
    public final void d(boolean z4) {
        x1.c.j(this.f16391j);
        int i5 = x1.y.f16720a;
        if (z4) {
            o oVar = this.f16392k;
            long j5 = this.f16388g;
            oVar.a();
            oVar.f16372j = j5;
            long j6 = oVar.f16379q;
            if (j6 != -9223372036854775807L) {
                boolean z5 = oVar.f16380r;
                oVar.f16363a.b(j6, z5 ? 1 : 0, (int) (j5 - oVar.f16378p), 0, null);
            }
            oVar.f16377o = false;
        }
    }

    @Override // w2.InterfaceC1677h
    public final void e(Q1.q qVar, C1668G c1668g) {
        c1668g.a();
        c1668g.b();
        this.f16390i = c1668g.f16220e;
        c1668g.b();
        I z4 = qVar.z(c1668g.f16219d, 2);
        this.f16391j = z4;
        this.f16392k = new o(z4, this.f16383b, this.f16384c);
        this.f16382a.b(qVar, c1668g);
    }

    @Override // w2.InterfaceC1677h
    public final void f(long j5, int i5) {
        this.f16394m = j5;
        this.f16395n |= (i5 & 2) != 0;
    }
}
