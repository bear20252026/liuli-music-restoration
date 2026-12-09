package G1;

import B2.C0045i;
import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Handler;
import android.os.Looper;
import c3.AbstractC0582K;
import c3.AbstractC0586O;
import c3.C0580I;
import c3.f0;
import c3.u0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import u1.AbstractC1521h;
import u1.C1525l;
import u1.C1526m;
import u1.C1528o;
import u1.C1530q;
import u1.M;

/* loaded from: classes.dex */
public final class g implements p {

    /* renamed from: b, reason: collision with root package name */
    public final UUID f2728b;

    /* renamed from: c, reason: collision with root package name */
    public final C1528o f2729c;

    /* renamed from: d, reason: collision with root package name */
    public final A f2730d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f2731e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f2732f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f2733g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f2734h;

    /* renamed from: i, reason: collision with root package name */
    public final E.v f2735i;

    /* renamed from: j, reason: collision with root package name */
    public final C0045i f2736j;

    /* renamed from: k, reason: collision with root package name */
    public final C0199d f2737k;

    /* renamed from: l, reason: collision with root package name */
    public final long f2738l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f2739m;

    /* renamed from: n, reason: collision with root package name */
    public final Set f2740n;

    /* renamed from: o, reason: collision with root package name */
    public final Set f2741o;

    /* renamed from: p, reason: collision with root package name */
    public int f2742p;

    /* renamed from: q, reason: collision with root package name */
    public v f2743q;

    /* renamed from: r, reason: collision with root package name */
    public C0198c f2744r;

    /* renamed from: s, reason: collision with root package name */
    public C0198c f2745s;

    /* renamed from: t, reason: collision with root package name */
    public Looper f2746t;

    /* renamed from: u, reason: collision with root package name */
    public Handler f2747u;

    /* renamed from: v, reason: collision with root package name */
    public int f2748v;

    /* renamed from: w, reason: collision with root package name */
    public byte[] f2749w;

    /* renamed from: x, reason: collision with root package name */
    public E1.l f2750x;

    /* renamed from: y, reason: collision with root package name */
    public volatile A2.B f2751y;

    public g(UUID uuid, A a5, HashMap hashMap, boolean z4, int[] iArr, boolean z5, C0045i c0045i, long j5) {
        C1528o c1528o = z.f2773q;
        uuid.getClass();
        x1.c.c("Use C.CLEARKEY_UUID instead", !AbstractC1521h.f15229b.equals(uuid));
        this.f2728b = uuid;
        this.f2729c = c1528o;
        this.f2730d = a5;
        this.f2731e = hashMap;
        this.f2732f = z4;
        this.f2733g = iArr;
        this.f2734h = z5;
        this.f2736j = c0045i;
        this.f2735i = new E.v(13);
        this.f2737k = new C0199d(this);
        this.f2748v = 0;
        this.f2739m = new ArrayList();
        this.f2740n = Collections.newSetFromMap(new IdentityHashMap());
        this.f2741o = Collections.newSetFromMap(new IdentityHashMap());
        this.f2738l = j5;
    }

    public static boolean h(C0198c c0198c) {
        c0198c.q();
        if (c0198c.f2713p != 1) {
            return false;
        }
        h g5 = c0198c.g();
        g5.getClass();
        Throwable cause = g5.getCause();
        return (cause instanceof ResourceBusyException) || m4.d.K(cause);
    }

    public static ArrayList k(C1526m c1526m, UUID uuid, boolean z4) {
        ArrayList arrayList = new ArrayList(c1526m.f15313q);
        for (int i5 = 0; i5 < c1526m.f15313q; i5++) {
            C1525l c1525l = c1526m.f15310n[i5];
            if ((c1525l.a(uuid) || (AbstractC1521h.f15230c.equals(uuid) && c1525l.a(AbstractC1521h.f15229b))) && (c1525l.f15281r != null || z4)) {
                arrayList.add(c1525l);
            }
        }
        return arrayList;
    }

