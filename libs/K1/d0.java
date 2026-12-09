package K1;

import A1.InterfaceC0006g;
import A1.InterfaceC0007h;
import B2.C0045i;
import D1.v0;
import G.C0182k;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import u1.C1530q;

/* loaded from: classes.dex */
public final class d0 implements InterfaceC0318y, N1.h {

    /* renamed from: A, reason: collision with root package name */
    public int f4516A;

    /* renamed from: n, reason: collision with root package name */
    public final A1.o f4517n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC0006g f4518o;

    /* renamed from: p, reason: collision with root package name */
    public final A1.J f4519p;

    /* renamed from: q, reason: collision with root package name */
    public final C0045i f4520q;

    /* renamed from: r, reason: collision with root package name */
    public final C0182k f4521r;

    /* renamed from: s, reason: collision with root package name */
    public final h0 f4522s;

    /* renamed from: u, reason: collision with root package name */
    public final long f4524u;

    /* renamed from: w, reason: collision with root package name */
    public final C1530q f4526w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f4527x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f4528y;

    /* renamed from: z, reason: collision with root package name */
    public byte[] f4529z;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f4523t = new ArrayList();

    /* renamed from: v, reason: collision with root package name */
    public final N1.n f4525v = new N1.n("SingleSampleMediaPeriod");

