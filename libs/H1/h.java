package H1;

import A2.C0032v;
import D1.AbstractC0120e;
import E.v;
import G.C0188q;
import android.graphics.Bitmap;
import android.os.Trace;
import java.util.ArrayDeque;
import u1.C1530q;

/* loaded from: classes.dex */
public final class h extends AbstractC0120e {

    /* renamed from: E, reason: collision with root package name */
    public final c f3005E;

    /* renamed from: F, reason: collision with root package name */
    public final C1.g f3006F;

    /* renamed from: G, reason: collision with root package name */
    public final ArrayDeque f3007G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public f f3008J;

    /* renamed from: K, reason: collision with root package name */
    public long f3009K;

    /* renamed from: L, reason: collision with root package name */
    public long f3010L;

    /* renamed from: M, reason: collision with root package name */
    public int f3011M;

    /* renamed from: N, reason: collision with root package name */
    public int f3012N;

    /* renamed from: O, reason: collision with root package name */
    public C1530q f3013O;

    /* renamed from: P, reason: collision with root package name */
    public b f3014P;

    /* renamed from: Q, reason: collision with root package name */
    public C1.g f3015Q;

    /* renamed from: R, reason: collision with root package name */
    public e f3016R;

    /* renamed from: S, reason: collision with root package name */
    public Bitmap f3017S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f3018T;

    /* renamed from: U, reason: collision with root package name */
    public g f3019U;

    /* renamed from: V, reason: collision with root package name */
    public g f3020V;

    /* renamed from: W, reason: collision with root package name */
    public int f3021W;

    public h(C0032v c0032v) {
        super(4);
        this.f3005E = c0032v;
        this.f3016R = e.f2998a;
        this.f3006F = new C1.g(0);
        this.f3008J = f.f2999c;
        this.f3007G = new ArrayDeque();
        this.f3010L = -9223372036854775807L;
        this.f3009K = -9223372036854775807L;
        this.f3011M = 0;
        this.f3012N = 1;
    }

    @Override // D1.AbstractC0120e
    public final void A(long j5, long j6) {
        if (this.I) {
            return;
        }
        if (this.f3013O == null) {
            v vVar = this.f1542p;
            vVar.o();
            C1.g gVar = this.f3006F;
            gVar.e();
            int z4 = z(vVar, gVar, 2);
            if (z4 != -5) {
                if (z4 == -4) {
                    x1.c.i(gVar.c(4));
                    this.H = true;
                    this.I = true;
                    return;
                }
                return;
            }
            C1530q c1530q = (C1530q) vVar.f1835p;
            x1.c.j(c1530q);
            this.f3013O = c1530q;
            I();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            do {
            } while (G(j5));
            do {
            } while (H(j5));
            Trace.endSection();
        } catch (d e5) {
            throw e(e5, null, false, 4003);
        }
    }

    @Override // D1.AbstractC0120e
    public final int E(C1530q c1530q) {
        return ((C0032v) this.f3005E).F(c1530q);
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0141, code lost:
    
        if (r14.f3002a == ((r0.f15462J * r1.I) - 1)) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean G(long r13) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H1.h.G(long):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0104, code lost:
    
        if (r2 == false) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a4  */
    /* JADX WARN: Type inference failed for: r3v5, types: [H1.g, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean H(long r13) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H1.h.H(long):boolean");
    }

    public final void I() {
        C1530q c1530q = this.f3013O;
        C0032v c0032v = (C0032v) this.f3005E;
        int F4 = c0032v.F(c1530q);
        if (F4 != AbstractC0120e.b(4, 0, 0, 0) && F4 != AbstractC0120e.b(3, 0, 0, 0)) {
            throw e(new Exception("Provided decoder factory can't create decoder for format."), this.f3013O, false, 4005);
        }
        b bVar = this.f3014P;
        if (bVar != null) {
            bVar.a();
        }
        this.f3014P = new b((C0188q) c0032v.f311n);
    }

    public final void J() {
        this.f3015Q = null;
        this.f3011M = 0;
        this.f3010L = -9223372036854775807L;
        b bVar = this.f3014P;
        if (bVar != null) {
            bVar.a();
            this.f3014P = null;
        }
    }

    @Override // D1.AbstractC0120e, D1.p0
    public final void a(int i5, Object obj) {
        if (i5 != 15) {
            return;
        }
        e eVar = obj instanceof e ? (e) obj : null;
        if (eVar == null) {
            eVar = e.f2998a;
        }
        this.f3016R = eVar;
    }

    @Override // D1.AbstractC0120e
    public final String m() {
        return "ImageRenderer";
    }

    @Override // D1.AbstractC0120e
    public final boolean o() {
        return this.I;
    }

    @Override // D1.AbstractC0120e
    public final boolean q() {
        int i5 = this.f3012N;
        return i5 == 3 || (i5 == 0 && this.f3018T);
    }

    @Override // D1.AbstractC0120e
    public final void r() {
        this.f3013O = null;
        this.f3008J = f.f2999c;
        this.f3007G.clear();
        J();
        this.f3016R.getClass();
    }

    @Override // D1.AbstractC0120e
    public final void s(boolean z4, boolean z5) {
        this.f3012N = z5 ? 1 : 0;
    }

    @Override // D1.AbstractC0120e
    public final void t(long j5, boolean z4) {
        this.f3012N = Math.min(this.f3012N, 1);
        this.I = false;
        this.H = false;
        this.f3017S = null;
        this.f3019U = null;
        this.f3020V = null;
        this.f3018T = false;
        this.f3015Q = null;
        b bVar = this.f3014P;
        if (bVar != null) {
            bVar.flush();
        }
        this.f3007G.clear();
    }

    @Override // D1.AbstractC0120e
    public final void u() {
        J();
    }

    @Override // D1.AbstractC0120e
    public final void v() {
        J();
        this.f3012N = Math.min(this.f3012N, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r7) goto L14;
     */
    @Override // D1.AbstractC0120e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y(u1.C1530q[] r6, long r7, long r9) {
        /*
            r5 = this;
            H1.f r6 = r5.f3008J
            long r6 = r6.f3001b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 == 0) goto L31
            java.util.ArrayDeque r6 = r5.f3007G
            boolean r7 = r6.isEmpty()
            if (r7 == 0) goto L26
            long r7 = r5.f3010L
            int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r2 == 0) goto L31
            long r2 = r5.f3009K
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 == 0) goto L26
            int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r7 < 0) goto L26
            goto L31
        L26:
            H1.f r7 = new H1.f
            long r0 = r5.f3010L
            r7.<init>(r0, r9)
            r6.add(r7)
            goto L38
        L31:
            H1.f r6 = new H1.f
            r6.<init>(r0, r9)
            r5.f3008J = r6
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H1.h.y(u1.q[], long, long):void");
    }
}