    @Override // G1.p
    public final void a() {
        m(true);
        int i5 = this.f2742p - 1;
        this.f2742p = i5;
        if (i5 != 0) {
            return;
        }
        if (this.f2738l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f2739m);
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                ((C0198c) arrayList.get(i6)).c(null);
            }
        }
        u0 it = AbstractC0586O.k(this.f2740n).iterator();
        while (it.hasNext()) {
            ((f) it.next()).a();
        }
        l();
    }

    @Override // G1.p
    public final void b() {
        v c0045i;
        m(true);
        int i5 = this.f2742p;
        this.f2742p = i5 + 1;
        if (i5 != 0) {
            return;
        }
        if (this.f2743q == null) {
            UUID uuid = this.f2728b;
            this.f2729c.getClass();
            try {
                try {
                    c0045i = new z(uuid);
                } catch (D unused) {
                    x1.c.n("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    c0045i = new C0045i(5);
                }
                this.f2743q = c0045i;
                c0045i.A(new C0199d(this));
                return;
            } catch (UnsupportedSchemeException e5) {
                throw new Exception(e5);
            } catch (Exception e6) {
                throw new Exception(e6);
            }
        }
        if (this.f2738l == -9223372036854775807L) {
            return;
        }
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f2739m;
            if (i6 >= arrayList.size()) {
                return;
            }
            ((C0198c) arrayList.get(i6)).a(null);
            i6++;
        }
    }

    @Override // G1.p
    public final i c(l lVar, C1530q c1530q) {
        m(false);
        x1.c.i(this.f2742p > 0);
        x1.c.j(this.f2746t);
        return g(this.f2746t, lVar, c1530q, true);
    }

    @Override // G1.p
    public final void d(Looper looper, E1.l lVar) {
        synchronized (this) {
            try {
                Looper looper2 = this.f2746t;
                if (looper2 == null) {
                    this.f2746t = looper;
                    this.f2747u = new Handler(looper);
                } else {
                    x1.c.i(looper2 == looper);
                    this.f2747u.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f2750x = lVar;
    }

    @Override // G1.p
    public final int e(C1530q c1530q) {
        m(false);
        v vVar = this.f2743q;
        vVar.getClass();
        int y2 = vVar.y();
        C1526m c1526m = c1530q.f15482r;
        if (c1526m == null) {
            int e5 = M.e(c1530q.f15478n);
            int i5 = 0;
            while (true) {
                int[] iArr = this.f2733g;
                if (i5 >= iArr.length) {
                    i5 = -1;
                    break;
                }
                if (iArr[i5] == e5) {
                    break;
                }
                i5++;
            }
            if (i5 != -1) {
                return y2;
            }
            return 0;
        }
        if (this.f2749w != null) {
            return y2;
        }
        UUID uuid = this.f2728b;
        if (k(c1526m, uuid, true).isEmpty()) {
            if (c1526m.f15313q == 1 && c1526m.f15310n[0].a(AbstractC1521h.f15229b)) {
                x1.c.x("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
            }
            return 1;
        }
        String str = c1526m.f15312p;
        if (str == null || "cenc".equals(str)) {
            return y2;
        }
        if ("cbcs".equals(str)) {
            if (x1.y.f16720a >= 25) {
                return y2;
            }
        } else if (!"cbc1".equals(str) && !"cens".equals(str)) {
            return y2;
        }
        return 1;
    }

    @Override // G1.p
    public final o f(l lVar, C1530q c1530q) {
        x1.c.i(this.f2742p > 0);
        x1.c.j(this.f2746t);
        f fVar = new f(this, lVar);
        Handler handler = this.f2747u;
        handler.getClass();
        handler.post(new D1.A(fVar, 5, c1530q));
        return fVar;
    }

    public final i g(Looper looper, l lVar, C1530q c1530q, boolean z4) {
        ArrayList arrayList;
        if (this.f2751y == null) {
            this.f2751y = new A2.B(this, looper, 3);
        }
        C1526m c1526m = c1530q.f15482r;
        int i5 = 0;
        C0198c c0198c = null;
        if (c1526m == null) {
            int e5 = M.e(c1530q.f15478n);
            v vVar = this.f2743q;
            vVar.getClass();
            if (vVar.y() == 2 && w.f2768c) {
                return null;
            }
            int[] iArr = this.f2733g;
            while (true) {
                if (i5 >= iArr.length) {
                    i5 = -1;
                    break;
                }
                if (iArr[i5] == e5) {
                    break;
                }
                i5++;
            }
            if (i5 == -1 || vVar.y() == 1) {
                return null;
            }
            C0198c c0198c2 = this.f2744r;
            if (c0198c2 == null) {
                C0580I c0580i = AbstractC0582K.f8806o;
                C0198c j5 = j(f0.f8859r, true, null, z4);
                this.f2739m.add(j5);
                this.f2744r = j5;
            } else {
                c0198c2.a(null);
            }
            return this.f2744r;
        }
        if (this.f2749w == null) {
            arrayList = k(c1526m, this.f2728b, false);
            if (arrayList.isEmpty()) {
                Exception exc = new Exception("Media does not support uuid: " + this.f2728b);
                x1.c.o("DefaultDrmSessionMgr", "DRM error", exc);
                if (lVar != null) {
                    lVar.e(exc);
                }
                return new s(new h(exc, 6003));
            }
        } else {
            arrayList = null;
        }
        if (this.f2732f) {
            Iterator it = this.f2739m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C0198c c0198c3 = (C0198c) it.next();
                if (x1.y.a(c0198c3.f2698a, arrayList)) {
                    c0198c = c0198c3;
                    break;
                }
            }
        } else {
            c0198c = this.f2745s;
        }
        if (c0198c == null) {
            c0198c = j(arrayList, false, lVar, z4);
            if (!this.f2732f) {
                this.f2745s = c0198c;
            }
            this.f2739m.add(c0198c);
        } else {
            c0198c.a(lVar);
        }
        return c0198c;
    }

    public final C0198c i(List list, boolean z4, l lVar) {
        this.f2743q.getClass();
        boolean z5 = this.f2734h | z4;
        v vVar = this.f2743q;
        int i5 = this.f2748v;
        byte[] bArr = this.f2749w;
        Looper looper = this.f2746t;
        looper.getClass();
        E1.l lVar2 = this.f2750x;
        lVar2.getClass();
        C0198c c0198c = new C0198c(this.f2728b, vVar, this.f2735i, this.f2737k, list, i5, z5, z4, bArr, this.f2731e, this.f2730d, looper, this.f2736j, lVar2);
        c0198c.a(lVar);
        if (this.f2738l != -9223372036854775807L) {
            c0198c.a(null);
        }
        return c0198c;
    }

    public final C0198c j(List list, boolean z4, l lVar, boolean z5) {
        C0198c i5 = i(list, z4, lVar);
        boolean h5 = h(i5);
        long j5 = this.f2738l;
        Set set = this.f2741o;
        if (h5 && !set.isEmpty()) {
            u0 it = AbstractC0586O.k(set).iterator();
            while (it.hasNext()) {
                ((i) it.next()).c(null);
            }
            i5.c(lVar);
            if (j5 != -9223372036854775807L) {
                i5.c(null);
            }
            i5 = i(list, z4, lVar);
        }
        if (!h(i5) || !z5) {
            return i5;
        }
        Set set2 = this.f2740n;
        if (set2.isEmpty()) {
            return i5;
        }
        u0 it2 = AbstractC0586O.k(set2).iterator();
        while (it2.hasNext()) {
            ((f) it2.next()).a();
        }
        if (!set.isEmpty()) {
            u0 it3 = AbstractC0586O.k(set).iterator();
            while (it3.hasNext()) {
                ((i) it3.next()).c(null);
            }
        }
        i5.c(lVar);
        if (j5 != -9223372036854775807L) {
            i5.c(null);
        }
        return i(list, z4, lVar);
    }

    public final void l() {
        if (this.f2743q != null && this.f2742p == 0 && this.f2739m.isEmpty() && this.f2740n.isEmpty()) {
            v vVar = this.f2743q;
            vVar.getClass();
            vVar.a();
            this.f2743q = null;
        }
    }

    public final void m(boolean z4) {
        if (z4 && this.f2746t == null) {
            x1.c.y("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.f2746t;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            x1.c.y("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f2746t.getThread().getName(), new IllegalStateException());
        }
    }
}
