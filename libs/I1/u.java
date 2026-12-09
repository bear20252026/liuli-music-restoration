package I1;

import D1.AbstractC0120e;
import D1.C0121f;
import D1.C0122g;
import D1.C0128m;
import D1.N;
import F1.Z;
import K1.X;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import u1.C1530q;

/* loaded from: classes.dex */
public abstract class u extends AbstractC0120e {

    /* renamed from: R0, reason: collision with root package name */
    public static final byte[] f3172R0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public int A0;

    /* renamed from: B0, reason: collision with root package name */
    public int f3173B0;

    /* renamed from: C0, reason: collision with root package name */
    public int f3174C0;

    /* renamed from: D0, reason: collision with root package name */
    public boolean f3175D0;

    /* renamed from: E, reason: collision with root package name */
    public final j f3176E;

    /* renamed from: E0, reason: collision with root package name */
    public boolean f3177E0;

    /* renamed from: F, reason: collision with root package name */
    public final v f3178F;

    /* renamed from: F0, reason: collision with root package name */
    public boolean f3179F0;

    /* renamed from: G, reason: collision with root package name */
    public final boolean f3180G;

    /* renamed from: G0, reason: collision with root package name */
    public long f3181G0;
    public final float H;

    /* renamed from: H0, reason: collision with root package name */
    public long f3182H0;
    public final C1.g I;

    /* renamed from: I0, reason: collision with root package name */
    public boolean f3183I0;

    /* renamed from: J, reason: collision with root package name */
    public final C1.g f3184J;

    /* renamed from: J0, reason: collision with root package name */
    public boolean f3185J0;

    /* renamed from: K, reason: collision with root package name */
    public final C1.g f3186K;

    /* renamed from: K0, reason: collision with root package name */
    public boolean f3187K0;

    /* renamed from: L, reason: collision with root package name */
    public final g f3188L;

    /* renamed from: L0, reason: collision with root package name */
    public boolean f3189L0;

    /* renamed from: M, reason: collision with root package name */
    public final MediaCodec.BufferInfo f3190M;

    /* renamed from: M0, reason: collision with root package name */
    public C0128m f3191M0;

    /* renamed from: N, reason: collision with root package name */
    public final ArrayDeque f3192N;

    /* renamed from: N0, reason: collision with root package name */
    public C0121f f3193N0;

    /* renamed from: O, reason: collision with root package name */
    public final Z f3194O;

    /* renamed from: O0, reason: collision with root package name */
    public t f3195O0;

    /* renamed from: P, reason: collision with root package name */
    public C1530q f3196P;

    /* renamed from: P0, reason: collision with root package name */
    public long f3197P0;

    /* renamed from: Q, reason: collision with root package name */
    public C1530q f3198Q;

    /* renamed from: Q0, reason: collision with root package name */
    public boolean f3199Q0;

    /* renamed from: R, reason: collision with root package name */
    public G1.i f3200R;

    /* renamed from: S, reason: collision with root package name */
    public G1.i f3201S;

    /* renamed from: T, reason: collision with root package name */
    public N f3202T;

    /* renamed from: U, reason: collision with root package name */
    public MediaCrypto f3203U;

    /* renamed from: V, reason: collision with root package name */
    public final long f3204V;

    /* renamed from: W, reason: collision with root package name */
    public float f3205W;

    /* renamed from: X, reason: collision with root package name */
    public float f3206X;

    /* renamed from: Y, reason: collision with root package name */
    public k f3207Y;

    /* renamed from: Z, reason: collision with root package name */
    public C1530q f3208Z;

    /* renamed from: a0, reason: collision with root package name */
    public MediaFormat f3209a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f3210b0;

    /* renamed from: c0, reason: collision with root package name */
    public float f3211c0;

    /* renamed from: d0, reason: collision with root package name */
    public ArrayDeque f3212d0;

    /* renamed from: e0, reason: collision with root package name */
    public r f3213e0;

    /* renamed from: f0, reason: collision with root package name */
    public n f3214f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f3215g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f3216h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f3217i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f3218j0;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f3219k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f3220l0;

    /* renamed from: m0, reason: collision with root package name */
    public boolean f3221m0;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f3222n0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f3223o0;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f3224p0;

