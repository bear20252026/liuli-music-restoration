package w2;

import Q1.C0429a;
import Q1.I;
import java.util.concurrent.atomic.AtomicInteger;
import u1.C1529p;
import u1.C1530q;
import u1.M;

/* renamed from: w2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1675f implements InterfaceC1677h {

    /* renamed from: a, reason: collision with root package name */
    public final x1.r f16276a;

    /* renamed from: c, reason: collision with root package name */
    public final String f16278c;

    /* renamed from: d, reason: collision with root package name */
    public final int f16279d;

    /* renamed from: e, reason: collision with root package name */
    public String f16280e;

    /* renamed from: f, reason: collision with root package name */
    public I f16281f;

    /* renamed from: h, reason: collision with root package name */
    public int f16283h;

    /* renamed from: i, reason: collision with root package name */
    public int f16284i;

    /* renamed from: j, reason: collision with root package name */
    public long f16285j;

    /* renamed from: k, reason: collision with root package name */
    public C1530q f16286k;

    /* renamed from: l, reason: collision with root package name */
    public int f16287l;

    /* renamed from: m, reason: collision with root package name */
    public int f16288m;

    /* renamed from: g, reason: collision with root package name */
    public int f16282g = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f16291p = -9223372036854775807L;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f16277b = new AtomicInteger();

    /* renamed from: n, reason: collision with root package name */
    public int f16289n = -1;

    /* renamed from: o, reason: collision with root package name */
    public int f16290o = -1;

    public C1675f(int i5, int i6, String str) {
        this.f16276a = new x1.r(new byte[i6]);
        this.f16278c = str;
        this.f16279d = i5;
    }

    @Override // w2.InterfaceC1677h
    public final void a() {
        this.f16282g = 0;
        this.f16283h = 0;
        this.f16284i = 0;
        this.f16291p = -9223372036854775807L;
        this.f16277b.set(0);
    }

    public final boolean b(x1.r rVar, byte[] bArr, int i5) {
        int min = Math.min(rVar.a(), i5 - this.f16283h);
        rVar.e(bArr, this.f16283h, min);
        int i6 = this.f16283h + min;
        this.f16283h = i6;
        return i6 == i5;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002d. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04a7  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r15v0, types: [Q1.I] */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [int] */
    /* JADX WARN: Type inference failed for: r18v3 */
    @Override // w2.InterfaceC1677h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(x1.r r38) {
        /*
            Method dump skipped, instructions count: 1410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.C1675f.c(x1.r):void");
    }

    @Override // w2.InterfaceC1677h
    public final void d(boolean z4) {
    }

    @Override // w2.InterfaceC1677h
    public final void e(Q1.q qVar, C1668G c1668g) {
        c1668g.a();
        c1668g.b();
        this.f16280e = c1668g.f16220e;
        c1668g.b();
        this.f16281f = qVar.z(c1668g.f16219d, 1);
    }

    @Override // w2.InterfaceC1677h
    public final void f(long j5, int i5) {
        this.f16291p = j5;
    }

    public final void g(C0429a c0429a) {
        int i5;
        int i6 = c0429a.f6548b;
        if (i6 == -2147483647 || (i5 = c0429a.f6549c) == -1) {
            return;
        }
        C1530q c1530q = this.f16286k;
        String str = c0429a.f6547a;
        if (c1530q != null && i5 == c1530q.f15456B && i6 == c1530q.f15457C && x1.y.a(str, c1530q.f15478n)) {
            return;
        }
        C1530q c1530q2 = this.f16286k;
        C1529p c1529p = c1530q2 == null ? new C1529p() : c1530q2.a();
        c1529p.f15394a = this.f16280e;
        c1529p.f15406m = M.i(str);
        c1529p.f15386A = i5;
        c1529p.f15387B = i6;
        c1529p.f15397d = this.f16278c;
        c1529p.f15399f = this.f16279d;
        C1530q c1530q3 = new C1530q(c1529p);
        this.f16286k = c1530q3;
        this.f16281f.d(c1530q3);
    }
}
