package S1;

import B2.C;
import B2.C0045i;
import O1.j;
import Q1.C0439k;
import Q1.o;
import Q1.p;
import Q1.q;
import n2.k;
import x1.r;
import x1.y;

/* loaded from: classes.dex */
public final class b implements o {

    /* renamed from: a, reason: collision with root package name */
    public final r f7091a;

    /* renamed from: b, reason: collision with root package name */
    public final j f7092b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7093c;

    /* renamed from: d, reason: collision with root package name */
    public final k f7094d;

    /* renamed from: e, reason: collision with root package name */
    public int f7095e;

    /* renamed from: f, reason: collision with root package name */
    public q f7096f;

    /* renamed from: g, reason: collision with root package name */
    public c f7097g;

    /* renamed from: h, reason: collision with root package name */
    public long f7098h;

    /* renamed from: i, reason: collision with root package name */
    public e[] f7099i;

    /* renamed from: j, reason: collision with root package name */
    public long f7100j;

    /* renamed from: k, reason: collision with root package name */
    public e f7101k;

    /* renamed from: l, reason: collision with root package name */
    public int f7102l;

    /* renamed from: m, reason: collision with root package name */
    public long f7103m;

    /* renamed from: n, reason: collision with root package name */
    public long f7104n;

    /* renamed from: o, reason: collision with root package name */
    public int f7105o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f7106p;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, O1.j] */
    public b(int i5, k kVar) {
        this.f7094d = kVar;
        this.f7093c = (i5 & 1) == 0;
        this.f7091a = new r(12);
        this.f7092b = new Object();
        this.f7096f = new C0045i(20);
        this.f7099i = new e[0];
        this.f7103m = -1L;
        this.f7104n = -1L;
        this.f7102l = -1;
        this.f7098h = -9223372036854775807L;
    }

    @Override // Q1.o
    public final void a() {
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        this.f7100j = -1L;
        this.f7101k = null;
        for (e eVar : this.f7099i) {
            if (eVar.f7124j == 0) {
                eVar.f7122h = 0;
            } else {
                eVar.f7122h = eVar.f7126l[y.e(eVar.f7125k, j5, true)];
            }
        }
        if (j5 != 0) {
            this.f7095e = 6;
        } else if (this.f7099i.length == 0) {
            this.f7095e = 0;
        } else {
            this.f7095e = 3;
        }
    }

    @Override // Q1.o
    public final boolean e(p pVar) {
        r rVar = this.f7091a;
        ((C0439k) pVar).i(rVar.f16706a, 0, 12, false);
        rVar.G(0);
        if (rVar.i() != 1179011410) {
            return false;
        }
        rVar.H(4);
        return rVar.i() == 541677121;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010f  */
    @Override // Q1.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(Q1.p r22, Q1.s r23) {
        /*
            Method dump skipped, instructions count: 1084
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: S1.b.i(Q1.p, Q1.s):int");
    }

    @Override // Q1.o
    public final void m(q qVar) {
        this.f7095e = 0;
        if (this.f7093c) {
            qVar = new C(qVar, this.f7094d);
        }
        this.f7096f = qVar;
        this.f7100j = -1L;
    }
}
