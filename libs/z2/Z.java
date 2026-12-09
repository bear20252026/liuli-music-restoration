package z2;

import android.graphics.Bitmap;
import android.os.RemoteException;
import e4.AbstractC0691c;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final /* synthetic */ class Z implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17956n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f17957o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f17958p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f17959q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f17960r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f17961s;

    public /* synthetic */ Z(C1879c0 c1879c0, AtomicInteger atomicInteger, List list, ArrayList arrayList, int i5) {
        this.f17958p = c1879c0;
        this.f17959q = atomicInteger;
        this.f17960r = list;
        this.f17961s = arrayList;
        this.f17957o = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        switch (this.f17956n) {
            case 0:
                C1879c0 c1879c0 = (C1879c0) this.f17958p;
                c1879c0.getClass();
                int incrementAndGet = ((AtomicInteger) this.f17959q).incrementAndGet();
                List list = (List) this.f17960r;
                if (incrementAndGet != list.size()) {
                    return;
                }
                int i5 = 0;
                while (true) {
                    List list2 = (List) this.f17961s;
                    if (i5 >= list2.size()) {
                        return;
                    }
                    g3.w wVar = (g3.w) list2.get(i5);
                    if (wVar != null) {
                        try {
                            bitmap = (Bitmap) AbstractC0691c.u(wVar);
                        } catch (CancellationException | ExecutionException e5) {
                            x1.c.m("MCImplLegacy", "Failed to get bitmap", e5);
                        }
                        c1879c0.f18017g.m(AbstractC1913t.g((u1.G) list.get(i5), bitmap), this.f17957o + i5);
                        i5++;
                    }
                    bitmap = null;
                    c1879c0.f18017g.m(AbstractC1913t.g((u1.G) list.get(i5), bitmap), this.f17957o + i5);
                    i5++;
                }
            default:
                K0 k02 = (K0) this.f17961s;
                L0 l02 = (L0) this.f17958p;
                if (l02.f17852g.i()) {
                    return;
                }
                boolean isActive = l02.f17856k.f215a.f188a.isActive();
                v1 v1Var = (v1) this.f17959q;
                int i6 = this.f17957o;
                A2.k0 k0Var = (A2.k0) this.f17960r;
                if (!isActive) {
                    StringBuilder sb = new StringBuilder("Ignore incoming session command before initialization. command=");
                    sb.append(v1Var == null ? Integer.valueOf(i6) : v1Var.f18274b);
                    sb.append(", pid=");
                    sb.append(k0Var.f239a.f235b);
                    x1.c.x("MediaSessionLegacyStub", sb.toString());
                    return;
                }
                C1912s0 L4 = l02.L(k0Var);
                D2.a aVar = l02.f17851f;
                if (v1Var != null) {
                    if (!aVar.E(L4, v1Var)) {
                        return;
                    }
                } else if (!aVar.C(L4, i6)) {
                    return;
                }
                try {
                    k02.a(L4);
                    return;
                } catch (RemoteException e6) {
                    x1.c.y("MediaSessionLegacyStub", "Exception in " + L4, e6);
                    return;
                }
        }
    }

    public /* synthetic */ Z(L0 l02, v1 v1Var, int i5, A2.k0 k0Var, K0 k02) {
        this.f17958p = l02;
        this.f17959q = v1Var;
        this.f17957o = i5;
        this.f17960r = k0Var;
        this.f17961s = k02;
    }
}
