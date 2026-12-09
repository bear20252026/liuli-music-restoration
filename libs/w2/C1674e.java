package w2;

import Q1.I;
import Q1.K;
import java.util.Arrays;
import u1.C1529p;
import u1.C1530q;
import u1.M;

/* renamed from: w2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1674e implements InterfaceC1677h {

    /* renamed from: w, reason: collision with root package name */
    public static final byte[] f16253w = {73, 68, 51};

    /* renamed from: a, reason: collision with root package name */
    public final boolean f16254a;

    /* renamed from: d, reason: collision with root package name */
    public final String f16257d;

    /* renamed from: e, reason: collision with root package name */
    public final int f16258e;

    /* renamed from: f, reason: collision with root package name */
    public String f16259f;

    /* renamed from: g, reason: collision with root package name */
    public I f16260g;

    /* renamed from: h, reason: collision with root package name */
    public I f16261h;

    /* renamed from: l, reason: collision with root package name */
    public boolean f16265l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f16266m;

    /* renamed from: p, reason: collision with root package name */
    public int f16269p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f16270q;

    /* renamed from: s, reason: collision with root package name */
    public int f16272s;

    /* renamed from: u, reason: collision with root package name */
    public I f16274u;

    /* renamed from: v, reason: collision with root package name */
    public long f16275v;

    /* renamed from: b, reason: collision with root package name */
    public final K f16255b = new K(new byte[7], 7);

    /* renamed from: c, reason: collision with root package name */
    public final x1.r f16256c = new x1.r(Arrays.copyOf(f16253w, 10));

    /* renamed from: i, reason: collision with root package name */
    public int f16262i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f16263j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f16264k = 256;

    /* renamed from: n, reason: collision with root package name */
    public int f16267n = -1;

    /* renamed from: o, reason: collision with root package name */
    public int f16268o = -1;

    /* renamed from: r, reason: collision with root package name */
    public long f16271r = -9223372036854775807L;

    /* renamed from: t, reason: collision with root package name */
    public long f16273t = -9223372036854775807L;

    public C1674e(boolean z4, String str, int i5) {
        this.f16254a = z4;
        this.f16257d = str;
        this.f16258e = i5;
    }

    @Override // w2.InterfaceC1677h
    public final void a() {
        this.f16273t = -9223372036854775807L;
        this.f16266m = false;
        this.f16262i = 0;
        this.f16263j = 0;
        this.f16264k = 256;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0306  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    @Override // w2.InterfaceC1677h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(x1.r r21) {
        /*
            Method dump skipped, instructions count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.C1674e.c(x1.r):void");
    }

    @Override // w2.InterfaceC1677h
    public final void d(boolean z4) {
    }

    @Override // w2.InterfaceC1677h
    public final void e(Q1.q qVar, C1668G c1668g) {
        c1668g.a();
        c1668g.b();
        this.f16259f = c1668g.f16220e;
        c1668g.b();
        I z4 = qVar.z(c1668g.f16219d, 1);
        this.f16260g = z4;
        this.f16274u = z4;
        if (!this.f16254a) {
            this.f16261h = new Q1.m();
            return;
        }
        c1668g.a();
        c1668g.b();
        I z5 = qVar.z(c1668g.f16219d, 5);
        this.f16261h = z5;
        C1529p c1529p = new C1529p();
        c1668g.b();
        c1529p.f15394a = c1668g.f16220e;
        c1529p.f15406m = M.i("application/id3");
        z5.d(new C1530q(c1529p));
    }

    @Override // w2.InterfaceC1677h
    public final void f(long j5, int i5) {
        this.f16273t = j5;
    }
}
