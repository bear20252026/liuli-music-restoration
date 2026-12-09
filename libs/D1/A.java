package D1;

import A2.C0032v;
import A2.InterfaceC0017f;
import F1.C0167v;
import F1.RunnableC0162p;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.util.Log;
import android.util.LongSparseArray;
import androidx.profileinstaller.ProfileInstallerInitializer;
import b0.C0531a;
import d.C0625C;
import d.C0633f;
import d2.C0645b;
import e4.AbstractC0691c;
import f1.AbstractC0703a;
import g3.C0753a;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import u1.C1530q;
import v.AbstractC1557c;
import z2.B0;
import z2.C1873a0;
import z2.C1879c0;
import z2.C1903n0;
import z2.C1912s0;
import z2.C1916u0;
import z2.C1925z;
import z2.C1926z0;
import z2.InterfaceC1885e0;
import z2.InterfaceC1902n;
import z2.L0;
import z2.i1;
import z2.r1;
import z2.z1;

/* loaded from: classes.dex */
public final /* synthetic */ class A implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1325n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f1326o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f1327p;

    public /* synthetic */ A(Object obj, int i5, Object obj2) {
        this.f1325n = i5;
        this.f1326o = obj;
        this.f1327p = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j5;
        boolean z4;
        z1 z1Var;
        int i5 = 28;
        long j6 = -9223372036854775807L;
        boolean z5 = false;
        z5 = false;
        boolean z6 = true;
        z6 = true;
        switch (this.f1325n) {
            case 0:
                M m2 = (M) this.f1326o;
                Q q5 = (Q) this.f1327p;
                int i6 = m2.f1352E - q5.f1411a;
                m2.f1352E = i6;
                if (q5.f1413c) {
                    m2.f1353F = q5.f1414d;
                    m2.f1354G = true;
                }
                if (i6 == 0) {
                    u1.g0 g0Var = ((n0) q5.f1415e).f1656a;
                    if (!m2.f1376c0.f1656a.q() && g0Var.q()) {
                        m2.f1378d0 = -1;
                        m2.f1380e0 = 0L;
                    }
                    if (!g0Var.q()) {
                        List asList = Arrays.asList(((s0) g0Var).f1726k);
                        x1.c.i(asList.size() == m2.f1389n.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((L) m2.f1389n.get(i7)).f1347c = (u1.g0) asList.get(i7);
                        }
                    }
                    if (m2.f1354G) {
                        if (((n0) q5.f1415e).f1657b.equals(m2.f1376c0.f1657b) && ((n0) q5.f1415e).f1659d == m2.f1376c0.f1674s) {
                            z6 = false;
                        }
                        if (z6) {
                            if (g0Var.q() || ((n0) q5.f1415e).f1657b.b()) {
                                j6 = ((n0) q5.f1415e).f1659d;
                            } else {
                                n0 n0Var = (n0) q5.f1415e;
                                K1.A a5 = n0Var.f1657b;
                                long j7 = n0Var.f1659d;
                                Object obj = a5.f4332a;
                                u1.d0 d0Var = m2.f1388m;
                                g0Var.h(obj, d0Var);
                                j6 = j7 + d0Var.f15171e;
                            }
                        }
                        j5 = j6;
                        z4 = z6;
                    } else {
                        j5 = -9223372036854775807L;
                        z4 = false;
                    }
                    m2.f1354G = false;
                    m2.v1((n0) q5.f1415e, 1, z4, m2.f1353F, j5, -1, false);
                    return;
                }
                return;
            case 1:
                q0 q0Var = (q0) this.f1327p;
                ((U) this.f1326o).getClass();
                try {
                    synchronized (q0Var) {
                    }
                    try {
                        q0Var.f1704a.a(q0Var.f1707d, q0Var.f1708e);
                        return;
                    } finally {
                        q0Var.b(true);
                    }
                } catch (C0128m e5) {
                    x1.c.o("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e5);
                    throw new RuntimeException(e5);
                }
            case 2:
                ((ProfileInstallerInitializer) this.f1326o).getClass();
                (Build.VERSION.SDK_INT >= 28 ? E2.i.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new E2.f((Context) this.f1327p, z5 ? 1 : 0), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case 3:
                C0167v c0167v = (C0167v) this.f1326o;
                c0167v.getClass();
                int i8 = x1.y.f16720a;
                E1.f fVar = c0167v.f2476b.f1342a.f1392q;
                E1.a Z4 = fVar.Z();
                fVar.a0(Z4, 1012, new E1.d(Z4, (String) this.f1327p, i5));
                return;
            case 4:
                C0167v c0167v2 = ((F1.Y) ((C0032v) this.f1326o).f311n).f2381T0;
                Handler handler = c0167v2.f2475a;
                if (handler != null) {
                    handler.post(new RunnableC0162p(c0167v2, (F1.W) this.f1327p, z6 ? 1 : 0));
                    return;
                }
                return;
            case AbstractC1557c.f15657f /* 5 */:
                G1.f fVar2 = (G1.f) this.f1326o;
                G1.g gVar = fVar2.f2727q;
                if (gVar.f2742p == 0 || fVar2.f2726p) {
                    return;
                }
                Looper looper = gVar.f2746t;
                looper.getClass();
                fVar2.f2725o = gVar.g(looper, fVar2.f2724n, (C1530q) this.f1327p, false);
                gVar.f2740n.add(fVar2);
                return;
            case AbstractC1557c.f15655d /* 6 */:
                K1.N n5 = (K1.N) this.f1326o;
                C0645b c0645b = n5.f4390F;
                Q1.C c5 = (Q1.C) this.f1327p;
                n5.f4396N = c0645b == null ? c5 : new Q1.t(-9223372036854775807L);
                n5.f4397O = c5.l();
                if (!n5.f4403U && c5.l() == -9223372036854775807L) {
                    z5 = true;
                }
                n5.f4398P = z5;
                n5.f4399Q = z5 ? 7 : 1;
                if (n5.f4392J) {
                    n5.f4416t.u(n5.f4397O, c5.g(), n5.f4398P);
                    return;
                } else {
                    n5.v();
                    return;
                }
            case 7:
                C0167v c0167v3 = (C0167v) this.f1326o;
                c0167v3.getClass();
                int i9 = x1.y.f16720a;
                M m5 = c0167v3.f2476b.f1342a;
                u1.r0 r0Var = (u1.r0) this.f1327p;
                m5.f1372a0 = r0Var;
                m5.f1386k.f(25, new I(r0Var));
                return;
            case 8:
                C0167v c0167v4 = (C0167v) this.f1326o;
                c0167v4.getClass();
                int i10 = x1.y.f16720a;
                E1.f fVar3 = c0167v4.f2476b.f1342a.f1392q;
                E1.a Z5 = fVar3.Z();
                fVar3.a0(Z5, 1030, new C0131p(Z5, (Exception) this.f1327p, 6));
                return;
            case AbstractC1557c.f15654c /* 9 */:
                C0167v c0167v5 = (C0167v) this.f1326o;
                c0167v5.getClass();
                int i11 = x1.y.f16720a;
                E1.f fVar4 = c0167v5.f2476b.f1342a.f1392q;
                E1.a Z6 = fVar4.Z();
                fVar4.a0(Z6, 1019, new C0131p(Z6, (String) this.f1327p, 15));
                return;
            case AbstractC1557c.f15656e /* 10 */:
                C0531a.a((b0.c) this.f1326o, (LongSparseArray) this.f1327p);
                return;
            case 11:
                d.l lVar = (d.l) this.f1326o;
                C3.l.f(lVar, "this$0");
                C0625C c0625c = (C0625C) this.f1327p;
                C3.l.f(c0625c, "$dispatcher");
                int i12 = d.l.f9098G;
                lVar.f9105n.a(new C0633f(c0625c, lVar));
                return;
            case 12:
                ((N1.f) this.f1327p).a(((x1.q) this.f1326o).e());
                return;
            case 13:
                g3.C c6 = (g3.C) this.f1326o;
                g3.w wVar = (g3.w) this.f1327p;
                if (c6.f9772n instanceof C0753a) {
                    wVar.cancel(false);
                    return;
                }
                return;
            case 14:
                C1879c0 c1879c0 = (C1879c0) this.f1326o;
                E.v vVar = new E.v(c1879c0.f18011a, (A2.d0) this.f1327p);
                c1879c0.f18017g = vVar;
                C1873a0 c1873a0 = c1879c0.f18015e;
                Handler handler2 = c1879c0.f18012b.f18318e;
                if (c1873a0 == null) {
                    throw new IllegalArgumentException("callback must not be null");
                }
                if (!((Set) vVar.f1835p).add(c1873a0)) {
                    Log.w("MediaControllerCompat", "the callback has already been registered");
                    return;
                }
                if (handler2 == null) {
                    handler2 = new Handler();
                }
                c1873a0.j(handler2);
                A2.I i13 = (A2.I) vVar.f1834o;
                MediaController mediaController = i13.f156a;
                A2.E e6 = c1873a0.f17974a;
                e6.getClass();
                mediaController.registerCallback(e6, handler2);
                synchronized (i13.f157b) {
                    InterfaceC0017f a6 = i13.f160e.a();
                    if (a6 != null) {
                        A2.H h5 = new A2.H(c1873a0);
                        i13.f159d.put(c1873a0, h5);
                        c1873a0.f17976c = h5;
                        try {
                            a6.R(h5);
                            c1873a0.i(13, null, null);
                        } catch (RemoteException e7) {
                            Log.e("MediaControllerCompat", "Dead object in registerCallback.", e7);
                        }
                    } else {
                        c1873a0.f17976c = null;
                        i13.f158c.add(c1873a0);
                    }
                }
                return;
            case 15:
                z2.V v4 = (z2.V) this.f1326o;
                if (v4.f17924m) {
                    return;
                }
                ((InterfaceC1885e0) this.f1327p).g(v4);
                return;
            case 16:
                ((B0) this.f1326o).getClass();
                ((Runnable) this.f1327p).run();
                return;
            case 17:
                ((g3.C) this.f1327p).l(Boolean.valueOf(((B0) this.f1326o).o()));
                return;
            case 18:
                B0 b02 = (B0) this.f1326o;
                L0 l02 = b02.f17748h;
                r1 r1Var = (r1) this.f1327p;
                b02.f17759s = r1Var;
                C1926z0 c1926z0 = new C1926z0(b02, r1Var);
                r1Var.A0(c1926z0);
                b02.f17761u = c1926z0;
                try {
                    l02.f17854i.s(0, r1Var);
                } catch (RemoteException e8) {
                    x1.c.o("MediaSessionImpl", "Exception in using media1 API", e8);
                }
                A2.e0 e0Var = l02.f17856k;
                e0Var.f215a.f188a.setActive(true);
                Iterator it = e0Var.f217c.iterator();
                if (it.hasNext()) {
                    AbstractC0703a.p(it.next());
                    throw null;
                }
                b02.f17758r = r1Var.T0();
                b02.f(r1Var.z());
                return;
            case 19:
                try {
                    z1Var = (z1) ((g3.w) this.f1326o).get();
                    x1.c.g(z1Var, "SessionResult must not be null");
                } catch (InterruptedException e9) {
                    e = e9;
                    x1.c.y("MediaSessionLegacyStub", "Custom command failed", e);
                    z1Var = new z1(-1);
                } catch (CancellationException e10) {
                    x1.c.y("MediaSessionLegacyStub", "Custom command cancelled", e10);
                    z1Var = new z1(1);
                } catch (ExecutionException e11) {
                    e = e11;
                    x1.c.y("MediaSessionLegacyStub", "Custom command failed", e);
                    z1Var = new z1(-1);
                }
                ((ResultReceiver) this.f1327p).send(z1Var.f18328a, z1Var.f18329b);
                return;
            case 20:
                B0 b03 = (B0) this.f1326o;
                C1912s0 e12 = b03.e();
                Intent intent = (Intent) this.f1327p;
                if (e12 == null) {
                    ComponentName component = intent.getComponent();
                    e12 = new C1912s0(new A2.k0(-1, -1, component != null ? component.getPackageName() : "androidx.media3.session.MediaSessionService"), 1004001300, 6, false, null, Bundle.EMPTY);
                }
                if (b03.n(e12, intent)) {
                    return;
                }
                x1.c.l("MSessionService", "Ignored unrecognized media button intent.");
                return;
            case 21:
                HashMap hashMap = ((C1903n0) this.f1326o).f18133g;
                C1916u0 c1916u0 = (C1916u0) this.f1327p;
                g3.w wVar2 = (g3.w) hashMap.remove(c1916u0);
                if (wVar2 != null && !wVar2.cancel(false)) {
                    try {
                        ((C1925z) AbstractC0691c.u(wVar2)).R0();
                    } catch (CancellationException | ExecutionException e13) {
                        x1.c.y("MediaController", "MediaController future failed (so we couldn't release it)", e13);
                    }
                }
                c1916u0.f18260a.f17762v = null;
                return;
            case 22:
                i1 i1Var = (i1) this.f1326o;
                i1Var.getClass();
                IBinder asBinder = ((InterfaceC1902n) this.f1327p).asBinder();
                D2.a aVar = i1Var.f18080e;
                C1912s0 v5 = aVar.v(asBinder);
                if (v5 != null) {
                    aVar.K(v5);
                    return;
                }
                return;
            default:
                ((i1) this.f1326o).f18080e.r((C1912s0) this.f1327p);
                return;
        }
    }

    public /* synthetic */ A(B0 b02, C1912s0 c1912s0, Runnable runnable) {
        this.f1325n = 16;
        this.f1326o = b02;
        this.f1327p = runnable;
    }
}
