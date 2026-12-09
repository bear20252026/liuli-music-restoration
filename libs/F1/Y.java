package F1;

import A2.C0032v;
import D1.C0122g;
import D1.u0;
import android.content.Context;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import c3.AbstractC0582K;
import c3.f0;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import u1.C1518e;
import u1.C1519f;
import u1.C1529p;
import u1.C1530q;

/* loaded from: classes.dex */
public final class Y extends I1.u implements D1.Y {

    /* renamed from: S0, reason: collision with root package name */
    public final Context f2380S0;

    /* renamed from: T0, reason: collision with root package name */
    public final C0167v f2381T0;

    /* renamed from: U0, reason: collision with root package name */
    public final A f2382U0;
    public int V0;

    /* renamed from: W0, reason: collision with root package name */
    public boolean f2383W0;

    /* renamed from: X0, reason: collision with root package name */
    public boolean f2384X0;

    /* renamed from: Y0, reason: collision with root package name */
    public C1530q f2385Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public C1530q f2386Z0;

    /* renamed from: a1, reason: collision with root package name */
    public long f2387a1;

    /* renamed from: b1, reason: collision with root package name */
    public boolean f2388b1;

    /* renamed from: c1, reason: collision with root package name */
    public boolean f2389c1;

    /* renamed from: d1, reason: collision with root package name */
    public boolean f2390d1;

    /* renamed from: e1, reason: collision with root package name */
    public int f2391e1;

    public Y(Context context, I1.j jVar, I1.v vVar, Handler handler, D1.J j5, V v4) {
        super(1, jVar, vVar, 44100.0f);
        this.f2380S0 = context.getApplicationContext();
        this.f2382U0 = v4;
        this.f2391e1 = -1000;
        this.f2381T0 = new C0167v(handler, j5);
        v4.f2371s = new C0032v(this);
    }

    public final int A0(I1.n nVar, C1530q c1530q) {
        int i5;
        if (!"OMX.google.raw.decoder".equals(nVar.f3154a) || (i5 = x1.y.f16720a) >= 24 || (i5 == 23 && x1.y.D(this.f2380S0))) {
            return c1530q.f15479o;
        }
        return -1;
    }

    public final void B0() {
        long j5;
        ArrayDeque arrayDeque;
        long t4;
        long j6;
        boolean o5 = o();
        V v4 = (V) this.f2382U0;
        if (!v4.l() || v4.f2328N) {
            j5 = Long.MIN_VALUE;
        } else {
            long min = Math.min(v4.f2357i.a(o5), x1.y.J(v4.h(), v4.f2373u.f2291e));
            while (true) {
                arrayDeque = v4.f2359j;
                if (arrayDeque.isEmpty() || min < ((N) arrayDeque.getFirst()).f2301c) {
                    break;
                } else {
                    v4.f2319C = (N) arrayDeque.remove();
                }
            }
            long j7 = min - v4.f2319C.f2301c;
            boolean isEmpty = arrayDeque.isEmpty();
            B2.C c5 = v4.f2343b;
            if (isEmpty) {
                v1.g gVar = (v1.g) c5.f452q;
                if (gVar.b()) {
                    if (gVar.f15775o >= 1024) {
                        long j8 = gVar.f15774n;
                        gVar.f15770j.getClass();
                        long j9 = j8 - ((r3.f15750k * r3.f15741b) * 2);
                        int i5 = gVar.f15768h.f15728a;
                        int i6 = gVar.f15767g.f15728a;
                        j6 = i5 == i6 ? x1.y.L(j7, j9, gVar.f15775o, RoundingMode.FLOOR) : x1.y.L(j7, j9 * i5, gVar.f15775o * i6, RoundingMode.FLOOR);
                    } else {
                        j6 = (long) (gVar.f15763c * j7);
                    }
                    j7 = j6;
                }
                t4 = v4.f2319C.f2300b + j7;
            } else {
                N n5 = (N) arrayDeque.getFirst();
                t4 = n5.f2300b - x1.y.t(v4.f2319C.f2299a.f15092a, n5.f2301c - min);
            }
            long j10 = ((a0) c5.f451p).f2405q;
            j5 = x1.y.J(j10, v4.f2373u.f2291e) + t4;
            long j11 = v4.f2360j0;
            if (j10 > j11) {
                long J4 = x1.y.J(j10 - j11, v4.f2373u.f2291e);
                v4.f2360j0 = j10;
                v4.f2362k0 += J4;
                if (v4.f2364l0 == null) {
                    v4.f2364l0 = new Handler(Looper.myLooper());
                }
                v4.f2364l0.removeCallbacksAndMessages(null);
                v4.f2364l0.postDelayed(new I(0, v4), 100L);
            }
        }
        if (j5 != Long.MIN_VALUE) {
            if (!this.f2388b1) {
                j5 = Math.max(this.f2387a1, j5);
            }
            this.f2387a1 = j5;
            this.f2388b1 = false;
        }
    }