    /* renamed from: q0, reason: collision with root package name */
    public long f3225q0;

    /* renamed from: r0, reason: collision with root package name */
    public int f3226r0;

    /* renamed from: s0, reason: collision with root package name */
    public int f3227s0;

    /* renamed from: t0, reason: collision with root package name */
    public ByteBuffer f3228t0;

    /* renamed from: u0, reason: collision with root package name */
    public boolean f3229u0;
    public boolean v0;

    /* renamed from: w0, reason: collision with root package name */
    public boolean f3230w0;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f3231x0;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f3232y0;

    /* renamed from: z0, reason: collision with root package name */
    public boolean f3233z0;

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, D1.f] */
    /* JADX WARN: Type inference failed for: r4v4, types: [I1.g, C1.g] */
    /* JADX WARN: Type inference failed for: r4v6, types: [F1.Z, java.lang.Object] */
    public u(int i5, j jVar, v vVar, float f5) {
        super(i5);
        this.f3176E = jVar;
        vVar.getClass();
        this.f3178F = vVar;
        this.f3180G = false;
        this.H = f5;
        this.I = new C1.g(0);
        this.f3184J = new C1.g(0);
        this.f3186K = new C1.g(2);
        ?? gVar = new C1.g(2);
        gVar.f3146z = 32;
        this.f3188L = gVar;
        this.f3190M = new MediaCodec.BufferInfo();
        this.f3205W = 1.0f;
        this.f3206X = 1.0f;
        this.f3204V = -9223372036854775807L;
        this.f3192N = new ArrayDeque();
        this.f3195O0 = t.f3167e;
        gVar.g(0);
        gVar.f1142r.order(ByteOrder.nativeOrder());
        ?? obj = new Object();
        obj.f2394a = v1.d.f15732a;
        obj.f2396c = 0;
        obj.f2395b = 2;
        this.f3194O = obj;
        this.f3211c0 = -1.0f;
        this.f3215g0 = 0;
        this.A0 = 0;
        this.f3226r0 = -1;
        this.f3227s0 = -1;
        this.f3225q0 = -9223372036854775807L;
        this.f3181G0 = -9223372036854775807L;
        this.f3182H0 = -9223372036854775807L;
        this.f3197P0 = -9223372036854775807L;
        this.f3173B0 = 0;
        this.f3174C0 = 0;
        this.f3193N0 = new Object();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0075 A[LOOP:1: B:33:0x0050->B:42:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076 A[EDGE_INSN: B:43:0x0076->B:44:0x0076 BREAK  A[LOOP:1: B:33:0x0050->B:42:0x0075], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0096 A[LOOP:2: B:45:0x0076->B:54:0x0096, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097 A[EDGE_INSN: B:55:0x0097->B:56:0x0097 BREAK  A[LOOP:2: B:45:0x0076->B:54:0x0096], SYNTHETIC] */
    @Override // D1.AbstractC0120e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A(long r12, long r14) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.u.A(long, long):void");
    }

    @Override // D1.AbstractC0120e
    public void D(float f5, float f6) {
        this.f3205W = f5;
        this.f3206X = f6;
        w0(this.f3208Z);
    }

    @Override // D1.AbstractC0120e
    public final int E(C1530q c1530q) {
        try {
            return v0(this.f3178F, c1530q);
        } catch (y e5) {
            throw c(e5, c1530q);
        }
    }

    @Override // D1.AbstractC0120e
    public final int F() {
        return 8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0320, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0326, code lost:
    
        r26.f3231x0 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0322 A[LOOP:0: B:23:0x0096->B:120:0x0322, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0320 A[EDGE_INSN: B:121:0x0320->B:103:0x0320 BREAK  A[LOOP:0: B:23:0x0096->B:120:0x0322], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean G(long r27, long r29) {
        /*
            Method dump skipped, instructions count: 842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.u.G(long, long):boolean");
    }

    public abstract C0122g H(n nVar, C1530q c1530q, C1530q c1530q2);

    public m I(IllegalStateException illegalStateException, n nVar) {
        return new m(illegalStateException, nVar);
    }

    public final void J() {
        this.f3232y0 = false;
        this.f3188L.e();
        this.f3186K.e();
        this.f3231x0 = false;
        this.f3230w0 = false;
        Z z4 = this.f3194O;
        z4.getClass();
        z4.f2394a = v1.d.f15732a;
        z4.f2396c = 0;
        z4.f2395b = 2;
    }

    public final boolean K() {
        if (this.f3175D0) {
            this.f3173B0 = 1;
            if (this.f3217i0 || this.f3219k0) {
                this.f3174C0 = 3;
                return false;
            }
            this.f3174C0 = 2;
        } else {
            x0();
        }
        return true;
    }

    public final boolean L(long j5, long j6) {
        boolean z4;
        boolean z5;
        MediaCodec.BufferInfo bufferInfo;
        boolean l02;
        int g5;
        k kVar = this.f3207Y;
        kVar.getClass();
        boolean z6 = this.f3227s0 >= 0;
        MediaCodec.BufferInfo bufferInfo2 = this.f3190M;
        if (!z6) {
            if (this.f3220l0 && this.f3177E0) {
                try {
                    g5 = kVar.g(bufferInfo2);
                } catch (IllegalStateException unused) {
                    k0();
                    if (this.f3185J0) {
                        n0();
                    }
                    return false;
                }
            } else {
                g5 = kVar.g(bufferInfo2);
            }
            if (g5 < 0) {
                if (g5 != -2) {
                    if (this.f3224p0 && (this.f3183I0 || this.f3173B0 == 2)) {
                        k0();
                    }
                    return false;
                }
                this.f3179F0 = true;
                k kVar2 = this.f3207Y;
                kVar2.getClass();
                MediaFormat o5 = kVar2.o();
                if (this.f3215g0 != 0 && o5.getInteger("width") == 32 && o5.getInteger("height") == 32) {
                    this.f3223o0 = true;
                } else {
                    this.f3209a0 = o5;
                    this.f3210b0 = true;
                }
                return true;
            }
            if (this.f3223o0) {
                this.f3223o0 = false;
                kVar.j(g5, false);
                return true;
            }
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                k0();
                return false;
            }
            this.f3227s0 = g5;
            ByteBuffer s5 = kVar.s(g5);
            this.f3228t0 = s5;
            if (s5 != null) {
                s5.position(bufferInfo2.offset);
                this.f3228t0.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f3221m0 && bufferInfo2.presentationTimeUs == 0 && (bufferInfo2.flags & 4) != 0 && this.f3181G0 != -9223372036854775807L) {
                bufferInfo2.presentationTimeUs = this.f3182H0;
            }
            long j7 = bufferInfo2.presentationTimeUs;
            this.f3229u0 = j7 < this.f1551y;
            long j8 = this.f3182H0;
            this.v0 = j8 != -9223372036854775807L && j8 <= j7;
            y0(j7);
        }
        if (this.f3220l0 && this.f3177E0) {
            try {
                ByteBuffer byteBuffer = this.f3228t0;
                int i5 = this.f3227s0;
                int i6 = bufferInfo2.flags;
                long j9 = bufferInfo2.presentationTimeUs;
                boolean z7 = this.f3229u0;
                boolean z8 = this.v0;
                C1530q c1530q = this.f3198Q;
                c1530q.getClass();
                z4 = true;
                z5 = false;
                try {
                    l02 = l0(j5, j6, kVar, byteBuffer, i5, i6, 1, j9, z7, z8, c1530q);
                    bufferInfo = bufferInfo2;
                } catch (IllegalStateException unused2) {
                    k0();
                    if (this.f3185J0) {
                        n0();
                    }
                    return z5;
                }
            } catch (IllegalStateException unused3) {
                z5 = false;
            }
        } else {
            z4 = true;
            z5 = false;
            ByteBuffer byteBuffer2 = this.f3228t0;
            int i7 = this.f3227s0;
            int i8 = bufferInfo2.flags;
            long j10 = bufferInfo2.presentationTimeUs;
            boolean z9 = this.f3229u0;
            boolean z10 = this.v0;
            C1530q c1530q2 = this.f3198Q;
            c1530q2.getClass();
            bufferInfo = bufferInfo2;
            l02 = l0(j5, j6, kVar, byteBuffer2, i7, i8, 1, j10, z9, z10, c1530q2);
        }
        if (l02) {
            g0(bufferInfo.presentationTimeUs);
            boolean z11 = (bufferInfo.flags & 4) != 0 ? z4 : z5;
            this.f3227s0 = -1;
            this.f3228t0 = null;
            if (!z11) {
                return z4;
            }
            k0();
        }
        return z5;
    }

    public final boolean M() {
        k kVar = this.f3207Y;
        if (kVar == null || this.f3173B0 == 2 || this.f3183I0) {
            return false;
        }
        int i5 = this.f3226r0;
        C1.g gVar = this.f3184J;
        if (i5 < 0) {
            int u4 = kVar.u();
            this.f3226r0 = u4;
            if (u4 < 0) {
                return false;
            }
            gVar.f1142r = kVar.q(u4);
            gVar.e();
        }
        if (this.f3173B0 == 1) {
            if (!this.f3224p0) {
                this.f3177E0 = true;
                kVar.b(this.f3226r0, 0, 4, 0L);
                this.f3226r0 = -1;
                gVar.f1142r = null;
            }
            this.f3173B0 = 2;
            return false;
        }
        if (this.f3222n0) {
            this.f3222n0 = false;
            ByteBuffer byteBuffer = gVar.f1142r;
            byteBuffer.getClass();
            byteBuffer.put(f3172R0);
            kVar.b(this.f3226r0, 38, 0, 0L);
            this.f3226r0 = -1;
            gVar.f1142r = null;
            this.f3175D0 = true;
            return true;
        }
        if (this.A0 == 1) {
            int i6 = 0;
            while (true) {
                C1530q c1530q = this.f3208Z;
                c1530q.getClass();
                if (i6 >= c1530q.f15481q.size()) {
                    break;
                }
                byte[] bArr = (byte[]) this.f3208Z.f15481q.get(i6);
                ByteBuffer byteBuffer2 = gVar.f1142r;
                byteBuffer2.getClass();
                byteBuffer2.put(bArr);
                i6++;
            }
            this.A0 = 2;
        }
        ByteBuffer byteBuffer3 = gVar.f1142r;
        byteBuffer3.getClass();
        int position = byteBuffer3.position();
        E.v vVar = this.f1542p;
        vVar.o();
        try {
            int z4 = z(vVar, gVar, 0);
            if (z4 == -3) {
                if (n()) {
                    this.f3182H0 = this.f3181G0;
                }
                return false;
            }
            if (z4 == -5) {
                if (this.A0 == 2) {
                    gVar.e();
                    this.A0 = 1;
                }
                d0(vVar);
                return true;
            }
            if (gVar.c(4)) {
                this.f3182H0 = this.f3181G0;
                if (this.A0 == 2) {
                    gVar.e();
                    this.A0 = 1;
                }
                this.f3183I0 = true;
                if (!this.f3175D0) {
                    k0();
                    return false;
                }
                try {
                    if (!this.f3224p0) {
                        this.f3177E0 = true;
                        kVar.b(this.f3226r0, 0, 4, 0L);
                        this.f3226r0 = -1;
                        gVar.f1142r = null;
                    }
                    return false;
                } catch (MediaCodec.CryptoException e5) {
                    throw e(e5, this.f3196P, false, x1.y.r(e5.getErrorCode()));
                }
            }
            if (!this.f3175D0 && !gVar.c(1)) {
                gVar.e();
                if (this.A0 == 2) {
                    this.A0 = 1;
                }
                return true;
            }
            boolean c5 = gVar.c(1073741824);
            if (c5) {
                C1.c cVar = gVar.f1141q;
                if (position == 0) {
                    cVar.getClass();
                } else {
                    if (cVar.f1133d == null) {
                        int[] iArr = new int[1];
                        cVar.f1133d = iArr;
                        cVar.f1138i.numBytesOfClearData = iArr;
                    }
                    int[] iArr2 = cVar.f1133d;
                    iArr2[0] = iArr2[0] + position;
                }
            }
            if (this.f3216h0 && !c5) {
                ByteBuffer byteBuffer4 = gVar.f1142r;
                byteBuffer4.getClass();
                int position2 = byteBuffer4.position();
                int i7 = 0;
                int i8 = 0;
                while (true) {
                    int i9 = i7 + 1;
                    if (i9 >= position2) {
                        byteBuffer4.clear();
                        break;
                    }
                    int i10 = byteBuffer4.get(i7) & 255;
                    if (i8 == 3) {
                        if (i10 == 1 && (byteBuffer4.get(i9) & 31) == 7) {
                            ByteBuffer duplicate = byteBuffer4.duplicate();
                            duplicate.position(i7 - 3);
                            duplicate.limit(position2);
                            byteBuffer4.position(0);
                            byteBuffer4.put(duplicate);
                            break;
                        }
                    } else if (i10 == 0) {
                        i8++;
                    }
                    if (i10 != 0) {
                        i8 = 0;
                    }
                    i7 = i9;
                }
                ByteBuffer byteBuffer5 = gVar.f1142r;
                byteBuffer5.getClass();
                if (byteBuffer5.position() == 0) {
                    return true;
                }
                this.f3216h0 = false;
            }
            long j5 = gVar.f1144t;
            if (this.f3187K0) {
                ArrayDeque arrayDeque = this.f3192N;
                if (arrayDeque.isEmpty()) {
                    J0.g gVar2 = this.f3195O0.f3171d;
                    C1530q c1530q2 = this.f3196P;
                    c1530q2.getClass();
                    gVar2.a(j5, c1530q2);
                } else {
                    J0.g gVar3 = ((t) arrayDeque.peekLast()).f3171d;
                    C1530q c1530q3 = this.f3196P;
                    c1530q3.getClass();
                    gVar3.a(j5, c1530q3);
                }
                this.f3187K0 = false;
            }
            this.f3181G0 = Math.max(this.f3181G0, j5);
            if (n() || gVar.c(536870912)) {
                this.f3182H0 = this.f3181G0;
            }
            gVar.i();
            if (gVar.c(268435456)) {
                V(gVar);
            }
            i0(gVar);
            int Q4 = Q(gVar);
            try {
                if (c5) {
                    kVar.f(this.f3226r0, gVar.f1141q, j5, Q4);
                } else {
                    int i11 = this.f3226r0;
                    ByteBuffer byteBuffer6 = gVar.f1142r;
                    byteBuffer6.getClass();
                    kVar.b(i11, byteBuffer6.limit(), Q4, j5);
                }
                this.f3226r0 = -1;
                gVar.f1142r = null;
                this.f3175D0 = true;
                this.A0 = 0;
                this.f3193N0.f1556c++;
                return true;
            } catch (MediaCodec.CryptoException e6) {
                throw e(e6, this.f3196P, false, x1.y.r(e6.getErrorCode()));
            }
        } catch (C1.f e7) {
            a0(e7);
            m0(0);
            N();
            return true;
        }
    }

    public final void N() {
        try {
            k kVar = this.f3207Y;
            x1.c.j(kVar);
            kVar.flush();
        } finally {
            p0();
        }
    }

    public final boolean O() {
        if (this.f3207Y == null) {
            return false;
        }
        int i5 = this.f3174C0;
        if (i5 == 3 || this.f3217i0 || ((this.f3218j0 && !this.f3179F0) || (this.f3219k0 && this.f3177E0))) {
            n0();
            return true;
        }
        if (i5 == 2) {
            int i6 = x1.y.f16720a;
            x1.c.i(i6 >= 23);
            if (i6 >= 23) {
                try {
                    x0();
                } catch (C0128m e5) {
                    x1.c.y("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e5);
                    n0();
                    return true;
                }
            }
        }
        N();
        return false;
    }

    public final List P(boolean z4) {
        C1530q c1530q = this.f3196P;
        c1530q.getClass();
        v vVar = this.f3178F;
        ArrayList T3 = T(vVar, c1530q, z4);
        if (T3.isEmpty() && z4) {
            T3 = T(vVar, c1530q, false);
            if (!T3.isEmpty()) {
                x1.c.x("MediaCodecRenderer", "Drm session requires secure decoder for " + c1530q.f15478n + ", but no secure decoder available. Trying to proceed with " + T3 + ".");
            }
        }
        return T3;
    }

    public int Q(C1.g gVar) {
        return 0;
    }

    public boolean R() {
        return false;
    }

    public abstract float S(float f5, C1530q[] c1530qArr);

    public abstract ArrayList T(v vVar, C1530q c1530q, boolean z4);

    public abstract i U(n nVar, C1530q c1530q, MediaCrypto mediaCrypto, float f5);

    public abstract void V(C1.g gVar);

    /* JADX WARN: Code restructure failed: missing block: B:259:0x0443, code lost:
    
        if ("stvm8".equals(r4) == false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0453, code lost:
    
        if ("OMX.amlogic.avc.decoder.awesome.secure".equals(r6) == false) goto L221;
     */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0433  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(I1.n r19, android.media.MediaCrypto r20) {
        /*
            Method dump skipped, instructions count: 1349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.u.W(I1.n, android.media.MediaCrypto):void");
    }

    public final boolean X(long j5, long j6) {
        C1530q c1530q;
        return j6 < j5 && ((c1530q = this.f3198Q) == null || !Objects.equals(c1530q.f15478n, "audio/opus") || j5 - j6 > 80000);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0076, code lost:
    
        if (r6 != 4) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008f, code lost:
    
        if (r1.g() != null) goto L74;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y() {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.u.Y():void");
    }

    public final void Z(MediaCrypto mediaCrypto, boolean z4) {
        String str;
        C1530q c1530q = this.f3196P;
        c1530q.getClass();
        if (this.f3212d0 == null) {
            try {
                List P4 = P(z4);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.f3212d0 = arrayDeque;
                if (this.f3180G) {
                    arrayDeque.addAll(P4);
                } else if (!P4.isEmpty()) {
                    this.f3212d0.add((n) P4.get(0));
                }
                this.f3213e0 = null;
            } catch (y e5) {
                throw new r(c1530q, e5, z4, -49998);
            }
        }
        if (this.f3212d0.isEmpty()) {
            throw new r(c1530q, null, z4, -49999);
        }
        ArrayDeque arrayDeque2 = this.f3212d0;
        arrayDeque2.getClass();
        while (this.f3207Y == null) {
            n nVar = (n) arrayDeque2.peekFirst();
            nVar.getClass();
            if (!t0(nVar)) {
                return;
            }
            try {
                W(nVar, mediaCrypto);
            } catch (Exception e6) {
                x1.c.y("MediaCodecRenderer", "Failed to initialize decoder: " + nVar, e6);
                arrayDeque2.removeFirst();
                String str2 = "Decoder init failed: " + nVar.f3154a + ", " + c1530q;
                if (x1.y.f16720a >= 21) {
                    str = e6 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e6).getDiagnosticInfo() : null;
                } else {
                    str = null;
                }
                r rVar = new r(str2, e6, c1530q.f15478n, z4, nVar, str);
                a0(rVar);
                r rVar2 = this.f3213e0;
                if (rVar2 == null) {
                    this.f3213e0 = rVar;
                } else {
                    this.f3213e0 = new r(rVar2.getMessage(), rVar2.getCause(), rVar2.f3162n, rVar2.f3163o, rVar2.f3164p, rVar2.f3165q);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.f3213e0;
                }
            }
        }
        this.f3212d0 = null;
    }

    public abstract void a0(Exception exc);

    public abstract void b0(long j5, long j6, String str);

    public abstract void c0(String str);

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0150, code lost:
    
        if (K() == false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cf, code lost:
    
        if (r4.f(r3) != false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x010b, code lost:
    
        if (K() == false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x013e, code lost:
    
        if (K() == false) goto L123;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public D1.C0122g d0(E.v r13) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.u.d0(E.v):D1.g");
    }

    public abstract void e0(C1530q c1530q, MediaFormat mediaFormat);

    public void f0() {
    }

    public void g0(long j5) {
        this.f3197P0 = j5;
        while (true) {
            ArrayDeque arrayDeque = this.f3192N;
            if (arrayDeque.isEmpty() || j5 < ((t) arrayDeque.peek()).f3168a) {
                return;
            }
            t tVar = (t) arrayDeque.poll();
            tVar.getClass();
            s0(tVar);
            h0();
        }
    }

    public abstract void h0();

    public void i0(C1.g gVar) {
    }

    public void j0(C1530q c1530q) {
    }

    public final void k0() {
        int i5 = this.f3174C0;
        if (i5 == 1) {
            N();
            return;
        }
        if (i5 == 2) {
            N();
            x0();
        } else if (i5 != 3) {
            this.f3185J0 = true;
            o0();
        } else {
            n0();
            Y();
        }
    }

    public abstract boolean l0(long j5, long j6, k kVar, ByteBuffer byteBuffer, int i5, int i6, int i7, long j7, boolean z4, boolean z5, C1530q c1530q);

    public final boolean m0(int i5) {
        E.v vVar = this.f1542p;
        vVar.o();
        C1.g gVar = this.I;
        gVar.e();
        int z4 = z(vVar, gVar, i5 | 4);
        if (z4 == -5) {
            d0(vVar);
            return true;
        }
        if (z4 != -4 || !gVar.c(4)) {
            return false;
        }
        this.f3183I0 = true;
        k0();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n0() {
        try {
            k kVar = this.f3207Y;
            if (kVar != null) {
                kVar.a();
                this.f3193N0.f1555b++;
                n nVar = this.f3214f0;
                nVar.getClass();
                c0(nVar.f3154a);
            }
            this.f3207Y = null;
            try {
                MediaCrypto mediaCrypto = this.f3203U;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.f3207Y = null;
            try {
                MediaCrypto mediaCrypto2 = this.f3203U;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    public void o0() {
    }

    public void p0() {
        this.f3226r0 = -1;
        this.f3184J.f1142r = null;
        this.f3227s0 = -1;
        this.f3228t0 = null;
        this.f3225q0 = -9223372036854775807L;
        this.f3177E0 = false;
        this.f3175D0 = false;
        this.f3222n0 = false;
        this.f3223o0 = false;
        this.f3229u0 = false;
        this.v0 = false;
        this.f3181G0 = -9223372036854775807L;
        this.f3182H0 = -9223372036854775807L;
        this.f3197P0 = -9223372036854775807L;
        this.f3173B0 = 0;
        this.f3174C0 = 0;
        this.A0 = this.f3233z0 ? 1 : 0;
    }

    @Override // D1.AbstractC0120e
    public boolean q() {
        boolean u4;
        if (this.f3196P == null) {
            return false;
        }
        if (n()) {
            u4 = this.f1536A;
        } else {
            X x4 = this.f1548v;
            x4.getClass();
            u4 = x4.u();
        }
        if (!u4) {
            if (!(this.f3227s0 >= 0)) {
                if (this.f3225q0 == -9223372036854775807L) {
                    return false;
                }
                this.f1546t.getClass();
                if (SystemClock.elapsedRealtime() >= this.f3225q0) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void q0() {
        p0();
        this.f3191M0 = null;
        this.f3212d0 = null;
        this.f3214f0 = null;
        this.f3208Z = null;
        this.f3209a0 = null;
        this.f3210b0 = false;
        this.f3179F0 = false;
        this.f3211c0 = -1.0f;
        this.f3215g0 = 0;
        this.f3216h0 = false;
        this.f3217i0 = false;
        this.f3218j0 = false;
        this.f3219k0 = false;
        this.f3220l0 = false;
        this.f3221m0 = false;
        this.f3224p0 = false;
        this.f3233z0 = false;
        this.A0 = 0;
    }

    @Override // D1.AbstractC0120e
    public void r() {
        this.f3196P = null;
        s0(t.f3167e);
        this.f3192N.clear();
        O();
    }

    public final void r0(G1.i iVar) {
        G1.i iVar2 = this.f3200R;
        if (iVar2 != iVar) {
            if (iVar != null) {
                iVar.a(null);
            }
            if (iVar2 != null) {
                iVar2.c(null);
            }
        }
        this.f3200R = iVar;
    }

    public final void s0(t tVar) {
        this.f3195O0 = tVar;
        if (tVar.f3170c != -9223372036854775807L) {
            this.f3199Q0 = true;
            f0();
        }
    }

    @Override // D1.AbstractC0120e
    public void t(long j5, boolean z4) {
        this.f3183I0 = false;
        this.f3185J0 = false;
        this.f3189L0 = false;
        if (this.f3230w0) {
            this.f3188L.e();
            this.f3186K.e();
            this.f3231x0 = false;
            Z z5 = this.f3194O;
            z5.getClass();
            z5.f2394a = v1.d.f15732a;
            z5.f2396c = 0;
            z5.f2395b = 2;
        } else if (O()) {
            Y();
        }
        if (this.f3195O0.f3171d.p() > 0) {
            this.f3187K0 = true;
        }
        this.f3195O0.f3171d.c();
        this.f3192N.clear();
    }

    public boolean t0(n nVar) {
        return true;
    }

    public boolean u0(C1530q c1530q) {
        return false;
    }

    public abstract int v0(v vVar, C1530q c1530q);

    public final boolean w0(C1530q c1530q) {
        if (x1.y.f16720a >= 23 && this.f3207Y != null && this.f3174C0 != 3 && this.f1547u != 0) {
            float f5 = this.f3206X;
            c1530q.getClass();
            C1530q[] c1530qArr = this.f1549w;
            c1530qArr.getClass();
            float S4 = S(f5, c1530qArr);
            float f6 = this.f3211c0;
            if (f6 == S4) {
                return true;
            }
            if (S4 == -1.0f) {
                if (this.f3175D0) {
                    this.f3173B0 = 1;
                    this.f3174C0 = 3;
                    return false;
                }
                n0();
                Y();
                return false;
            }
            if (f6 == -1.0f && S4 <= this.H) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", S4);
            k kVar = this.f3207Y;
            kVar.getClass();
            kVar.e(bundle);
            this.f3211c0 = S4;
        }
        return true;
    }

    public final void x0() {
        G1.i iVar = this.f3201S;
        iVar.getClass();
        C1.b h5 = iVar.h();
        if (h5 instanceof G1.w) {
            try {
                MediaCrypto mediaCrypto = this.f3203U;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(((G1.w) h5).f2770b);
            } catch (MediaCryptoException e5) {
                throw e(e5, this.f3196P, false, 6006);
            }
        }
        r0(this.f3201S);
        this.f3173B0 = 0;
        this.f3174C0 = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (r7 >= r5) goto L13;
     */
    @Override // D1.AbstractC0120e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y(u1.C1530q[] r13, long r14, long r16) {
        /*
            r12 = this;
            r0 = r12
            I1.t r1 = r0.f3195O0
            long r1 = r1.f3170c
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L20
            I1.t r1 = new I1.t
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.s0(r1)
            goto L63
        L20:
            java.util.ArrayDeque r1 = r0.f3192N
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L55
            long r5 = r0.f3181G0
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 == 0) goto L38
            long r7 = r0.f3197P0
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 == 0) goto L55
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 < 0) goto L55
        L38:
            I1.t r1 = new I1.t
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.s0(r1)
            I1.t r1 = r0.f3195O0
            long r1 = r1.f3170c
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L63
            r12.h0()
            goto L63
        L55:
            I1.t r9 = new I1.t
            long r3 = r0.f3181G0
            r2 = r9
            r5 = r14
            r7 = r16
            r2.<init>(r3, r5, r7)
            r1.add(r9)
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.u.y(u1.q[], long, long):void");
    }

    public final void y0(long j5) {
        C1530q c1530q = (C1530q) this.f3195O0.f3171d.l(j5);
        if (c1530q == null && this.f3199Q0 && this.f3209a0 != null) {
            c1530q = (C1530q) this.f3195O0.f3171d.k();
        }
        if (c1530q != null) {
            this.f3198Q = c1530q;
        } else if (!this.f3210b0 || this.f3198Q == null) {
            return;
        }
        C1530q c1530q2 = this.f3198Q;
        c1530q2.getClass();
        e0(c1530q2, this.f3209a0);
        this.f3210b0 = false;
        this.f3199Q0 = false;
    }
}
