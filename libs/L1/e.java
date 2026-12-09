package L1;

import A2.C0032v;
import C1.g;
import D1.AbstractC0120e;
import D1.G;
import D1.H;
import D1.J;
import E.v;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import c3.AbstractC0582K;
import c3.f0;
import d.F;
import java.util.Objects;
import n2.AbstractC1155j;
import n2.C1154i;
import n2.InterfaceC1150e;
import u1.C1530q;
import u1.M;
import w1.C1659c;
import x1.y;

/* loaded from: classes.dex */
public final class e extends AbstractC0120e implements Handler.Callback {

    /* renamed from: E, reason: collision with root package name */
    public final F f4876E;

    /* renamed from: F, reason: collision with root package name */
    public final g f4877F;

    /* renamed from: G, reason: collision with root package name */
    public a f4878G;
    public final d H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f4879J;

    /* renamed from: K, reason: collision with root package name */
    public InterfaceC1150e f4880K;

    /* renamed from: L, reason: collision with root package name */
    public C1154i f4881L;

    /* renamed from: M, reason: collision with root package name */
    public AbstractC1155j f4882M;

    /* renamed from: N, reason: collision with root package name */
    public AbstractC1155j f4883N;

    /* renamed from: O, reason: collision with root package name */
    public int f4884O;

    /* renamed from: P, reason: collision with root package name */
    public final Handler f4885P;

    /* renamed from: Q, reason: collision with root package name */
    public final J f4886Q;

    /* renamed from: R, reason: collision with root package name */
    public final v f4887R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f4888S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f4889T;

    /* renamed from: U, reason: collision with root package name */
    public C1530q f4890U;

    /* renamed from: V, reason: collision with root package name */
    public long f4891V;

    /* renamed from: W, reason: collision with root package name */
    public long f4892W;

