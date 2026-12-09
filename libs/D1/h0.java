package D1;

import android.content.Intent;
import android.content.IntentSender;
import android.os.RemoteException;
import android.util.Pair;
import g.C0716d;
import g.InterfaceC0714b;
import java.io.Serializable;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import v.AbstractC1557c;
import z2.InterfaceC1906p;
import z2.z1;

/* loaded from: classes.dex */
public final /* synthetic */ class h0 implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1594n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1595o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f1596p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f1597q;

    public /* synthetic */ h0(Object obj, int i5, Object obj2, int i6) {
        this.f1594n = i6;
        this.f1596p = obj;
        this.f1595o = i5;
        this.f1597q = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z1 z1Var;
        switch (this.f1594n) {
            case 0:
                E1.f fVar = ((m0) ((E.v) this.f1596p).f1835p).f1648h;
                Pair pair = (Pair) this.f1597q;
                fVar.L(((Integer) pair.first).intValue(), (K1.A) pair.second, this.f1595o);
                return;
            case 1:
                ((E2.a) this.f1596p).f1979b.h(this.f1595o, (Serializable) this.f1597q);
                return;
            case 2:
                G1.l lVar = (G1.l) this.f1596p;
                lVar.getClass();
                G1.m mVar = (G1.m) this.f1597q;
                mVar.getClass();
                mVar.L(lVar.f2758a, lVar.f2759b, this.f1595o);
                return;
            case 3:
                d.j jVar = (d.j) this.f1596p;
                C3.l.f(jVar, "this$0");
                ((d.F) this.f1597q).getClass();
                Boolean bool = Boolean.TRUE;
                String str = (String) jVar.f9088a.get(Integer.valueOf(this.f1595o));
                if (str == null) {
                    return;
                }
                C0716d c0716d = (C0716d) jVar.f9092e.get(str);
                if ((c0716d != null ? c0716d.f9569a : null) == null) {
                    jVar.f9094g.remove(str);
                    jVar.f9093f.put(str, bool);
                    return;
                }
                InterfaceC0714b interfaceC0714b = c0716d.f9569a;
                C3.l.d(interfaceC0714b, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
                if (jVar.f9091d.remove(str)) {
                    interfaceC0714b.d(bool);
                    return;
                }
                return;
            case 4:
                d.j jVar2 = (d.j) this.f1596p;
                C3.l.f(jVar2, "this$0");
                IntentSender.SendIntentException sendIntentException = (IntentSender.SendIntentException) this.f1597q;
                C3.l.f(sendIntentException, "$e");
                jVar2.a(this.f1595o, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
                return;
            case AbstractC1557c.f15657f /* 5 */:
                Iterator it = ((CopyOnWriteArraySet) this.f1596p).iterator();
                while (it.hasNext()) {
                    x1.m mVar2 = (x1.m) it.next();
                    if (!mVar2.f16687d) {
                        int i5 = this.f1595o;
                        if (i5 != -1) {
                            mVar2.f16685b.a(i5);
                        }
                        mVar2.f16686c = true;
                        ((x1.k) this.f1597q).invoke(mVar2.f16684a);
                    }
                }
                return;
            default:
                g3.w wVar = (g3.w) this.f1597q;
                int i6 = this.f1595o;
                z2.V v4 = (z2.V) this.f1596p;
                v4.getClass();
                try {
                    z1Var = (z1) wVar.get();
                    x1.c.g(z1Var, "SessionResult must not be null");
                } catch (InterruptedException e5) {
                    e = e5;
                    x1.c.y("MCImplBase", "Session operation failed", e);
                    z1Var = new z1(-1);
                } catch (CancellationException e6) {
                    x1.c.y("MCImplBase", "Session operation cancelled", e6);
                    z1Var = new z1(1);
                } catch (ExecutionException e7) {
                    e = e7;
                    x1.c.y("MCImplBase", "Session operation failed", e);
                    z1Var = new z1(-1);
                }
                InterfaceC1906p interfaceC1906p = v4.f17934w;
                if (interfaceC1906p == null) {
                    return;
                }
                try {
                    interfaceC1906p.i1(v4.f17914c, i6, z1Var.b());
                    return;
                } catch (RemoteException unused) {
                    x1.c.x("MCImplBase", "Error in sending");
                    return;
                }
        }
    }

    public /* synthetic */ h0(Object obj, Object obj2, int i5, int i6) {
        this.f1594n = i6;
        this.f1596p = obj;
        this.f1597q = obj2;
        this.f1595o = i5;
    }
}
