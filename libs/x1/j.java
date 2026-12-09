package x1;

import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import j3.C0853D;
import java.util.Iterator;
import u1.C1527n;
import z2.C1873a0;
import z2.C1879c0;
import z2.V;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements Handler.Callback {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f16682n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f16683o;

    public /* synthetic */ j(int i5, Object obj) {
        this.f16682n = i5;
        this.f16683o = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f16682n) {
            case 0:
                n nVar = (n) this.f16683o;
                Iterator it = nVar.f16691d.iterator();
                while (it.hasNext()) {
                    m mVar = (m) it.next();
                    if (!mVar.f16687d && mVar.f16686c) {
                        C1527n d5 = mVar.f16685b.d();
                        mVar.f16685b = new c4.e();
                        mVar.f16686c = false;
                        nVar.f16690c.k(mVar.f16684a, d5);
                    }
                    if (nVar.f16689b.f16715a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 1:
                C0853D c0853d = (C0853D) this.f16683o;
                c0853d.getClass();
                if (message.what == 1) {
                    try {
                        V v4 = (V) c0853d.f10394o;
                        v4.f17934w.q0(v4.f17914c);
                    } catch (RemoteException unused) {
                        c.x("MCImplBase", "Error in sending flushCommandQueue");
                    }
                }
                return true;
            default:
                C1873a0 c1873a0 = (C1873a0) this.f16683o;
                c1873a0.getClass();
                if (message.what == 1) {
                    C1879c0 c1879c0 = c1873a0.f17978e;
                    c1879c0.T0(false, c1879c0.f18022l);
                }
                return true;
        }
    }
}