    public d0(A1.o oVar, InterfaceC0006g interfaceC0006g, A1.J j5, C1530q c1530q, long j6, C0045i c0045i, C0182k c0182k, boolean z4) {
        this.f4517n = oVar;
        this.f4518o = interfaceC0006g;
        this.f4519p = j5;
        this.f4526w = c1530q;
        this.f4524u = j6;
        this.f4520q = c0045i;
        this.f4521r = c0182k;
        this.f4527x = z4;
        this.f4522s = new h0(new u1.h0("", c1530q));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Type inference failed for: r1v0, types: [K1.r, java.lang.Object] */
    @Override // N1.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final N1.i a(N1.k r11, java.io.IOException r12, int r13) {
        /*
            r10 = this;
            r0 = 1
            K1.c0 r11 = (K1.c0) r11
            A1.H r11 = r11.f4510b
            K1.r r1 = new K1.r
            android.net.Uri r11 = r11.f25p
            r1.<init>()
            int r11 = x1.y.f16720a
            B2.i r11 = r10.f4520q
            r11.getClass()
            boolean r11 = r12 instanceof u1.N
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r11 != 0) goto L4c
            boolean r11 = r12 instanceof java.io.FileNotFoundException
            if (r11 != 0) goto L4c
            boolean r11 = r12 instanceof A1.y
            if (r11 != 0) goto L4c
            boolean r11 = r12 instanceof N1.m
            if (r11 != 0) goto L4c
            int r11 = A1.C0011l.f65o
            r11 = r12
        L2b:
            if (r11 == 0) goto L40
            boolean r4 = r11 instanceof A1.C0011l
            if (r4 == 0) goto L3b
            r4 = r11
            A1.l r4 = (A1.C0011l) r4
            int r4 = r4.f66n
            r5 = 2008(0x7d8, float:2.814E-42)
            if (r4 != r5) goto L3b
            goto L4c
        L3b:
            java.lang.Throwable r11 = r11.getCause()
            goto L2b
        L40:
            int r11 = r13 + (-1)
            int r11 = r11 * 1000
            r4 = 5000(0x1388, float:7.006E-42)
            int r11 = java.lang.Math.min(r11, r4)
            long r4 = (long) r11
            goto L4d
        L4c:
            r4 = r2
        L4d:
            int r11 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r2 = 0
            if (r11 == 0) goto L58
            r3 = 3
            if (r13 < r3) goto L56
            goto L58
        L56:
            r13 = r2
            goto L59
        L58:
            r13 = r0
        L59:
            boolean r3 = r10.f4527x
            if (r3 == 0) goto L6b
            if (r13 == 0) goto L6b
            java.lang.String r11 = "SingleSampleMediaPeriod"
            java.lang.String r13 = "Loading failed, treating as end-of-stream."
            x1.c.y(r11, r13, r12)
            r10.f4528y = r0
            N1.i r11 = N1.n.f5955d
            goto L75
        L6b:
            if (r11 == 0) goto L73
            N1.i r11 = new N1.i
            r11.<init>(r4, r2)
            goto L75
        L73:
            N1.i r11 = N1.n.f5956e
        L75:
            int r13 = r11.f5944a
            if (r13 == 0) goto L7b
            if (r13 != r0) goto L7c
        L7b:
            r2 = r0
        L7c:
            r13 = r2 ^ 1
            G.k r0 = r10.f4521r
            r0.getClass()
            K1.w r9 = new K1.w
            r2 = 0
            long r5 = x1.y.Q(r2)
            long r2 = r10.f4524u
            long r7 = x1.y.Q(r2)
            r3 = -1
            u1.q r4 = r10.f4526w
            r2 = r9
            r2.<init>(r3, r4, r5, r7)
            r0.r(r1, r9, r12, r13)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.d0.a(N1.k, java.io.IOException, int):N1.i");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [K1.r, java.lang.Object] */
    @Override // N1.h
    public final void b(N1.k kVar, boolean z4) {
        Uri uri = ((c0) kVar).f4510b.f25p;
        ?? obj = new Object();
        this.f4520q.getClass();
        C0182k c0182k = this.f4521r;
        c0182k.getClass();
        c0182k.p(obj, new C0316w(-1, null, x1.y.Q(0L), x1.y.Q(this.f4524u)));
    }

    @Override // K1.Y
    public final boolean c() {
        return this.f4525v.a();
    }

    @Override // K1.InterfaceC0318y
    public final void d(InterfaceC0317x interfaceC0317x, long j5) {
        interfaceC0317x.a(this);
    }

    @Override // K1.InterfaceC0318y
    public final long e(M1.r[] rVarArr, boolean[] zArr, X[] xArr, boolean[] zArr2, long j5) {
        for (int i5 = 0; i5 < rVarArr.length; i5++) {
            X x4 = xArr[i5];
            ArrayList arrayList = this.f4523t;
            if (x4 != null && (rVarArr[i5] == null || !zArr[i5])) {
                arrayList.remove(x4);
                xArr[i5] = null;
            }
            if (xArr[i5] == null && rVarArr[i5] != null) {
                b0 b0Var = new b0(this);
                arrayList.add(b0Var);
                xArr[i5] = b0Var;
                zArr2[i5] = true;
            }
        }
        return j5;
    }

    @Override // K1.Y
    public final long f() {
        return (this.f4528y || this.f4525v.a()) ? Long.MIN_VALUE : 0L;
    }

    @Override // K1.InterfaceC0318y
    public final long g() {
        return -9223372036854775807L;
    }

    @Override // K1.Y
    public final boolean h(D1.X x4) {
        if (!this.f4528y) {
            N1.n nVar = this.f4525v;
            if (!nVar.a() && nVar.f5959c == null) {
                InterfaceC0007h l5 = this.f4518o.l();
                A1.J j5 = this.f4519p;
                if (j5 != null) {
                    l5.c(j5);
                }
                A1.o oVar = this.f4517n;
                c0 c0Var = new c0(oVar, l5);
                this.f4520q.getClass();
                Looper myLooper = Looper.myLooper();
                x1.c.j(myLooper);
                nVar.f5959c = null;
                N1.j jVar = new N1.j(nVar, myLooper, c0Var, this, 3, SystemClock.elapsedRealtime());
                x1.c.i(nVar.f5958b == null);
                nVar.f5958b = jVar;
                jVar.f5949q = null;
                nVar.f5957a.execute(jVar);
                r rVar = new r(oVar);
                C0182k c0182k = this.f4521r;
                c0182k.getClass();
                c0182k.s(rVar, new C0316w(-1, this.f4526w, x1.y.Q(0L), x1.y.Q(this.f4524u)));
                return true;
            }
        }
        return false;
    }

    @Override // K1.InterfaceC0318y
    public final h0 i() {
        return this.f4522s;
    }

    @Override // K1.InterfaceC0318y
    public final long j(long j5, v0 v0Var) {
        return j5;
    }

    @Override // K1.Y
    public final long l() {
        return this.f4528y ? Long.MIN_VALUE : 0L;
    }

    @Override // K1.InterfaceC0318y
    public final void m() {
    }

    @Override // K1.InterfaceC0318y
    public final long n(long j5) {
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.f4523t;
            if (i5 >= arrayList.size()) {
                return j5;
            }
            b0 b0Var = (b0) arrayList.get(i5);
            if (b0Var.f4499n == 2) {
                b0Var.f4499n = 1;
            }
            i5++;
        }
    }

    @Override // K1.InterfaceC0318y
    public final void o(long j5) {
    }

    @Override // K1.Y
    public final void p(long j5) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [K1.r, java.lang.Object] */
    @Override // N1.h
    public final void q(N1.k kVar) {
        c0 c0Var = (c0) kVar;
        this.f4516A = (int) c0Var.f4510b.f24o;
        byte[] bArr = c0Var.f4511c;
        bArr.getClass();
        this.f4529z = bArr;
        this.f4528y = true;
        Uri uri = c0Var.f4510b.f25p;
        ?? obj = new Object();
        this.f4520q.getClass();
        C0182k c0182k = this.f4521r;
        c0182k.getClass();
        c0182k.q(obj, new C0316w(-1, this.f4526w, x1.y.Q(0L), x1.y.Q(this.f4524u)));
    }
}