    @Override // I1.u
    public final C0122g H(I1.n nVar, C1530q c1530q, C1530q c1530q2) {
        C0122g b5 = nVar.b(c1530q, c1530q2);
        boolean z4 = this.f3201S == null && u0(c1530q2);
        int i5 = b5.f1575e;
        if (z4) {
            i5 |= 32768;
        }
        if (A0(nVar, c1530q2) > this.V0) {
            i5 |= 64;
        }
        int i6 = i5;
        return new C0122g(nVar.f3154a, c1530q, c1530q2, i6 == 0 ? b5.f1574d : 0, i6);
    }

    @Override // I1.u
    public final float S(float f5, C1530q[] c1530qArr) {
        int i5 = -1;
        for (C1530q c1530q : c1530qArr) {
            int i6 = c1530q.f15457C;
            if (i6 != -1) {
                i5 = Math.max(i5, i6);
            }
        }
        if (i5 == -1) {
            return -1.0f;
        }
        return f5 * i5;
    }

    @Override // I1.u
    public final ArrayList T(I1.v vVar, C1530q c1530q, boolean z4) {
        f0 g5;
        int i5 = 0;
        if (c1530q.f15478n == null) {
            g5 = f0.f8859r;
        } else {
            if (((V) this.f2382U0).f(c1530q) != 0) {
                List e5 = I1.C.e("audio/raw", false, false);
                I1.n nVar = e5.isEmpty() ? null : (I1.n) e5.get(0);
                if (nVar != null) {
                    g5 = AbstractC0582K.p(nVar);
                }
            }
            g5 = I1.C.g(vVar, c1530q, z4, false);
        }
        Pattern pattern = I1.C.f3102a;
        ArrayList arrayList = new ArrayList(g5);
        Collections.sort(arrayList, new I1.w(i5, new D1.G(8, c1530q)));
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d0, code lost:
    
        if ("AXON 7 mini".equals(r2) == false) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0127  */
    @Override // I1.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final I1.i U(I1.n r12, u1.C1530q r13, android.media.MediaCrypto r14, float r15) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F1.Y.U(I1.n, u1.q, android.media.MediaCrypto, float):I1.i");
    }

    @Override // I1.u
    public final void V(C1.g gVar) {
        C1530q c1530q;
        M m2;
        if (x1.y.f16720a < 29 || (c1530q = gVar.f1140p) == null || !Objects.equals(c1530q.f15478n, "audio/opus") || !this.f3230w0) {
            return;
        }
        ByteBuffer byteBuffer = gVar.f1145u;
        byteBuffer.getClass();
        C1530q c1530q2 = gVar.f1140p;
        c1530q2.getClass();
        if (byteBuffer.remaining() == 8) {
            int i5 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            V v4 = (V) this.f2382U0;
            AudioTrack audioTrack = v4.f2375w;
            if (audioTrack == null || !V.m(audioTrack) || (m2 = v4.f2373u) == null || !m2.f2297k) {
                return;
            }
            v4.f2375w.setOffloadDelayPadding(c1530q2.f15459E, i5);
        }
    }

