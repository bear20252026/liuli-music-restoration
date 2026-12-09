package F1;

import A2.C0032v;
import B2.e0;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import c3.AbstractC0582K;
import c3.AbstractC0614r;
import c3.C0580I;
import c3.f0;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import m1.ThreadFactoryC1040a;
import u1.C1518e;
import u1.C1519f;
import u1.C1530q;
import v1.C1580a;

/* loaded from: classes.dex */
public final class V implements A {

    /* renamed from: m0, reason: collision with root package name */
    public static final Object f2314m0 = new Object();

    /* renamed from: n0, reason: collision with root package name */
    public static ExecutorService f2315n0;

    /* renamed from: o0, reason: collision with root package name */
    public static int f2316o0;

    /* renamed from: A, reason: collision with root package name */
    public C1518e f2317A;

    /* renamed from: B, reason: collision with root package name */
    public N f2318B;

    /* renamed from: C, reason: collision with root package name */
    public N f2319C;

    /* renamed from: D, reason: collision with root package name */
    public u1.Q f2320D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f2321E;

    /* renamed from: F, reason: collision with root package name */
    public ByteBuffer f2322F;

    /* renamed from: G, reason: collision with root package name */
    public int f2323G;
    public long H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public long f2324J;

    /* renamed from: K, reason: collision with root package name */
    public long f2325K;

    /* renamed from: L, reason: collision with root package name */
    public int f2326L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f2327M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f2328N;

    /* renamed from: O, reason: collision with root package name */
    public long f2329O;

    /* renamed from: P, reason: collision with root package name */
    public float f2330P;

    /* renamed from: Q, reason: collision with root package name */
    public ByteBuffer f2331Q;

    /* renamed from: R, reason: collision with root package name */
    public int f2332R;

    /* renamed from: S, reason: collision with root package name */
    public ByteBuffer f2333S;

    /* renamed from: T, reason: collision with root package name */
    public byte[] f2334T;

    /* renamed from: U, reason: collision with root package name */
    public int f2335U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f2336V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f2337W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f2338X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f2339Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f2340Z;

    /* renamed from: a, reason: collision with root package name */
    public final Context f2341a;

    /* renamed from: a0, reason: collision with root package name */
    public int f2342a0;

    /* renamed from: b, reason: collision with root package name */
    public final B2.C f2343b;

    /* renamed from: b0, reason: collision with root package name */
    public C1519f f2344b0;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f2345c;

    /* renamed from: c0, reason: collision with root package name */
    public C0158l f2346c0;

    /* renamed from: d, reason: collision with root package name */
    public final E f2347d;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f2348d0;

    /* renamed from: e, reason: collision with root package name */
    public final c0 f2349e;

    /* renamed from: e0, reason: collision with root package name */
    public long f2350e0;

    /* renamed from: f, reason: collision with root package name */
    public final f0 f2351f;

    /* renamed from: f0, reason: collision with root package name */
    public long f2352f0;

    /* renamed from: g, reason: collision with root package name */
    public final f0 f2353g;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f2354g0;

    /* renamed from: h, reason: collision with root package name */
    public final e0 f2355h;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f2356h0;

    /* renamed from: i, reason: collision with root package name */
    public final D f2357i;

    /* renamed from: i0, reason: collision with root package name */
    public Looper f2358i0;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayDeque f2359j;

    /* renamed from: j0, reason: collision with root package name */
    public long f2360j0;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f2361k;

    /* renamed from: k0, reason: collision with root package name */
    public long f2362k0;

    /* renamed from: l, reason: collision with root package name */
    public int f2363l;

    /* renamed from: l0, reason: collision with root package name */
    public Handler f2364l0;

    /* renamed from: m, reason: collision with root package name */
    public U f2365m;

    /* renamed from: n, reason: collision with root package name */
    public final Q f2366n;

    /* renamed from: o, reason: collision with root package name */
    public final Q f2367o;

    /* renamed from: p, reason: collision with root package name */
    public final W f2368p;

