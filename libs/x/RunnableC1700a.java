package x;

import N.z0;
import android.view.Choreographer;
import android.view.View;

/* renamed from: x.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1700a implements InterfaceC1697S, z0, Runnable, Choreographer.FrameCallback {

    /* renamed from: t, reason: collision with root package name */
    public static long f16575t;

    /* renamed from: n, reason: collision with root package name */
    public final View f16576n;

    /* renamed from: p, reason: collision with root package name */
    public boolean f16578p;

    /* renamed from: r, reason: collision with root package name */
    public boolean f16580r;

    /* renamed from: s, reason: collision with root package name */
    public long f16581s;

    /* renamed from: o, reason: collision with root package name */
    public final P.d f16577o = new P.d(new C1696Q[16]);

    /* renamed from: q, reason: collision with root package name */
    public final Choreographer f16579q = Choreographer.getInstance();

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0032, code lost:
    
        if (r5 >= 30.0f) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RunnableC1700a(android.view.View r5) {
        /*
            r4 = this;
            r4.<init>()
            r4.f16576n = r5
            P.d r0 = new P.d
            r1 = 16
            x.Q[] r1 = new x.C1696Q[r1]
            r0.<init>(r1)
            r4.f16577o = r0
            android.view.Choreographer r0 = android.view.Choreographer.getInstance()
            r4.f16579q = r0
            long r0 = x.RunnableC1700a.f16575t
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L3f
            android.view.Display r0 = r5.getDisplay()
            boolean r5 = r5.isInEditMode()
            if (r5 != 0) goto L35
            if (r0 == 0) goto L35
            float r5 = r0.getRefreshRate()
            r0 = 1106247680(0x41f00000, float:30.0)
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto L35
            goto L37
        L35:
            r5 = 1114636288(0x42700000, float:60.0)
        L37:
            r0 = 1000000000(0x3b9aca00, float:0.0047237873)
            float r0 = (float) r0
            float r0 = r0 / r5
            long r0 = (long) r0
            x.RunnableC1700a.f16575t = r0
        L3f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x.RunnableC1700a.<init>(android.view.View):void");
    }

    @Override // N.z0
    public final void a() {
        this.f16580r = true;
    }

    @Override // N.z0
    public final void b() {
    }

    @Override // N.z0
    public final void d() {
        this.f16580r = false;
        this.f16576n.removeCallbacks(this);
        this.f16579q.removeFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j5) {
        if (this.f16580r) {
            this.f16581s = j5;
            this.f16576n.post(this);
        }
    }

    @Override // x.InterfaceC1697S
    public final void e(C1696Q c1696q) {
        this.f16577o.b(c1696q);
        if (this.f16578p) {
            return;
        }
        this.f16578p = true;
        this.f16576n.post(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [Q1.s, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        P.d dVar = this.f16577o;
        if (dVar.k() || !this.f16578p || !this.f16580r || this.f16576n.getWindowVisibility() != 0) {
            this.f16578p = false;
            return;
        }
        long j5 = this.f16581s + f16575t;
        ?? obj = new Object();
        obj.f6637a = j5;
        boolean z4 = false;
        while (dVar.l() && !z4) {
            if (obj.a() <= 0 || ((C1696Q) dVar.f6365n[0]).b(obj)) {
                z4 = true;
            } else {
                dVar.n(0);
            }
        }
        if (z4) {
            this.f16579q.postFrameCallback(this);
        } else {
            this.f16578p = false;
        }
    }
}