    /* renamed from: X, reason: collision with root package name */
    public long f4893X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(J j5, Looper looper) {
        super(3);
        Handler handler;
        C0032v c0032v = d.f4875c;
        this.f4886Q = j5;
        if (looper == null) {
            handler = null;
        } else {
            int i5 = y.f16720a;
            handler = new Handler(looper, this);
        }
        this.f4885P = handler;
        this.H = c0032v;
        this.f4876E = new F(15);
        this.f4877F = new g(1);
        this.f4887R = new v(9, false);
        this.f4893X = -9223372036854775807L;
        this.f4891V = -9223372036854775807L;
        this.f4892W = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x023a A[EXC_TOP_SPLITTER, LOOP:2: B:100:0x023a->B:122:0x02a8, LOOP_START, PHI: r15
      0x023a: PHI (r15v2 E.v) = (r15v1 E.v), (r15v3 E.v) binds: [B:99:0x0236, B:122:0x02a8] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e7  */
    @Override // D1.AbstractC0120e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A(long r19, long r21) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L1.e.A(long, long):void");
    }

    @Override // D1.AbstractC0120e
    public final int E(C1530q c1530q) {
        if (!Objects.equals(c1530q.f15478n, "application/x-media3-cues")) {
            C0032v c0032v = (C0032v) this.H;
            c0032v.getClass();
            if (!((F) c0032v.f311n).f(c1530q)) {
                String str = c1530q.f15478n;
                if (!Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                    return M.g(str) ? AbstractC0120e.b(1, 0, 0, 0) : AbstractC0120e.b(0, 0, 0, 0);
                }
            }
        }
        return AbstractC0120e.b(c1530q.f15463K == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void G() {
        x1.c.h("Legacy decoding is disabled, can't handle " + this.f4890U.f15478n + " samples (expected application/x-media3-cues).", Objects.equals(this.f4890U.f15478n, "application/cea-608") || Objects.equals(this.f4890U.f15478n, "application/x-mp4-cea-608") || Objects.equals(this.f4890U.f15478n, "application/cea-708"));
    }

    public final long H() {
        if (this.f4884O == -1) {
            return Long.MAX_VALUE;
        }
        this.f4882M.getClass();
        if (this.f4884O >= this.f4882M.w()) {
            return Long.MAX_VALUE;
        }
        return this.f4882M.m(this.f4884O);
    }

    public final long I(long j5) {
        x1.c.i(j5 != -9223372036854775807L);
        x1.c.i(this.f4891V != -9223372036854775807L);
        return j5 - this.f4891V;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        if (r3.equals("application/cea-608") == false) goto L6;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x003d. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J() {
        /*
            r7 = this;
            r0 = 1
            r7.I = r0
            u1.q r1 = r7.f4890U
            r1.getClass()
            L1.d r2 = r7.H
            A2.v r2 = (A2.C0032v) r2
            r2.getClass()
            java.lang.String r3 = r1.f15478n
            if (r3 == 0) goto L4f
            int r4 = r1.f15461G
            r5 = -1
            int r6 = r3.hashCode()
            switch(r6) {
                case 930165504: goto L33;
                case 1566015601: goto L2a;
                case 1566016562: goto L1f;
                default: goto L1d;
            }
        L1d:
            r0 = r5
            goto L3d
        L1f:
            java.lang.String r0 = "application/cea-708"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L28
            goto L1d
        L28:
            r0 = 2
            goto L3d
        L2a:
            java.lang.String r6 = "application/cea-608"
            boolean r6 = r3.equals(r6)
            if (r6 != 0) goto L3d
            goto L1d
        L33:
            java.lang.String r0 = "application/x-mp4-cea-608"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L3c
            goto L1d
        L3c:
            r0 = 0
        L3d:
            switch(r0) {
                case 0: goto L49;
                case 1: goto L49;
                case 2: goto L41;
                default: goto L40;
            }
        L40:
            goto L4f
        L41:
            o2.f r0 = new o2.f
            java.util.List r1 = r1.f15481q
            r0.<init>(r4, r1)
            goto L70
        L49:
            o2.c r0 = new o2.c
            r0.<init>(r3, r4)
            goto L70
        L4f:
            java.lang.Object r0 = r2.f311n
            d.F r0 = (d.F) r0
            boolean r2 = r0.f(r1)
            if (r2 == 0) goto L78
            n2.m r0 = r0.g(r1)
            H1.b r1 = new H1.b
            java.lang.Class r2 = r0.getClass()
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r3 = "Decoder"
            r2.concat(r3)
            r1.<init>(r0)
            r0 = r1
        L70:
            r7.f4880K = r0
            long r1 = r7.f1551y
            r0.c(r1)
            return
        L78:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Attempted to create decoder for unsupported MIME type: "
            java.lang.String r1 = f1.AbstractC0703a.h(r1, r3)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: L1.e.J():void");
    }

    public final void K(C1659c c1659c) {
        AbstractC0582K abstractC0582K = c1659c.f16161a;
        J j5 = this.f4886Q;
        j5.f1342a.f1386k.f(27, new H(0, abstractC0582K));
        D1.M m2 = j5.f1342a;
        m2.f1367V = c1659c;
        m2.f1386k.f(27, new G(0, c1659c));
    }

    public final void L() {
        this.f4881L = null;
        this.f4884O = -1;
        AbstractC1155j abstractC1155j = this.f4882M;
        if (abstractC1155j != null) {
            abstractC1155j.f();
            this.f4882M = null;
        }
        AbstractC1155j abstractC1155j2 = this.f4883N;
        if (abstractC1155j2 != null) {
            abstractC1155j2.f();
            this.f4883N = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        K((C1659c) message.obj);
        return true;
    }

    @Override // D1.AbstractC0120e
    public final String m() {
        return "TextRenderer";
    }

    @Override // D1.AbstractC0120e
    public final boolean o() {
        return this.f4889T;
    }

    @Override // D1.AbstractC0120e
    public final boolean q() {
        return true;
    }

    @Override // D1.AbstractC0120e
    public final void r() {
        this.f4890U = null;
        this.f4893X = -9223372036854775807L;
        C1659c c1659c = new C1659c(I(this.f4892W), f0.f8859r);
        Handler handler = this.f4885P;
        if (handler != null) {
            handler.obtainMessage(1, c1659c).sendToTarget();
        } else {
            K(c1659c);
        }
        this.f4891V = -9223372036854775807L;
        this.f4892W = -9223372036854775807L;
        if (this.f4880K != null) {
            L();
            InterfaceC1150e interfaceC1150e = this.f4880K;
            interfaceC1150e.getClass();
            interfaceC1150e.a();
            this.f4880K = null;
            this.f4879J = 0;
        }
    }

    @Override // D1.AbstractC0120e
    public final void t(long j5, boolean z4) {
        this.f4892W = j5;
        a aVar = this.f4878G;
        if (aVar != null) {
            aVar.clear();
        }
        C1659c c1659c = new C1659c(I(this.f4892W), f0.f8859r);
        Handler handler = this.f4885P;
        if (handler != null) {
            handler.obtainMessage(1, c1659c).sendToTarget();
        } else {
            K(c1659c);
        }
        this.f4888S = false;
        this.f4889T = false;
        this.f4893X = -9223372036854775807L;
        C1530q c1530q = this.f4890U;
        if (c1530q == null || Objects.equals(c1530q.f15478n, "application/x-media3-cues")) {
            return;
        }
        if (this.f4879J == 0) {
            L();
            InterfaceC1150e interfaceC1150e = this.f4880K;
            interfaceC1150e.getClass();
            interfaceC1150e.flush();
            interfaceC1150e.c(this.f1551y);
            return;
        }
        L();
        InterfaceC1150e interfaceC1150e2 = this.f4880K;
        interfaceC1150e2.getClass();
        interfaceC1150e2.a();
        this.f4880K = null;
        this.f4879J = 0;
        J();
    }

    @Override // D1.AbstractC0120e
    public final void y(C1530q[] c1530qArr, long j5, long j6) {
        this.f4891V = j6;
        C1530q c1530q = c1530qArr[0];
        this.f4890U = c1530q;
        if (Objects.equals(c1530q.f15478n, "application/x-media3-cues")) {
            this.f4878G = this.f4890U.H == 1 ? new b() : new c(0);
            return;
        }
        G();
        if (this.f4880K != null) {
            this.f4879J = 1;
        } else {
            J();
        }
    }
}
