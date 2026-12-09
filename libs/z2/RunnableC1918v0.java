package z2;

import android.os.RemoteException;
import c3.AbstractC0582K;
import h1.C0792h;

/* renamed from: z2.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1918v0 implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f18266n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B0 f18267o;

    public /* synthetic */ RunnableC1918v0(B0 b02, int i5) {
        this.f18266n = i5;
        this.f18267o = b02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18266n) {
            case 0:
                B0 b02 = this.f18267o;
                C1926z0 c1926z0 = b02.f17761u;
                if (c1926z0 != null) {
                    b02.f17759s.c0(c1926z0);
                    return;
                }
                return;
            case 1:
                B0 b03 = this.f18267o;
                C0792h c0792h = b03.f17762v;
                if (c0792h != null) {
                    ((O0) c0792h.f9926o).f(b03.f17751k, false);
                    return;
                }
                return;
            case 2:
                B0 b04 = this.f18267o;
                synchronized (b04.f17741a) {
                    try {
                        if (b04.f17764x) {
                            return;
                        }
                        final y1 V0 = b04.f17759s.V0();
                        if (!b04.f17743c.hasMessages(1) && k1.e(V0, b04.f17758r.f18175c)) {
                            D2.a aVar = b04.f17747g.f18080e;
                            AbstractC0582K t4 = aVar.t();
                            for (int i5 = 0; i5 < t4.size(); i5++) {
                                final C1912s0 c1912s0 = (C1912s0) t4.get(i5);
                                final boolean B4 = aVar.B(c1912s0, 16);
                                final boolean B5 = aVar.B(c1912s0, 17);
                                b04.b(c1912s0, new A0() { // from class: z2.w0
                                    @Override // z2.A0
                                    public final void a(InterfaceC1910r0 interfaceC1910r0, int i6) {
                                        int i7 = c1912s0.f18232c;
                                        interfaceC1910r0.f(i6, y1.this, B4, B5, i7);
                                    }
                                });
                            }
                            try {
                                b04.f17748h.f17854i.f(0, V0, true, true, 0);
                            } catch (RemoteException e5) {
                                x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
                            }
                        }
                        b04.t();
                        return;
                    } finally {
                    }
                }
            default:
                this.f18267o.t();
                return;
        }
    }
}