    @Override // D1.AbstractC0120e, D1.p0
    public final void a(int i5, Object obj) {
        A a5 = this.f2382U0;
        if (i5 == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            V v4 = (V) a5;
            if (v4.f2330P != floatValue) {
                v4.f2330P = floatValue;
                if (v4.l()) {
                    if (x1.y.f16720a >= 21) {
                        v4.f2375w.setVolume(v4.f2330P);
                        return;
                    }
                    AudioTrack audioTrack = v4.f2375w;
                    float f5 = v4.f2330P;
                    audioTrack.setStereoVolume(f5, f5);
                    return;
                }
                return;
            }
            return;
        }
        if (i5 == 3) {
            C1518e c1518e = (C1518e) obj;
            c1518e.getClass();
            V v5 = (V) a5;
            if (v5.f2317A.equals(c1518e)) {
                return;
            }
            v5.f2317A = c1518e;
            if (v5.f2348d0) {
                return;
            }
            C0157k c0157k = v5.f2377y;
            if (c0157k != null) {
                c0157k.f2442i = c1518e;
                c0157k.a(C0152f.c(c0157k.f2434a, c1518e, c0157k.f2441h));
            }
            v5.d();
            return;
        }
        if (i5 == 6) {
            C1519f c1519f = (C1519f) obj;
            c1519f.getClass();
            V v6 = (V) a5;
            if (v6.f2344b0.equals(c1519f)) {
                return;
            }
            if (v6.f2375w != null) {
                v6.f2344b0.getClass();
            }
            v6.f2344b0 = c1519f;
            return;
        }
        if (i5 == 12) {
            if (x1.y.f16720a >= 23) {
                X.a(a5, obj);
                return;
            }
            return;
        }
        if (i5 == 16) {
            obj.getClass();
            this.f2391e1 = ((Integer) obj).intValue();
            I1.k kVar = this.f3207Y;
            if (kVar != null && x1.y.f16720a >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.f2391e1));
                kVar.e(bundle);
                return;
            }
            return;
        }
        if (i5 == 9) {
            obj.getClass();
            V v7 = (V) a5;
            v7.f2321E = ((Boolean) obj).booleanValue();
            N n5 = new N(v7.t() ? u1.Q.f15089d : v7.f2320D, -9223372036854775807L, -9223372036854775807L);
            if (v7.l()) {
                v7.f2318B = n5;
                return;
            } else {
                v7.f2319C = n5;
                return;
            }
        }
        if (i5 != 10) {
            if (i5 == 11) {
                this.f3202T = (D1.N) obj;
                return;
            }
            return;
        }
        obj.getClass();
        int intValue = ((Integer) obj).intValue();
        V v8 = (V) a5;
        if (v8.f2342a0 != intValue) {
            v8.f2342a0 = intValue;
            v8.f2340Z = intValue != 0;
            v8.d();
        }
    }

    @Override // I1.u
    public final void a0(Exception exc) {
        x1.c.o("MediaCodecAudioRenderer", "Audio codec error", exc);
        C0167v c0167v = this.f2381T0;
        Handler handler = c0167v.f2475a;
        if (handler != null) {
            handler.post(new RunnableC0163q(c0167v, exc, 0));
        }
    }

    @Override // I1.u
    public final void b0(long j5, long j6, String str) {
        C0167v c0167v = this.f2381T0;
        Handler handler = c0167v.f2475a;
        if (handler != null) {
            handler.post(new r(c0167v, str, j5, j6, 0));
        }
    }

    @Override // I1.u
    public final void c0(String str) {
        C0167v c0167v = this.f2381T0;
        Handler handler = c0167v.f2475a;
        if (handler != null) {
            handler.post(new D1.A(c0167v, 3, str));
        }
    }

    @Override // D1.Y
    public final void d(u1.Q q5) {
        V v4 = (V) this.f2382U0;
        v4.getClass();
        v4.f2320D = new u1.Q(x1.y.h(q5.f15092a, 0.1f, 8.0f), x1.y.h(q5.f15093b, 0.1f, 8.0f));
        if (v4.t()) {
            v4.s();
            return;
        }
        N n5 = new N(q5, -9223372036854775807L, -9223372036854775807L);
        if (v4.l()) {
            v4.f2318B = n5;
        } else {
            v4.f2319C = n5;
        }
    }

    @Override // I1.u
    public final C0122g d0(E.v vVar) {
        C1530q c1530q = (C1530q) vVar.f1835p;
        c1530q.getClass();
        this.f2385Y0 = c1530q;
        C0122g d02 = super.d0(vVar);
        C0167v c0167v = this.f2381T0;
        Handler handler = c0167v.f2475a;
        if (handler != null) {
            handler.post(new D1.b0(c0167v, c1530q, d02, 3));
        }
        return d02;
    }

    @Override // I1.u
    public final void e0(C1530q c1530q, MediaFormat mediaFormat) {
        int i5;
        C1530q c1530q2 = this.f2386Z0;
        boolean z4 = true;
        int[] iArr = null;
        if (c1530q2 != null) {
            c1530q = c1530q2;
        } else if (this.f3207Y != null) {
            mediaFormat.getClass();
            int u4 = "audio/raw".equals(c1530q.f15478n) ? c1530q.f15458D : (x1.y.f16720a < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? x1.y.u(mediaFormat.getInteger("v-bits-per-sample")) : 2 : mediaFormat.getInteger("pcm-encoding");
            C1529p c1529p = new C1529p();
            c1529p.f15406m = u1.M.i("audio/raw");
            c1529p.f15388C = u4;
            c1529p.f15389D = c1530q.f15459E;
            c1529p.f15390E = c1530q.f15460F;
            c1529p.f15403j = c1530q.f15475k;
            c1529p.f15404k = c1530q.f15476l;
            c1529p.f15394a = c1530q.f15465a;
            c1529p.f15395b = c1530q.f15466b;
            c1529p.f15396c = AbstractC0582K.k(c1530q.f15467c);
            c1529p.f15397d = c1530q.f15468d;
            c1529p.f15398e = c1530q.f15469e;
            c1529p.f15399f = c1530q.f15470f;
            c1529p.f15386A = mediaFormat.getInteger("channel-count");
            c1529p.f15387B = mediaFormat.getInteger("sample-rate");
            C1530q c1530q3 = new C1530q(c1529p);
            boolean z5 = this.f2383W0;
            int i6 = c1530q3.f15456B;
            if (z5 && i6 == 6 && (i5 = c1530q.f15456B) < 6) {
                iArr = new int[i5];
                for (int i7 = 0; i7 < i5; i7++) {
                    iArr[i7] = i7;
                }
            } else if (this.f2384X0) {
                if (i6 == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i6 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i6 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i6 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i6 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
            c1530q = c1530q3;
        }
        try {
            int i8 = x1.y.f16720a;
            A a5 = this.f2382U0;
            if (i8 >= 29) {
                if (this.f3230w0) {
                    u0 u0Var = this.f1543q;
                    u0Var.getClass();
                    if (u0Var.f1734a != 0) {
                        u0 u0Var2 = this.f1543q;
                        u0Var2.getClass();
                        int i9 = u0Var2.f1734a;
                        V v4 = (V) a5;
                        v4.getClass();
                        if (i8 < 29) {
                            z4 = false;
                        }
                        x1.c.i(z4);
                        v4.f2363l = i9;
                    }
                }
                V v5 = (V) a5;
                v5.getClass();
                if (i8 < 29) {
                    z4 = false;
                }
                x1.c.i(z4);
                v5.f2363l = 0;
            }
            ((V) a5).b(c1530q, iArr);
        } catch (C0168w e5) {
            throw e(e5, e5.f2477n, false, 5001);
        }
    }

    @Override // I1.u
    public final void f0() {
        this.f2382U0.getClass();
    }

    @Override // I1.u
    public final void h0() {
        ((V) this.f2382U0).f2327M = true;
    }

    @Override // D1.AbstractC0120e
    public final D1.Y i() {
        return this;
    }

    @Override // D1.Y
    public final u1.Q j() {
        return ((V) this.f2382U0).f2320D;
    }

    @Override // D1.Y
    public final boolean k() {
        boolean z4 = this.f2390d1;
        this.f2390d1 = false;
        return z4;
    }

    @Override // D1.Y
    public final long l() {
        if (this.f1547u == 2) {
            B0();
        }
        return this.f2387a1;
    }

    @Override // I1.u
    public final boolean l0(long j5, long j6, I1.k kVar, ByteBuffer byteBuffer, int i5, int i6, int i7, long j7, boolean z4, boolean z5, C1530q c1530q) {
        int i8;
        int i9;
        byteBuffer.getClass();
        if (this.f2386Z0 != null && (i6 & 2) != 0) {
            kVar.getClass();
            kVar.j(i5, false);
            return true;
        }
        A a5 = this.f2382U0;
        if (z4) {
            if (kVar != null) {
                kVar.j(i5, false);
            }
            this.f3193N0.f1559f += i7;
            ((V) a5).f2327M = true;
            return true;
        }
        try {
            if (!((V) a5).i(byteBuffer, j7, i7)) {
                return false;
            }
            if (kVar != null) {
                kVar.j(i5, false);
            }
            this.f3193N0.f1558e += i7;
            return true;
        } catch (C0169x e5) {
            C1530q c1530q2 = this.f2385Y0;
            if (this.f3230w0) {
                u0 u0Var = this.f1543q;
                u0Var.getClass();
                if (u0Var.f1734a != 0) {
                    i9 = 5004;
                    throw e(e5, c1530q2, e5.f2479o, i9);
                }
            }
            i9 = 5001;
            throw e(e5, c1530q2, e5.f2479o, i9);
        } catch (C0171z e6) {
            if (this.f3230w0) {
                u0 u0Var2 = this.f1543q;
                u0Var2.getClass();
                if (u0Var2.f1734a != 0) {
                    i8 = 5003;
                    throw e(e6, c1530q, e6.f2481o, i8);
                }
            }
            i8 = 5002;
            throw e(e6, c1530q, e6.f2481o, i8);
        }
    }

    @Override // D1.AbstractC0120e
    public final String m() {
        return "MediaCodecAudioRenderer";
    }

    @Override // D1.AbstractC0120e
    public final boolean o() {
        if (this.f3185J0) {
            V v4 = (V) this.f2382U0;
            if (!v4.l() || (v4.f2336V && !v4.j())) {
                return true;
            }
        }
        return false;
    }

    @Override // I1.u
    public final void o0() {
        try {
            V v4 = (V) this.f2382U0;
            if (!v4.f2336V && v4.l() && v4.c()) {
                v4.p();
                v4.f2336V = true;
            }
        } catch (C0171z e5) {
            throw e(e5, e5.f2482p, e5.f2481o, this.f3230w0 ? 5003 : 5002);
        }
    }

    @Override // I1.u, D1.AbstractC0120e
    public final boolean q() {
        return ((V) this.f2382U0).j() || super.q();
    }

    @Override // I1.u, D1.AbstractC0120e
    public final void r() {
        C0167v c0167v = this.f2381T0;
        this.f2389c1 = true;
        this.f2385Y0 = null;
        try {
            ((V) this.f2382U0).d();
            try {
                super.r();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.r();
                throw th;
            } finally {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, D1.f] */
    @Override // D1.AbstractC0120e
    public final void s(boolean z4, boolean z5) {
        ?? obj = new Object();
        this.f3193N0 = obj;
        C0167v c0167v = this.f2381T0;
        Handler handler = c0167v.f2475a;
        if (handler != null) {
            handler.post(new RunnableC0161o(c0167v, obj, 0));
        }
        u0 u0Var = this.f1543q;
        u0Var.getClass();
        boolean z6 = u0Var.f1735b;
        A a5 = this.f2382U0;
        if (z6) {
            V v4 = (V) a5;
            v4.getClass();
            x1.c.i(x1.y.f16720a >= 21);
            x1.c.i(v4.f2340Z);
            if (!v4.f2348d0) {
                v4.f2348d0 = true;
                v4.d();
            }
        } else {
            V v5 = (V) a5;
            if (v5.f2348d0) {
                v5.f2348d0 = false;
                v5.d();
            }
        }
        E1.l lVar = this.f1545s;
        lVar.getClass();
        V v6 = (V) a5;
        v6.f2370r = lVar;
        x1.t tVar = this.f1546t;
        tVar.getClass();
        v6.f2357i.f2242J = tVar;
    }

    @Override // I1.u, D1.AbstractC0120e
    public final void t(long j5, boolean z4) {
        super.t(j5, z4);
        ((V) this.f2382U0).d();
        this.f2387a1 = j5;
        this.f2390d1 = false;
        this.f2388b1 = true;
    }

    @Override // D1.AbstractC0120e
    public final void u() {
        C0154h c0154h;
        C0157k c0157k = ((V) this.f2382U0).f2377y;
        if (c0157k == null || !c0157k.f2443j) {
            return;
        }
        c0157k.f2440g = null;
        int i5 = x1.y.f16720a;
        Context context = c0157k.f2434a;
        if (i5 >= 23 && (c0154h = c0157k.f2437d) != null) {
            AbstractC0153g.b(context, c0154h);
        }
        C0156j c0156j = c0157k.f2438e;
        if (c0156j != null) {
            context.unregisterReceiver(c0156j);
        }
        C0155i c0155i = c0157k.f2439f;
        if (c0155i != null) {
            c0155i.f2429a.unregisterContentObserver(c0155i);
        }
        c0157k.f2443j = false;
    }

    @Override // I1.u
    public final boolean u0(C1530q c1530q) {
        u0 u0Var = this.f1543q;
        u0Var.getClass();
        if (u0Var.f1734a != 0) {
            int z02 = z0(c1530q);
            if ((z02 & 512) != 0) {
                u0 u0Var2 = this.f1543q;
                u0Var2.getClass();
                if (u0Var2.f1734a == 2 || (z02 & 1024) != 0 || (c1530q.f15459E == 0 && c1530q.f15460F == 0)) {
                    return true;
                }
            }
        }
        return ((V) this.f2382U0).f(c1530q) != 0;
    }

    @Override // D1.AbstractC0120e
    public final void v() {
        A a5 = this.f2382U0;
        this.f2390d1 = false;
        try {
            try {
                J();
                n0();
                G1.i iVar = this.f3201S;
                if (iVar != null) {
                    iVar.c(null);
                }
                this.f3201S = null;
            } catch (Throwable th) {
                G1.i iVar2 = this.f3201S;
                if (iVar2 != null) {
                    iVar2.c(null);
                }
                this.f3201S = null;
                throw th;
            }
        } finally {
            if (this.f2389c1) {
                this.f2389c1 = false;
                ((V) a5).r();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        if ((r6.isEmpty() ? null : (I1.n) r6.get(0)) != null) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0120  */
    @Override // I1.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int v0(I1.v r17, u1.C1530q r18) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F1.Y.v0(I1.v, u1.q):int");
    }

    @Override // D1.AbstractC0120e
    public final void w() {
        ((V) this.f2382U0).o();
    }

    @Override // D1.AbstractC0120e
    public final void x() {
        B0();
        V v4 = (V) this.f2382U0;
        v4.f2339Y = false;
        if (v4.l()) {
            D d5 = v4.f2357i;
            d5.d();
            if (d5.f2267y == -9223372036854775807L) {
                C c5 = d5.f2248f;
                c5.getClass();
                c5.a();
            } else {
                d5.f2235A = d5.b();
                if (!V.m(v4.f2375w)) {
                    return;
                }
            }
            v4.f2375w.pause();
        }
    }

    public final int z0(C1530q c1530q) {
        C0160n e5 = ((V) this.f2382U0).e(c1530q);
        if (!e5.f2449a) {
            return 0;
        }
        int i5 = e5.f2450b ? 1536 : 512;
        return e5.f2451c ? i5 | 2048 : i5;
    }
}