    /* renamed from: q, reason: collision with root package name */
    public final E.v f2369q;

    /* renamed from: r, reason: collision with root package name */
    public E1.l f2370r;

    /* renamed from: s, reason: collision with root package name */
    public C0032v f2371s;

    /* renamed from: t, reason: collision with root package name */
    public M f2372t;

    /* renamed from: u, reason: collision with root package name */
    public M f2373u;

    /* renamed from: v, reason: collision with root package name */
    public C1580a f2374v;

    /* renamed from: w, reason: collision with root package name */
    public AudioTrack f2375w;

    /* renamed from: x, reason: collision with root package name */
    public C0152f f2376x;

    /* renamed from: y, reason: collision with root package name */
    public C0157k f2377y;

    /* renamed from: z, reason: collision with root package name */
    public P f2378z;

    /* JADX WARN: Type inference failed for: r0v11, types: [F1.c0, v1.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v11, types: [u1.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.lang.Object, F1.Q] */
    /* JADX WARN: Type inference failed for: r11v15, types: [java.lang.Object, F1.Q] */
    /* JADX WARN: Type inference failed for: r11v3, types: [B2.e0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v5, types: [F1.E, v1.e, java.lang.Object] */
    public V(L l5) {
        C0152f c0152f;
        Context context = (Context) l5.f2282d;
        this.f2341a = context;
        C1518e c1518e = C1518e.f15174g;
        this.f2317A = c1518e;
        if (context != null) {
            C0152f c0152f2 = C0152f.f2423c;
            int i5 = x1.y.f16720a;
            c0152f = C0152f.c(context, c1518e, null);
        } else {
            c0152f = (C0152f) l5.f2283e;
        }
        this.f2376x = c0152f;
        this.f2343b = (B2.C) l5.f2284f;
        int i6 = x1.y.f16720a;
        this.f2345c = i6 >= 21 && l5.f2279a;
        this.f2361k = i6 >= 23 && l5.f2280b;
        this.f2363l = 0;
        this.f2368p = (W) l5.f2285g;
        E.v vVar = (E.v) l5.f2286h;
        vVar.getClass();
        this.f2369q = vVar;
        ?? obj = new Object();
        this.f2355h = obj;
        obj.e();
        this.f2357i = new D(new C0032v(this));
        ?? eVar = new v1.e();
        this.f2347d = eVar;
        ?? eVar2 = new v1.e();
        eVar2.f2416m = x1.y.f16725f;
        this.f2349e = eVar2;
        v1.e eVar3 = new v1.e();
        C0580I c0580i = AbstractC0582K.f8806o;
        Object[] objArr = {eVar3, eVar, eVar2};
        AbstractC0614r.d(3, objArr);
        this.f2351f = AbstractC0582K.i(3, objArr);
        this.f2353g = AbstractC0582K.p(new v1.e());
        this.f2330P = 1.0f;
        this.f2342a0 = 0;
        this.f2344b0 = new Object();
        u1.Q q5 = u1.Q.f15089d;
        this.f2319C = new N(q5, 0L, 0L);
        this.f2320D = q5;
        this.f2321E = false;
        this.f2359j = new ArrayDeque();
        this.f2366n = new Object();
        this.f2367o = new Object();
    }

