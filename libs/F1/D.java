package F1;

import A2.C0032v;
import android.media.AudioTrack;
import android.os.SystemClock;
import java.lang.reflect.Method;
import java.math.RoundingMode;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: A, reason: collision with root package name */
    public long f2235A;

    /* renamed from: B, reason: collision with root package name */
    public long f2236B;

    /* renamed from: C, reason: collision with root package name */
    public long f2237C;

    /* renamed from: D, reason: collision with root package name */
    public long f2238D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f2239E;

    /* renamed from: F, reason: collision with root package name */
    public long f2240F;

    /* renamed from: G, reason: collision with root package name */
    public long f2241G;
    public boolean H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public x1.t f2242J;

    /* renamed from: a, reason: collision with root package name */
    public final C0032v f2243a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f2244b;

    /* renamed from: c, reason: collision with root package name */
    public AudioTrack f2245c;

    /* renamed from: d, reason: collision with root package name */
    public int f2246d;

    /* renamed from: e, reason: collision with root package name */
    public int f2247e;

    /* renamed from: f, reason: collision with root package name */
    public C f2248f;

    /* renamed from: g, reason: collision with root package name */
    public int f2249g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f2250h;

    /* renamed from: i, reason: collision with root package name */
    public long f2251i;

    /* renamed from: j, reason: collision with root package name */
    public float f2252j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2253k;

    /* renamed from: l, reason: collision with root package name */
    public long f2254l;

    /* renamed from: m, reason: collision with root package name */
    public long f2255m;

    /* renamed from: n, reason: collision with root package name */
    public Method f2256n;

    /* renamed from: o, reason: collision with root package name */
    public long f2257o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2258p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2259q;

    /* renamed from: r, reason: collision with root package name */
    public long f2260r;

    /* renamed from: s, reason: collision with root package name */
    public long f2261s;

    /* renamed from: t, reason: collision with root package name */
    public long f2262t;

    /* renamed from: u, reason: collision with root package name */
    public long f2263u;

    /* renamed from: v, reason: collision with root package name */
    public long f2264v;

    /* renamed from: w, reason: collision with root package name */
    public int f2265w;

    /* renamed from: x, reason: collision with root package name */
    public int f2266x;

    /* renamed from: y, reason: collision with root package name */
    public long f2267y;

    /* renamed from: z, reason: collision with root package name */
    public long f2268z;

    public D(C0032v c0032v) {
        this.f2243a = c0032v;
        try {
            this.f2256n = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f2244b = new long[10];
        this.f2242J = x1.t.f16712a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0249 A[Catch: Exception -> 0x0262, TRY_LEAVE, TryCatch #0 {Exception -> 0x0262, blocks: (B:69:0x0220, B:71:0x0249), top: B:68:0x0220 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long a(boolean r30) {
        /*
            Method dump skipped, instructions count: 845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F1.D.a(boolean):long");
    }

    public final long b() {
        this.f2242J.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f2267y != -9223372036854775807L) {
            AudioTrack audioTrack = this.f2245c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 2) {
                return this.f2235A;
            }
            return Math.min(this.f2236B, this.f2235A + x1.y.L(x1.y.t(this.f2252j, x1.y.F(elapsedRealtime) - this.f2267y), this.f2249g, 1000000L, RoundingMode.CEILING));
        }
        if (elapsedRealtime - this.f2261s >= 5) {
            AudioTrack audioTrack2 = this.f2245c;
            audioTrack2.getClass();
            int playState = audioTrack2.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = audioTrack2.getPlaybackHeadPosition() & 4294967295L;
                if (this.f2250h) {
                    if (playState == 2 && playbackHeadPosition == 0) {
                        this.f2264v = this.f2262t;
                    }
                    playbackHeadPosition += this.f2264v;
                }
                if (x1.y.f16720a <= 29) {
                    if (playbackHeadPosition != 0 || this.f2262t <= 0 || playState != 3) {
                        this.f2268z = -9223372036854775807L;
                    } else if (this.f2268z == -9223372036854775807L) {
                        this.f2268z = elapsedRealtime;
                    }
                }
                long j5 = this.f2262t;
                if (j5 > playbackHeadPosition) {
                    if (this.H) {
                        this.I += j5;
                        this.H = false;
                    } else {
                        this.f2263u++;
                    }
                }
                this.f2262t = playbackHeadPosition;
            }
            this.f2261s = elapsedRealtime;
        }
        return this.f2262t + this.I + (this.f2263u << 32);
    }

    public final boolean c(long j5) {
        long a5 = a(false);
        int i5 = this.f2249g;
        int i6 = x1.y.f16720a;
        if (j5 <= x1.y.L(a5, i5, 1000000L, RoundingMode.CEILING)) {
            if (!this.f2250h) {
                return false;
            }
            AudioTrack audioTrack = this.f2245c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() != 2 || b() != 0) {
                return false;
            }
        }
        return true;
    }

    public final void d() {
        this.f2254l = 0L;
        this.f2266x = 0;
        this.f2265w = 0;
        this.f2255m = 0L;
        this.f2238D = 0L;
        this.f2241G = 0L;
        this.f2253k = false;
    }
}
