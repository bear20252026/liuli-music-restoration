package J1;

import C1.g;
import D1.AbstractC0120e;
import D1.G;
import D1.J;
import D1.M;
import E.v;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import u1.C1530q;
import u1.I;
import u1.K;
import u1.L;
import x1.c;
import x1.n;
import x1.y;

/* loaded from: classes.dex */
public final class b extends AbstractC0120e implements Handler.Callback {

    /* renamed from: E, reason: collision with root package name */
    public final a f3358E;

    /* renamed from: F, reason: collision with root package name */
    public final J f3359F;

    /* renamed from: G, reason: collision with root package name */
    public final Handler f3360G;
    public final Z1.a H;
    public E3.a I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f3361J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f3362K;

    /* renamed from: L, reason: collision with root package name */
    public long f3363L;

    /* renamed from: M, reason: collision with root package name */
    public L f3364M;

    /* renamed from: N, reason: collision with root package name */
    public long f3365N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v4, types: [Z1.a, C1.g] */
    public b(J j5, Looper looper) {
        super(5);
        Handler handler;
        a aVar = a.f3357a;
        this.f3359F = j5;
        if (looper == null) {
            handler = null;
        } else {
            int i5 = y.f16720a;
            handler = new Handler(looper, this);
        }
        this.f3360G = handler;
        this.f3358E = aVar;
        this.H = new g(1);
        this.f3365N = -9223372036854775807L;
    }

    @Override // D1.AbstractC0120e
    public final void A(long j5, long j6) {
        boolean z4 = true;
        while (z4) {
            if (!this.f3361J && this.f3364M == null) {
                Z1.a aVar = this.H;
                aVar.e();
                v vVar = this.f1542p;
                vVar.o();
                int z5 = z(vVar, aVar, 0);
                if (z5 == -4) {
                    if (aVar.c(4)) {
                        this.f3361J = true;
                    } else if (aVar.f1144t >= this.f1551y) {
                        aVar.f8002x = this.f3363L;
                        aVar.i();
                        E3.a aVar2 = this.I;
                        int i5 = y.f16720a;
                        L K4 = aVar2.K(aVar);
                        if (K4 != null) {
                            ArrayList arrayList = new ArrayList(K4.f15072n.length);
                            G(K4, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.f3364M = new L(H(aVar.f1144t), (K[]) arrayList.toArray(new K[0]));
                            }
                        }
                    }
                } else if (z5 == -5) {
                    C1530q c1530q = (C1530q) vVar.f1835p;
                    c1530q.getClass();
                    this.f3363L = c1530q.f15483s;
                }
            }
            L l5 = this.f3364M;
            if (l5 == null || l5.f15073o > H(j5)) {
                z4 = false;
            } else {
                L l6 = this.f3364M;
                Handler handler = this.f3360G;
                if (handler != null) {
                    handler.obtainMessage(1, l6).sendToTarget();
                } else {
                    I(l6);
                }
                this.f3364M = null;
                z4 = true;
            }
            if (this.f3361J && this.f3364M == null) {
                this.f3362K = true;
            }
        }
    }

    @Override // D1.AbstractC0120e
    public final int E(C1530q c1530q) {
        if (this.f3358E.b(c1530q)) {
            return AbstractC0120e.b(c1530q.f15463K == 0 ? 4 : 2, 0, 0, 0);
        }
        return AbstractC0120e.b(0, 0, 0, 0);
    }

    public final void G(L l5, ArrayList arrayList) {
        int i5 = 0;
        while (true) {
            K[] kArr = l5.f15072n;
            if (i5 >= kArr.length) {
                return;
            }
            C1530q b5 = kArr[i5].b();
            if (b5 != null) {
                a aVar = this.f3358E;
                if (aVar.b(b5)) {
                    E3.a a5 = aVar.a(b5);
                    byte[] f5 = kArr[i5].f();
                    f5.getClass();
                    Z1.a aVar2 = this.H;
                    aVar2.e();
                    aVar2.g(f5.length);
                    aVar2.f1142r.put(f5);
                    aVar2.i();
                    L K4 = a5.K(aVar2);
                    if (K4 != null) {
                        G(K4, arrayList);
                    }
                    i5++;
                }
            }
            arrayList.add(kArr[i5]);
            i5++;
        }
    }

    public final long H(long j5) {
        c.i(j5 != -9223372036854775807L);
        c.i(this.f3365N != -9223372036854775807L);
        return j5 - this.f3365N;
    }

    public final void I(L l5) {
        J j5 = this.f3359F;
        M m2 = j5.f1342a;
        I a5 = m2.f1374b0.a();
        int i5 = 0;
        while (true) {
            K[] kArr = l5.f15072n;
            if (i5 >= kArr.length) {
                break;
            }
            kArr[i5].c(a5);
            i5++;
        }
        m2.f1374b0 = a5.a();
        u1.J d12 = m2.d1();
        boolean equals = d12.equals(m2.f1356K);
        n nVar = m2.f1386k;
        if (!equals) {
            m2.f1356K = d12;
            nVar.c(14, new G(1, j5));
        }
        nVar.c(28, new G(2, l5));
        nVar.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        I((L) message.obj);
        return true;
    }

    @Override // D1.AbstractC0120e
    public final String m() {
        return "MetadataRenderer";
    }

    @Override // D1.AbstractC0120e
    public final boolean o() {
        return this.f3362K;
    }

    @Override // D1.AbstractC0120e
    public final boolean q() {
        return true;
    }

    @Override // D1.AbstractC0120e
    public final void r() {
        this.f3364M = null;
        this.I = null;
        this.f3365N = -9223372036854775807L;
    }

    @Override // D1.AbstractC0120e
    public final void t(long j5, boolean z4) {
        this.f3364M = null;
        this.f3361J = false;
        this.f3362K = false;
    }

    @Override // D1.AbstractC0120e
    public final void y(C1530q[] c1530qArr, long j5, long j6) {
        this.I = this.f3358E.a(c1530qArr[0]);
        L l5 = this.f3364M;
        if (l5 != null) {
            long j7 = this.f3365N;
            long j8 = l5.f15073o;
            long j9 = (j7 + j8) - j6;
            if (j8 != j9) {
                l5 = new L(j9, l5.f15072n);
            }
            this.f3364M = l5;
        }
        this.f3365N = j6;
    }
}
