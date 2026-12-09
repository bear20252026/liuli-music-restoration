package G1;

import A2.F;
import B2.C0045i;
import F1.I;
import android.media.DeniedByServerException;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* renamed from: G1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0198c implements i {

    /* renamed from: a, reason: collision with root package name */
    public final List f2698a;

    /* renamed from: b, reason: collision with root package name */
    public final v f2699b;

    /* renamed from: c, reason: collision with root package name */
    public final E.v f2700c;

    /* renamed from: d, reason: collision with root package name */
    public final C0199d f2701d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2702e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f2703f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f2704g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f2705h;

    /* renamed from: i, reason: collision with root package name */
    public final x1.f f2706i;

    /* renamed from: j, reason: collision with root package name */
    public final C0045i f2707j;

    /* renamed from: k, reason: collision with root package name */
    public final E1.l f2708k;

    /* renamed from: l, reason: collision with root package name */
    public final A f2709l;

    /* renamed from: m, reason: collision with root package name */
    public final UUID f2710m;

    /* renamed from: n, reason: collision with root package name */
    public final Looper f2711n;

    /* renamed from: o, reason: collision with root package name */
    public final A2.B f2712o;

    /* renamed from: p, reason: collision with root package name */
    public int f2713p;

    /* renamed from: q, reason: collision with root package name */
    public int f2714q;

    /* renamed from: r, reason: collision with root package name */
    public HandlerThread f2715r;

    /* renamed from: s, reason: collision with root package name */
    public F f2716s;

    /* renamed from: t, reason: collision with root package name */
    public C1.b f2717t;

    /* renamed from: u, reason: collision with root package name */
    public h f2718u;

    /* renamed from: v, reason: collision with root package name */
    public byte[] f2719v;

    /* renamed from: w, reason: collision with root package name */
    public byte[] f2720w;

    /* renamed from: x, reason: collision with root package name */
    public t f2721x;

    /* renamed from: y, reason: collision with root package name */
    public u f2722y;

    public C0198c(UUID uuid, v vVar, E.v vVar2, C0199d c0199d, List list, int i5, boolean z4, boolean z5, byte[] bArr, HashMap hashMap, A a5, Looper looper, C0045i c0045i, E1.l lVar) {
        if (i5 == 1 || i5 == 3) {
            bArr.getClass();
        }
        this.f2710m = uuid;
        this.f2700c = vVar2;
        this.f2701d = c0199d;
        this.f2699b = vVar;
        this.f2702e = i5;
        this.f2703f = z4;
        this.f2704g = z5;
        if (bArr != null) {
            this.f2720w = bArr;
            this.f2698a = null;
        } else {
            list.getClass();
            this.f2698a = Collections.unmodifiableList(list);
        }
        this.f2705h = hashMap;
        this.f2709l = a5;
        this.f2706i = new x1.f();
        this.f2707j = c0045i;
        this.f2708k = lVar;
        this.f2713p = 2;
        this.f2711n = looper;
        this.f2712o = new A2.B(this, looper, 2);
    }

    @Override // G1.i
    public final void a(l lVar) {
        q();
        if (this.f2714q < 0) {
            x1.c.n("DefaultDrmSession", "Session reference count less than zero: " + this.f2714q);
            this.f2714q = 0;
        }
        if (lVar != null) {
            x1.f fVar = this.f2706i;
            synchronized (fVar.f16671n) {
                try {
                    ArrayList arrayList = new ArrayList(fVar.f16674q);
                    arrayList.add(lVar);
                    fVar.f16674q = Collections.unmodifiableList(arrayList);
                    Integer num = (Integer) fVar.f16672o.get(lVar);
                    if (num == null) {
                        HashSet hashSet = new HashSet(fVar.f16673p);
                        hashSet.add(lVar);
                        fVar.f16673p = Collections.unmodifiableSet(hashSet);
                    }
                    fVar.f16672o.put(lVar, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                } finally {
                }
            }
        }
        int i5 = this.f2714q + 1;
        this.f2714q = i5;
        if (i5 == 1) {
            x1.c.i(this.f2713p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f2715r = handlerThread;
            handlerThread.start();
            this.f2716s = new F(this, this.f2715r.getLooper());
            if (m()) {
                i(true);
            }
        } else if (lVar != null && j() && this.f2706i.a(lVar) == 1) {
            lVar.d(this.f2713p);
        }
        g gVar = this.f2701d.f2723a;
        if (gVar.f2738l != -9223372036854775807L) {
            gVar.f2741o.remove(this);
            Handler handler = gVar.f2747u;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // G1.i
    public final boolean b() {
        q();
        return this.f2703f;
    }

    @Override // G1.i
    public final void c(l lVar) {
        q();
        int i5 = this.f2714q;
        if (i5 <= 0) {
            x1.c.n("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i6 = i5 - 1;
        this.f2714q = i6;
        if (i6 == 0) {
            this.f2713p = 0;
            A2.B b5 = this.f2712o;
            int i7 = x1.y.f16720a;
            b5.removeCallbacksAndMessages(null);
            F f5 = this.f2716s;
            synchronized (f5) {
                f5.removeCallbacksAndMessages(null);
                f5.f150b = true;
            }
            this.f2716s = null;
            this.f2715r.quit();
            this.f2715r = null;
            this.f2717t = null;
            this.f2718u = null;
            this.f2721x = null;
            this.f2722y = null;
            byte[] bArr = this.f2719v;
            if (bArr != null) {
                this.f2699b.j(bArr);
                this.f2719v = null;
            }
        }
        if (lVar != null) {
            x1.f fVar = this.f2706i;
            synchronized (fVar.f16671n) {
                try {
                    Integer num = (Integer) fVar.f16672o.get(lVar);
                    if (num != null) {
                        ArrayList arrayList = new ArrayList(fVar.f16674q);
                        arrayList.remove(lVar);
                        fVar.f16674q = Collections.unmodifiableList(arrayList);
                        if (num.intValue() == 1) {
                            fVar.f16672o.remove(lVar);
                            HashSet hashSet = new HashSet(fVar.f16673p);
                            hashSet.remove(lVar);
                            fVar.f16673p = Collections.unmodifiableSet(hashSet);
                        } else {
                            fVar.f16672o.put(lVar, Integer.valueOf(num.intValue() - 1));
                        }
                    }
                } finally {
                }
            }
            if (this.f2706i.a(lVar) == 0) {
                lVar.f();
            }
        }
        C0199d c0199d = this.f2701d;
        int i8 = this.f2714q;
        g gVar = c0199d.f2723a;
        if (i8 == 1 && gVar.f2742p > 0 && gVar.f2738l != -9223372036854775807L) {
            gVar.f2741o.add(this);
            Handler handler = gVar.f2747u;
            handler.getClass();
            handler.postAtTime(new I(2, this), this, SystemClock.uptimeMillis() + gVar.f2738l);
        } else if (i8 == 0) {
            gVar.f2739m.remove(this);
            if (gVar.f2744r == this) {
                gVar.f2744r = null;
            }
            if (gVar.f2745s == this) {
                gVar.f2745s = null;
            }
            E.v vVar = gVar.f2735i;
            HashSet hashSet2 = (HashSet) vVar.f1834o;
            hashSet2.remove(this);
            if (((C0198c) vVar.f1835p) == this) {
                vVar.f1835p = null;
                if (!hashSet2.isEmpty()) {
                    C0198c c0198c = (C0198c) hashSet2.iterator().next();
                    vVar.f1835p = c0198c;
                    u s5 = c0198c.f2699b.s();
                    c0198c.f2722y = s5;
                    F f6 = c0198c.f2716s;
                    int i9 = x1.y.f16720a;
                    s5.getClass();
                    f6.getClass();
                    f6.obtainMessage(1, new C0196a(K1.r.f4599a.getAndIncrement(), true, SystemClock.elapsedRealtime(), s5)).sendToTarget();
                }
            }
            if (gVar.f2738l != -9223372036854775807L) {
                Handler handler2 = gVar.f2747u;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                gVar.f2741o.remove(this);
            }
        }
        gVar.l();
    }

    @Override // G1.i
    public final UUID d() {
        q();
        return this.f2710m;
    }

    @Override // G1.i
    public final int e() {
        q();
        return this.f2713p;
    }

    @Override // G1.i
    public final boolean f(String str) {
        q();
        byte[] bArr = this.f2719v;
        x1.c.j(bArr);
        return this.f2699b.I(str, bArr);
    }

    @Override // G1.i
    public final h g() {
        q();
        if (this.f2713p == 1) {
            return this.f2718u;
        }
        return null;
    }

    @Override // G1.i
    public final C1.b h() {
        q();
        return this.f2717t;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:62|(2:63|64)|(6:66|67|68|69|(1:71)|73)|76|67|68|69|(0)|73) */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0089 A[Catch: NumberFormatException -> 0x008d, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x008d, blocks: (B:69:0x0081, B:71:0x0089), top: B:68:0x0081 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(boolean r11) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: G1.C0198c.i(boolean):void");
    }

    public final boolean j() {
        int i5 = this.f2713p;
        return i5 == 3 || i5 == 4;
    }

    public final void k(Throwable th, int i5) {
        int i6;
        Set set;
        int i7 = x1.y.f16720a;
        if (i7 < 21 || !q.a(th)) {
            if (i7 < 23 || !r.a(th)) {
                if (!(th instanceof NotProvisionedException) && !m4.d.J(th)) {
                    if (th instanceof DeniedByServerException) {
                        i6 = 6007;
                    } else if (th instanceof D) {
                        i6 = 6001;
                    } else if (th instanceof e) {
                        i6 = 6003;
                    } else if (th instanceof B) {
                        i6 = 6008;
                    } else if (i5 != 1) {
                        if (i5 == 2) {
                            i6 = 6004;
                        } else if (i5 != 3) {
                            throw new IllegalArgumentException();
                        }
                    }
                }
                i6 = 6002;
            }
            i6 = 6006;
        } else {
            i6 = q.b(th);
        }
        this.f2718u = new h(th, i6);
        x1.c.o("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            x1.f fVar = this.f2706i;
            synchronized (fVar.f16671n) {
                set = fVar.f16673p;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((l) it.next()).e((Exception) th);
            }
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!m4.d.K(th) && !m4.d.J(th)) {
                throw ((Error) th);
            }
        }
        if (this.f2713p != 4) {
            this.f2713p = 1;
        }
    }

    public final void l(Throwable th, boolean z4) {
        if ((th instanceof NotProvisionedException) || m4.d.J(th)) {
            this.f2700c.G(this);
        } else {
            k(th, z4 ? 1 : 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m() {
        /*
            r4 = this;
            boolean r0 = r4.j()
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            G1.v r0 = r4.f2699b     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            byte[] r0 = r0.J()     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            r4.f2719v = r0     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            G1.v r2 = r4.f2699b     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            E1.l r3 = r4.f2708k     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            r2.B(r0, r3)     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            G1.v r0 = r4.f2699b     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            byte[] r2 = r4.f2719v     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            C1.b r0 = r0.F(r2)     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            r4.f2717t = r0     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            r0 = 3
            r4.f2713p = r0     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            x1.f r2 = r4.f2706i     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            java.lang.Object r3 = r2.f16671n     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            monitor-enter(r3)     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            java.util.Set r2 = r2.f16673p     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4a
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
        L30:
            boolean r3 = r2.hasNext()     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            if (r3 == 0) goto L40
            java.lang.Object r3 = r2.next()     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            G1.l r3 = (G1.l) r3     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            r3.d(r0)     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            goto L30
        L40:
            byte[] r0 = r4.f2719v     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            r0.getClass()     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
            return r1
        L46:
            r0 = move-exception
            goto L4d
        L48:
            r0 = move-exception
            goto L4d
        L4a:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4a
            throw r0     // Catch: java.lang.NoSuchMethodError -> L46 java.lang.Exception -> L48 android.media.NotProvisionedException -> L5d
        L4d:
            boolean r2 = m4.d.J(r0)
            if (r2 == 0) goto L59
            E.v r0 = r4.f2700c
            r0.G(r4)
            goto L62
        L59:
            r4.k(r0, r1)
            goto L62
        L5d:
            E.v r0 = r4.f2700c
            r0.G(r4)
        L62:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: G1.C0198c.m():boolean");
    }

    public final void n(int i5, boolean z4, byte[] bArr) {
        try {
            t v4 = this.f2699b.v(bArr, this.f2698a, i5, this.f2705h);
            this.f2721x = v4;
            F f5 = this.f2716s;
            int i6 = x1.y.f16720a;
            v4.getClass();
            f5.getClass();
            f5.obtainMessage(2, new C0196a(K1.r.f4599a.getAndIncrement(), z4, SystemClock.elapsedRealtime(), v4)).sendToTarget();
        } catch (Exception | NoSuchMethodError e5) {
            l(e5, true);
        }
    }

    public final Map o() {
        q();
        byte[] bArr = this.f2719v;
        if (bArr == null) {
            return null;
        }
        return this.f2699b.f(bArr);
    }

    public final boolean p() {
        try {
            this.f2699b.e(this.f2719v, this.f2720w);
            return true;
        } catch (Exception | NoSuchMethodError e5) {
            k(e5, 1);
            return false;
        }
    }

    public final void q() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.f2711n;
        if (currentThread != looper.getThread()) {
            x1.c.y("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
