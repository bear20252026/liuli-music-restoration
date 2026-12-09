package j2;

import G.C0188q;
import Q1.A;
import Q1.C0439k;
import Q1.I;
import Q1.m;
import Q1.o;
import Q1.p;
import Q1.q;
import Q1.w;
import Q1.y;
import java.io.EOFException;
import u1.K;
import u1.L;
import x1.r;

/* renamed from: j2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0849d implements o {

    /* renamed from: t, reason: collision with root package name */
    public static final C0188q f10352t = new C0188q(23);

    /* renamed from: f, reason: collision with root package name */
    public final m f10358f;

    /* renamed from: g, reason: collision with root package name */
    public q f10359g;

    /* renamed from: h, reason: collision with root package name */
    public I f10360h;

    /* renamed from: i, reason: collision with root package name */
    public I f10361i;

    /* renamed from: j, reason: collision with root package name */
    public int f10362j;

    /* renamed from: k, reason: collision with root package name */
    public L f10363k;

    /* renamed from: m, reason: collision with root package name */
    public long f10365m;

    /* renamed from: n, reason: collision with root package name */
    public long f10366n;

    /* renamed from: o, reason: collision with root package name */
    public int f10367o;

    /* renamed from: p, reason: collision with root package name */
    public f f10368p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f10369q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f10370r;

    /* renamed from: s, reason: collision with root package name */
    public long f10371s;

    /* renamed from: a, reason: collision with root package name */
    public final int f10353a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final r f10354b = new r(10);

    /* renamed from: c, reason: collision with root package name */
    public final A f10355c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final w f10356d = new w();

    /* renamed from: l, reason: collision with root package name */
    public long f10364l = -9223372036854775807L;

    /* renamed from: e, reason: collision with root package name */
    public final y f10357e = new y(0);

    /* JADX WARN: Type inference failed for: r0v2, types: [Q1.A, java.lang.Object] */
    public C0849d() {
        m mVar = new m();
        this.f10358f = mVar;
        this.f10361i = mVar;
    }

    public static long c(L l5) {
        if (l5 == null) {
            return -9223372036854775807L;
        }
        int g5 = l5.g();
        for (int i5 = 0; i5 < g5; i5++) {
            K e5 = l5.e(i5);
            if (e5 instanceof e2.o) {
                e2.o oVar = (e2.o) e5;
                if (oVar.f9273n.equals("TLEN")) {
                    return x1.y.F(Long.parseLong((String) oVar.f9287p.get(0)));
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // Q1.o
    public final void a() {
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        this.f10362j = 0;
        this.f10364l = -9223372036854775807L;
        this.f10365m = 0L;
        this.f10367o = 0;
        this.f10371s = j6;
        f fVar = this.f10368p;
        if (!(fVar instanceof C0847b) || ((C0847b) fVar).a(j6)) {
            return;
        }
        this.f10370r = true;
        this.f10361i = this.f10358f;
    }

    @Override // Q1.o
    public final boolean e(p pVar) {
        return h((C0439k) pVar, true);
    }

    public final boolean g(C0439k c0439k) {
        f fVar = this.f10368p;
        if (fVar != null) {
            long c5 = fVar.c();
            if (c5 != -1 && c0439k.j() > c5 - 4) {
                return true;
            }
        }
        try {
            return !c0439k.i(this.f10354b.f16706a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x009f, code lost:
    
        if (r19 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a1, code lost:
    
        r18.f(r4 + r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a8, code lost:
    
        r17.f10362j = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00aa, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a6, code lost:
    
        r18.f6624s = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(Q1.C0439k r18, boolean r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            if (r19 == 0) goto La
            r2 = 32768(0x8000, float:4.5918E-41)
            goto Lc
        La:
            r2 = 131072(0x20000, float:1.83671E-40)
        Lc:
            r3 = 0
            r1.f6624s = r3
            long r4 = r1.f6622q
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r5 = 0
            if (r4 != 0) goto L3f
            int r4 = r0.f10353a
            r4 = r4 & 8
            if (r4 != 0) goto L20
            r4 = r5
            goto L22
        L20:
            G.q r4 = j2.C0849d.f10352t
        L22:
            Q1.y r6 = r0.f10357e
            u1.L r4 = r6.b(r1, r4)
            r0.f10363k = r4
            if (r4 == 0) goto L31
            Q1.w r6 = r0.f10356d
            r6.b(r4)
        L31:
            long r6 = r18.j()
            int r4 = (int) r6
            if (r19 != 0) goto L3b
            r1.f(r4)
        L3b:
            r6 = r3
        L3c:
            r7 = r6
            r8 = r7
            goto L42
        L3f:
            r4 = r3
            r6 = r4
            goto L3c
        L42:
            boolean r9 = r17.g(r18)
            r10 = 1
            if (r9 == 0) goto L52
            if (r7 <= 0) goto L4c
            goto L9f
        L4c:
            java.io.EOFException r1 = new java.io.EOFException
            r1.<init>()
            throw r1
        L52:
            x1.r r9 = r0.f10354b
            r9.G(r3)
            int r9 = r9.g()
            if (r6 == 0) goto L6b
            long r11 = (long) r6
            r13 = -128000(0xfffffffffffe0c00, float:NaN)
            r13 = r13 & r9
            long r13 = (long) r13
            r15 = -128000(0xfffffffffffe0c00, double:NaN)
            long r11 = r11 & r15
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 != 0) goto L72
        L6b:
            int r11 = Q1.AbstractC0430b.h(r9)
            r12 = -1
            if (r11 != r12) goto L91
        L72:
            int r6 = r8 + 1
            if (r8 != r2) goto L80
            if (r19 == 0) goto L79
            return r3
        L79:
            java.lang.String r1 = "Searched too many bytes."
            u1.N r1 = u1.N.a(r5, r1)
            throw r1
        L80:
            if (r19 == 0) goto L8a
            r1.f6624s = r3
            int r7 = r4 + r6
            r1.k(r7, r3)
            goto L8d
        L8a:
            r1.f(r10)
        L8d:
            r7 = r3
            r8 = r6
            r6 = r7
            goto L42
        L91:
            int r7 = r7 + 1
            if (r7 != r10) goto L9c
            Q1.A r6 = r0.f10355c
            r6.a(r9)
            r6 = r9
            goto Lab
        L9c:
            r9 = 4
            if (r7 != r9) goto Lab
        L9f:
            if (r19 == 0) goto La6
            int r4 = r4 + r8
            r1.f(r4)
            goto La8
        La6:
            r1.f6624s = r3
        La8:
            r0.f10362j = r6
            return r10
        Lab:
            int r11 = r11 + (-4)
            r1.k(r11, r3)
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: j2.C0849d.h(Q1.k, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006b, code lost:
    
        if (r6 != 1231971951) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0385  */
    /* JADX WARN: Type inference failed for: r1v44, types: [Q1.t] */
    @Override // Q1.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(Q1.p r51, Q1.s r52) {
        /*
            Method dump skipped, instructions count: 1384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j2.C0849d.i(Q1.p, Q1.s):int");
    }

    @Override // Q1.o
    public final void m(q qVar) {
        this.f10359g = qVar;
        I z4 = qVar.z(0, 1);
        this.f10360h = z4;
        this.f10361i = z4;
        this.f10359g.k();
    }
}