    public static boolean m(AudioTrack audioTrack) {
        boolean isOffloadedPlayback;
        if (x1.y.f16720a >= 29) {
            isOffloadedPlayback = audioTrack.isOffloadedPlayback();
            if (isOffloadedPlayback) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        if (r1 != 4) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        if (r1 != 4) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(long r16) {
        /*
            r15 = this;
            r0 = r15
            boolean r1 = r15.t()
            r2 = 4
            r3 = 1610612736(0x60000000, float:3.6893488E19)
            r4 = 22
            r5 = 1342177280(0x50000000, float:8.5899346E9)
            r6 = 21
            boolean r7 = r0.f2345c
            B2.C r8 = r0.f2343b
            if (r1 != 0) goto L5a
            boolean r1 = r0.f2348d0
            if (r1 != 0) goto L54
            F1.M r1 = r0.f2373u
            int r9 = r1.f2289c
            if (r9 != 0) goto L54
            u1.q r1 = r1.f2287a
            int r1 = r1.f15458D
            if (r7 == 0) goto L31
            int r9 = x1.y.f16720a
            if (r1 == r6) goto L54
            if (r1 == r5) goto L54
            if (r1 == r4) goto L54
            if (r1 == r3) goto L54
            if (r1 != r2) goto L31
            goto L54
        L31:
            u1.Q r1 = r0.f2320D
            r8.getClass()
            float r9 = r1.f15092a
            java.lang.Object r10 = r8.f452q
            v1.g r10 = (v1.g) r10
            float r11 = r10.f15763c
            int r11 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            r12 = 1
            if (r11 == 0) goto L47
            r10.f15763c = r9
            r10.f15769i = r12
        L47:
            float r9 = r10.f15764d
            float r11 = r1.f15093b
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L56
            r10.f15764d = r11
            r10.f15769i = r12
            goto L56
        L54:
            u1.Q r1 = u1.Q.f15089d
        L56:
            r0.f2320D = r1
        L58:
            r10 = r1
            goto L5d
        L5a:
            u1.Q r1 = u1.Q.f15089d
            goto L58
        L5d:
            boolean r1 = r0.f2348d0
            if (r1 != 0) goto L83
            F1.M r1 = r0.f2373u
            int r9 = r1.f2289c
            if (r9 != 0) goto L83
            u1.q r1 = r1.f2287a
            int r1 = r1.f15458D
            if (r7 == 0) goto L7a
            int r7 = x1.y.f16720a
            if (r1 == r6) goto L83
            if (r1 == r5) goto L83
            if (r1 == r4) goto L83
            if (r1 == r3) goto L83
            if (r1 != r2) goto L7a
            goto L83
        L7a:
            boolean r1 = r0.f2321E
            java.lang.Object r2 = r8.f451p
            F1.a0 r2 = (F1.a0) r2
            r2.f2403o = r1
            goto L84
        L83:
            r1 = 0
        L84:
            r0.f2321E = r1
            java.util.ArrayDeque r1 = r0.f2359j
            F1.N r2 = new F1.N
            r3 = 0
            r5 = r16
            long r11 = java.lang.Math.max(r3, r5)
            F1.M r3 = r0.f2373u
            long r4 = r15.h()
            int r3 = r3.f2291e
            long r13 = x1.y.J(r4, r3)
            r9 = r2
            r9.<init>(r10, r11, r13)
            r1.add(r2)
            F1.M r1 = r0.f2373u
            v1.a r1 = r1.f2295i
            r0.f2374v = r1
            r1.b()
            A2.v r1 = r0.f2371s
            if (r1 == 0) goto Lc6
            boolean r2 = r0.f2321E
            java.lang.Object r1 = r1.f311n
            F1.Y r1 = (F1.Y) r1
            F1.v r1 = r1.f2381T0
            android.os.Handler r3 = r1.f2475a
            if (r3 == 0) goto Lc6
            F1.u r4 = new F1.u
            r4.<init>()
            r3.post(r4)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: F1.V.a(long):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01c2, code lost:
    
        if (((r5 == java.math.RoundingMode.HALF_EVEN) & ((r18 & 1) != 0)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01c5, code lost:
    
        if (r23 > 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01c8, code lost:
    
        if (r9 > 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01cb, code lost:
    
        if (r9 < 0) goto L105;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:59:0x0196. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01dd  */
    /* JADX WARN: Type inference failed for: r13v7, types: [c3.H, c3.E] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(u1.C1530q r27, int[] r28) {
        /*
            Method dump skipped, instructions count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F1.V.b(u1.q, int[]):void");
    }

    public final boolean c() {
        if (!this.f2374v.e()) {
            ByteBuffer byteBuffer = this.f2333S;
            if (byteBuffer == null) {
                return true;
            }
            u(byteBuffer, Long.MIN_VALUE);
            return this.f2333S == null;
        }
        C1580a c1580a = this.f2374v;
        if (c1580a.e() && !c1580a.f15726d) {
            c1580a.f15726d = true;
            ((v1.d) c1580a.f15724b.get(0)).d();
        }
        q(Long.MIN_VALUE);
        if (!this.f2374v.d()) {
            return false;
        }
        ByteBuffer byteBuffer2 = this.f2333S;
        return byteBuffer2 == null || !byteBuffer2.hasRemaining();
    }

    public final void d() {
        P p4;
        if (l()) {
            this.H = 0L;
            this.I = 0L;
            this.f2324J = 0L;
            this.f2325K = 0L;
            this.f2356h0 = false;
            this.f2326L = 0;
            this.f2319C = new N(this.f2320D, 0L, 0L);
            this.f2329O = 0L;
            this.f2318B = null;
            this.f2359j.clear();
            this.f2331Q = null;
            this.f2332R = 0;
            this.f2333S = null;
            this.f2337W = false;
            this.f2336V = false;
            this.f2338X = false;
            this.f2322F = null;
            this.f2323G = 0;
            this.f2349e.f2418o = 0L;
            C1580a c1580a = this.f2373u.f2295i;
            this.f2374v = c1580a;
            c1580a.b();
            AudioTrack audioTrack = this.f2357i.f2245c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.f2375w.pause();
            }
            if (m(this.f2375w)) {
                U u4 = this.f2365m;
                u4.getClass();
                u4.b(this.f2375w);
            }
            int i5 = x1.y.f16720a;
            if (i5 < 21 && !this.f2340Z) {
                this.f2342a0 = 0;
            }
            this.f2373u.getClass();
            Object obj = new Object();
            M m2 = this.f2372t;
            if (m2 != null) {
                this.f2373u = m2;
                this.f2372t = null;
            }
            D d5 = this.f2357i;
            d5.d();
            d5.f2245c = null;
            d5.f2248f = null;
            if (i5 >= 24 && (p4 = this.f2378z) != null) {
                p4.c();
                this.f2378z = null;
            }
            AudioTrack audioTrack2 = this.f2375w;
            e0 e0Var = this.f2355h;
            C0032v c0032v = this.f2371s;
            e0Var.d();
            Handler handler = new Handler(Looper.myLooper());
            synchronized (f2314m0) {
                try {
                    if (f2315n0 == null) {
                        f2315n0 = Executors.newSingleThreadExecutor(new ThreadFactoryC1040a("ExoPlayer:AudioTrackReleaseThread", 1));
                    }
                    f2316o0++;
                    f2315n0.execute(new H(audioTrack2, c0032v, handler, obj, e0Var, 0));
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f2375w = null;
        }
        this.f2367o.f2307o = null;
        this.f2366n.f2307o = null;
        this.f2360j0 = 0L;
        this.f2362k0 = 0L;
        Handler handler2 = this.f2364l0;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
    }

    public final C0160n e(C1530q c1530q) {
        int i5;
        boolean booleanValue;
        if (this.f2354g0) {
            return C0160n.f2448d;
        }
        C1518e c1518e = this.f2317A;
        E.v vVar = this.f2369q;
        vVar.getClass();
        c1530q.getClass();
        c1518e.getClass();
        int i6 = x1.y.f16720a;
        if (i6 < 29 || (i5 = c1530q.f15457C) == -1) {
            return C0160n.f2448d;
        }
        Boolean bool = (Boolean) vVar.f1835p;
        if (bool != null) {
            booleanValue = bool.booleanValue();
        } else {
            Context context = (Context) vVar.f1834o;
            if (context != null) {
                AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                if (audioManager != null) {
                    String parameters = audioManager.getParameters("offloadVariableRateSupported");
                    vVar.f1835p = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                } else {
                    vVar.f1835p = Boolean.FALSE;
                }
            } else {
                vVar.f1835p = Boolean.FALSE;
            }
            booleanValue = ((Boolean) vVar.f1835p).booleanValue();
        }
        String str = c1530q.f15478n;
        str.getClass();
        int a5 = u1.M.a(str, c1530q.f15474j);
        if (a5 == 0 || i6 < x1.y.n(a5)) {
            return C0160n.f2448d;
        }
        int p4 = x1.y.p(c1530q.f15456B);
        if (p4 == 0) {
            return C0160n.f2448d;
        }
        try {
            AudioFormat o5 = x1.y.o(i5, p4, a5);
            return i6 >= 31 ? G.a(o5, (AudioAttributes) c1518e.b().f15096a, booleanValue) : F.a(o5, (AudioAttributes) c1518e.b().f15096a, booleanValue);
        } catch (IllegalArgumentException unused) {
            return C0160n.f2448d;
        }
    }

    public final int f(C1530q c1530q) {
        n();
        if (!"audio/raw".equals(c1530q.f15478n)) {
            return this.f2376x.d(this.f2317A, c1530q) != null ? 2 : 0;
        }
        int i5 = c1530q.f15458D;
        if (x1.y.B(i5)) {
            return (i5 == 2 || (this.f2345c && i5 == 4)) ? 2 : 1;
        }
        x1.c.x("DefaultAudioSink", "Invalid PCM encoding: " + i5);
        return 0;
    }

    public final long g() {
        return this.f2373u.f2289c == 0 ? this.H / r0.f2288b : this.I;
    }

    public final long h() {
        M m2 = this.f2373u;
        if (m2.f2289c != 0) {
            return this.f2325K;
        }
        long j5 = this.f2324J;
        long j6 = m2.f2290d;
        int i5 = x1.y.f16720a;
        return ((j5 + j6) - 1) / j6;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0104, code lost:
    
        if (r9.b() == 0) goto L72;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:88:0x017f. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:90:0x0184. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0270  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i(java.nio.ByteBuffer r25, long r26, int r28) {
        /*
            Method dump skipped, instructions count: 1172
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F1.V.i(java.nio.ByteBuffer, long, int):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (r3.f2338X != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j() {
        /*
            r3 = this;
            boolean r0 = r3.l()
            if (r0 == 0) goto L26
            int r0 = x1.y.f16720a
            r1 = 29
            if (r0 < r1) goto L18
            android.media.AudioTrack r0 = r3.f2375w
            boolean r0 = A2.M.x(r0)
            if (r0 == 0) goto L18
            boolean r0 = r3.f2338X
            if (r0 != 0) goto L26
        L18:
            F1.D r0 = r3.f2357i
            long r1 = r3.h()
            boolean r0 = r0.c(r1)
            if (r0 == 0) goto L26
            r0 = 1
            goto L27
        L26:
            r0 = 0
        L27:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: F1.V.j():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v9, types: [F1.W, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean k() {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F1.V.k():boolean");
    }

    public final boolean l() {
        return this.f2375w != null;
    }

    public final void n() {
        Context context;
        C0152f b5;
        C0154h c0154h;
        if (this.f2377y != null || (context = this.f2341a) == null) {
            return;
        }
        this.f2358i0 = Looper.myLooper();
        C0157k c0157k = new C0157k(context, new D1.G(7, this), this.f2317A, this.f2346c0);
        this.f2377y = c0157k;
        if (c0157k.f2443j) {
            b5 = c0157k.f2440g;
            b5.getClass();
        } else {
            c0157k.f2443j = true;
            C0155i c0155i = c0157k.f2439f;
            if (c0155i != null) {
                c0155i.f2429a.registerContentObserver(c0155i.f2430b, false, c0155i);
            }
            int i5 = x1.y.f16720a;
            Handler handler = c0157k.f2436c;
            Context context2 = c0157k.f2434a;
            if (i5 >= 23 && (c0154h = c0157k.f2437d) != null) {
                AbstractC0153g.a(context2, c0154h, handler);
            }
            C0156j c0156j = c0157k.f2438e;
            b5 = C0152f.b(context2, c0156j != null ? context2.registerReceiver(c0156j, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler) : null, c0157k.f2442i, c0157k.f2441h);
            c0157k.f2440g = b5;
        }
        this.f2376x = b5;
    }

    public final void o() {
        this.f2339Y = true;
        if (l()) {
            D d5 = this.f2357i;
            if (d5.f2267y != -9223372036854775807L) {
                d5.f2242J.getClass();
                d5.f2267y = x1.y.F(SystemClock.elapsedRealtime());
            }
            C c5 = d5.f2248f;
            c5.getClass();
            c5.a();
            this.f2375w.play();
        }
    }

    public final void p() {
        if (this.f2337W) {
            return;
        }
        this.f2337W = true;
        long h5 = h();
        D d5 = this.f2357i;
        d5.f2235A = d5.b();
        d5.f2242J.getClass();
        d5.f2267y = x1.y.F(SystemClock.elapsedRealtime());
        d5.f2236B = h5;
        if (m(this.f2375w)) {
            this.f2338X = false;
        }
        this.f2375w.stop();
        this.f2323G = 0;
    }

    public final void q(long j5) {
        ByteBuffer byteBuffer;
        if (!this.f2374v.e()) {
            ByteBuffer byteBuffer2 = this.f2331Q;
            if (byteBuffer2 == null) {
                byteBuffer2 = v1.d.f15732a;
            }
            u(byteBuffer2, j5);
            return;
        }
        while (!this.f2374v.d()) {
            do {
                C1580a c1580a = this.f2374v;
                if (c1580a.e()) {
                    ByteBuffer byteBuffer3 = c1580a.f15725c[c1580a.c()];
                    if (byteBuffer3.hasRemaining()) {
                        byteBuffer = byteBuffer3;
                    } else {
                        c1580a.f(v1.d.f15732a);
                        byteBuffer = c1580a.f15725c[c1580a.c()];
                    }
                } else {
                    byteBuffer = v1.d.f15732a;
                }
                if (byteBuffer.hasRemaining()) {
                    u(byteBuffer, j5);
                } else {
                    ByteBuffer byteBuffer4 = this.f2331Q;
                    if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                        return;
                    }
                    C1580a c1580a2 = this.f2374v;
                    ByteBuffer byteBuffer5 = this.f2331Q;
                    if (c1580a2.e() && !c1580a2.f15726d) {
                        c1580a2.f(byteBuffer5);
                    }
                }
            } while (!byteBuffer.hasRemaining());
            return;
        }
    }

    public final void r() {
        d();
        C0580I listIterator = this.f2351f.listIterator(0);
        while (listIterator.hasNext()) {
            ((v1.d) listIterator.next()).a();
        }
        C0580I listIterator2 = this.f2353g.listIterator(0);
        while (listIterator2.hasNext()) {
            ((v1.d) listIterator2.next()).a();
        }
        C1580a c1580a = this.f2374v;
        if (c1580a != null) {
            c1580a.g();
        }
        this.f2339Y = false;
        this.f2354g0 = false;
    }

    public final void s() {
        if (l()) {
            try {
                this.f2375w.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.f2320D.f15092a).setPitch(this.f2320D.f15093b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e5) {
                x1.c.y("DefaultAudioSink", "Failed to set playback params", e5);
            }
            u1.Q q5 = new u1.Q(this.f2375w.getPlaybackParams().getSpeed(), this.f2375w.getPlaybackParams().getPitch());
            this.f2320D = q5;
            D d5 = this.f2357i;
            d5.f2252j = q5.f15092a;
            C c5 = d5.f2248f;
            if (c5 != null) {
                c5.a();
            }
            d5.d();
        }
    }

    public final boolean t() {
        M m2 = this.f2373u;
        return m2 != null && m2.f2296j && x1.y.f16720a >= 23;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x00ee, code lost:
    
        if (r15 < r14) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(java.nio.ByteBuffer r13, long r14) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F1.V.u(java.nio.ByteBuffer, long):void");
    }
}
