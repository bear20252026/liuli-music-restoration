package O1;

import A2.C0032v;
import D1.A;
import D1.AbstractC0120e;
import D1.C0121f;
import D1.C0122g;
import D1.G;
import D1.J;
import D1.K;
import D1.N;
import D1.b0;
import D1.u0;
import F1.C0167v;
import I1.C;
import K1.C0307m;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import c3.f0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import u1.C1522i;
import u1.C1529p;
import u1.C1530q;
import u1.M;
import u1.r0;

/* loaded from: classes.dex */
public final class l extends I1.u {

    /* renamed from: A1, reason: collision with root package name */
    public static boolean f6235A1;

    /* renamed from: y1, reason: collision with root package name */
    public static final int[] f6236y1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* renamed from: z1, reason: collision with root package name */
    public static boolean f6237z1;

    /* renamed from: S0, reason: collision with root package name */
    public final Context f6238S0;

    /* renamed from: T0, reason: collision with root package name */
    public final boolean f6239T0;

    /* renamed from: U0, reason: collision with root package name */
    public final C0167v f6240U0;
    public final int V0;

    /* renamed from: W0, reason: collision with root package name */
    public final boolean f6241W0;

    /* renamed from: X0, reason: collision with root package name */
    public final p f6242X0;

    /* renamed from: Y0, reason: collision with root package name */
    public final o f6243Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public j f6244Z0;

    /* renamed from: a1, reason: collision with root package name */
    public boolean f6245a1;

    /* renamed from: b1, reason: collision with root package name */
    public boolean f6246b1;

    /* renamed from: c1, reason: collision with root package name */
    public d f6247c1;

    /* renamed from: d1, reason: collision with root package name */
    public boolean f6248d1;

    /* renamed from: e1, reason: collision with root package name */
    public List f6249e1;

    /* renamed from: f1, reason: collision with root package name */
    public Surface f6250f1;

    /* renamed from: g1, reason: collision with root package name */
    public n f6251g1;

    /* renamed from: h1, reason: collision with root package name */
    public x1.s f6252h1;

    /* renamed from: i1, reason: collision with root package name */
    public boolean f6253i1;

    /* renamed from: j1, reason: collision with root package name */
    public int f6254j1;

    /* renamed from: k1, reason: collision with root package name */
    public long f6255k1;

    /* renamed from: l1, reason: collision with root package name */
    public int f6256l1;

    /* renamed from: m1, reason: collision with root package name */
    public int f6257m1;

    /* renamed from: n1, reason: collision with root package name */
    public int f6258n1;

    /* renamed from: o1, reason: collision with root package name */
    public long f6259o1;

    /* renamed from: p1, reason: collision with root package name */
    public int f6260p1;

    /* renamed from: q1, reason: collision with root package name */
    public long f6261q1;

    /* renamed from: r1, reason: collision with root package name */
    public r0 f6262r1;

    /* renamed from: s1, reason: collision with root package name */
    public r0 f6263s1;

    /* renamed from: t1, reason: collision with root package name */
    public int f6264t1;

    /* renamed from: u1, reason: collision with root package name */
    public boolean f6265u1;

    /* renamed from: v1, reason: collision with root package name */
    public int f6266v1;

    /* renamed from: w1, reason: collision with root package name */
    public k f6267w1;

    /* renamed from: x1, reason: collision with root package name */
    public K f6268x1;

    public l(Context context, I1.j jVar, I1.v vVar, long j5, Handler handler, J j6) {
        super(2, jVar, vVar, 30.0f);
        Context applicationContext = context.getApplicationContext();
        this.f6238S0 = applicationContext;
        this.V0 = 50;
        this.f6240U0 = new C0167v(handler, j6);
        this.f6239T0 = true;
        this.f6242X0 = new p(applicationContext, this, j5);
        this.f6243Y0 = new o();
        this.f6241W0 = "NVIDIA".equals(x1.y.f16722c);
        this.f6252h1 = x1.s.f16709c;
        this.f6254j1 = 1;
        this.f6262r1 = r0.f15493e;
        this.f6266v1 = 0;
        this.f6263s1 = null;
        this.f6264t1 = -1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0070, code lost:
    
        if (r9.equals("video/hevc") == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int A0(I1.n r11, u1.C1530q r12) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O1.l.A0(I1.n, u1.q):int");
    }

    public static List B0(Context context, I1.v vVar, C1530q c1530q, boolean z4, boolean z5) {
        List e5;
        String str = c1530q.f15478n;
        if (str == null) {
            return f0.f8859r;
        }
        if (x1.y.f16720a >= 26 && "video/dolby-vision".equals(str) && !i.a(context)) {
            String b5 = C.b(c1530q);
            if (b5 == null) {
                e5 = f0.f8859r;
            } else {
                vVar.getClass();
                e5 = C.e(b5, z4, z5);
            }
            if (!e5.isEmpty()) {
                return e5;
            }
        }
        return C.g(vVar, c1530q, z4, z5);
    }

    public static int C0(I1.n nVar, C1530q c1530q) {
        if (c1530q.f15479o == -1) {
            return A0(nVar, c1530q);
        }
        List list = c1530q.f15481q;
        int size = list.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i5 += ((byte[]) list.get(i6)).length;
        }
        return c1530q.f15479o + i5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x074f, code lost:
    
        if (r14.equals("A10-70L") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x08b7, code lost:
    
        if (r1.equals("JSN-L21") == false) goto L662;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008f A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean z0(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 3206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O1.l.z0(java.lang.String):boolean");
    }

    @Override // I1.u, D1.AbstractC0120e
    public final void A(long j5, long j6) {
        super.A(j5, j6);
        d dVar = this.f6247c1;
        if (dVar != null) {
            try {
                dVar.d(j5, j6);
            } catch (z e5) {
                throw e(e5, e5.f6336n, false, 7001);
            }
        }
    }

    @Override // I1.u, D1.AbstractC0120e
    public final void D(float f5, float f6) {
        super.D(f5, f6);
        d dVar = this.f6247c1;
        if (dVar == null) {
            p pVar = this.f6242X0;
            if (f5 == pVar.f6291k) {
                return;
            }
            pVar.f6291k = f5;
            t tVar = pVar.f6282b;
            tVar.f6308i = f5;
            tVar.f6312m = 0L;
            tVar.f6315p = -1L;
            tVar.f6313n = -1L;
            tVar.d(false);
            return;
        }
        u uVar = dVar.f6203l.f6207c;
        uVar.getClass();
        x1.c.d(f5 > 0.0f);
        p pVar2 = uVar.f6318b;
        if (f5 == pVar2.f6291k) {
            return;
        }
        pVar2.f6291k = f5;
        t tVar2 = pVar2.f6282b;
        tVar2.f6308i = f5;
        tVar2.f6312m = 0L;
        tVar2.f6315p = -1L;
        tVar2.f6313n = -1L;
        tVar2.d(false);
    }

    public final void D0() {
        if (this.f6256l1 > 0) {
            this.f1546t.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = elapsedRealtime - this.f6255k1;
            int i5 = this.f6256l1;
            C0167v c0167v = this.f6240U0;
            Handler handler = c0167v.f2475a;
            if (handler != null) {
                handler.post(new v(c0167v, i5, j5));
            }
            this.f6256l1 = 0;
            this.f6255k1 = elapsedRealtime;
        }
    }

    public final void E0(r0 r0Var) {
        if (r0Var.equals(r0.f15493e) || r0Var.equals(this.f6263s1)) {
            return;
        }
        this.f6263s1 = r0Var;
        this.f6240U0.b(r0Var);
    }

    public final void F0() {
        int i5;
        I1.k kVar;
        if (!this.f6265u1 || (i5 = x1.y.f16720a) < 23 || (kVar = this.f3207Y) == null) {
            return;
        }
        this.f6267w1 = new k(this, kVar);
        if (i5 >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            kVar.e(bundle);
        }
    }

    public final void G0() {
        Surface surface = this.f6250f1;
        n nVar = this.f6251g1;
        if (surface == nVar) {
            this.f6250f1 = null;
        }
        if (nVar != null) {
            nVar.release();
            this.f6251g1 = null;
        }
    }

    @Override // I1.u
    public final C0122g H(I1.n nVar, C1530q c1530q, C1530q c1530q2) {
        C0122g b5 = nVar.b(c1530q, c1530q2);
        j jVar = this.f6244Z0;
        jVar.getClass();
        int i5 = c1530q2.f15484t;
        int i6 = jVar.f6230a;
        int i7 = b5.f1575e;
        if (i5 > i6 || c1530q2.f15485u > jVar.f6231b) {
            i7 |= 256;
        }
        if (C0(nVar, c1530q2) > jVar.f6232c) {
            i7 |= 64;
        }
        int i8 = i7;
        return new C0122g(nVar.f3154a, c1530q, c1530q2, i8 != 0 ? 0 : b5.f1574d, i8);
    }

    public final void H0(I1.k kVar, int i5) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        kVar.j(i5, true);
        Trace.endSection();
        this.f3193N0.f1558e++;
        this.f6257m1 = 0;
        if (this.f6247c1 == null) {
            E0(this.f6262r1);
            p pVar = this.f6242X0;
            boolean z4 = pVar.f6285e != 3;
            pVar.f6285e = 3;
            pVar.f6292l.getClass();
            pVar.f6287g = x1.y.F(SystemClock.elapsedRealtime());
            if (!z4 || (surface = this.f6250f1) == null) {
                return;
            }
            C0167v c0167v = this.f6240U0;
            Handler handler = c0167v.f2475a;
            if (handler != null) {
                handler.post(new w(c0167v, surface, SystemClock.elapsedRealtime()));
            }
            this.f6253i1 = true;
        }
    }

    @Override // I1.u
    public final I1.m I(IllegalStateException illegalStateException, I1.n nVar) {
        Surface surface = this.f6250f1;
        I1.m mVar = new I1.m(illegalStateException, nVar);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return mVar;
    }

    public final void I0(I1.k kVar, int i5, long j5) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        kVar.i(j5, i5);
        Trace.endSection();
        this.f3193N0.f1558e++;
        this.f6257m1 = 0;
        if (this.f6247c1 == null) {
            E0(this.f6262r1);
            p pVar = this.f6242X0;
            boolean z4 = pVar.f6285e != 3;
            pVar.f6285e = 3;
            pVar.f6292l.getClass();
            pVar.f6287g = x1.y.F(SystemClock.elapsedRealtime());
            if (!z4 || (surface = this.f6250f1) == null) {
                return;
            }
            C0167v c0167v = this.f6240U0;
            Handler handler = c0167v.f2475a;
            if (handler != null) {
                handler.post(new w(c0167v, surface, SystemClock.elapsedRealtime()));
            }
            this.f6253i1 = true;
        }
    }

    public final boolean J0(I1.n nVar) {
        return x1.y.f16720a >= 23 && !this.f6265u1 && !z0(nVar.f3154a) && (!nVar.f3159f || n.a(this.f6238S0));
    }

    public final void K0(I1.k kVar, int i5) {
        Trace.beginSection("skipVideoBuffer");
        kVar.j(i5, false);
        Trace.endSection();
        this.f3193N0.f1559f++;
    }

    public final void L0(int i5, int i6) {
        C0121f c0121f = this.f3193N0;
        c0121f.f1561h += i5;
        int i7 = i5 + i6;
        c0121f.f1560g += i7;
        this.f6256l1 += i7;
        int i8 = this.f6257m1 + i7;
        this.f6257m1 = i8;
        c0121f.f1562i = Math.max(i8, c0121f.f1562i);
        int i9 = this.V0;
        if (i9 <= 0 || this.f6256l1 < i9) {
            return;
        }
        D0();
    }

    public final void M0(long j5) {
        C0121f c0121f = this.f3193N0;
        c0121f.f1564k += j5;
        c0121f.f1565l++;
        this.f6259o1 += j5;
        this.f6260p1++;
    }

    @Override // I1.u
    public final int Q(C1.g gVar) {
        return (x1.y.f16720a < 34 || !this.f6265u1 || gVar.f1144t >= this.f1551y) ? 0 : 32;
    }

    @Override // I1.u
    public final boolean R() {
        return this.f6265u1 && x1.y.f16720a < 23;
    }

    @Override // I1.u
    public final float S(float f5, C1530q[] c1530qArr) {
        float f6 = -1.0f;
        for (C1530q c1530q : c1530qArr) {
            float f7 = c1530q.f15486v;
            if (f7 != -1.0f) {
                f6 = Math.max(f6, f7);
            }
        }
        if (f6 == -1.0f) {
            return -1.0f;
        }
        return f6 * f5;
    }

    @Override // I1.u
    public final ArrayList T(I1.v vVar, C1530q c1530q, boolean z4) {
        List B02 = B0(this.f6238S0, vVar, c1530q, z4, this.f6265u1);
        Pattern pattern = C.f3102a;
        ArrayList arrayList = new ArrayList(B02);
        Collections.sort(arrayList, new I1.w(0, new G(8, c1530q)));
        return arrayList;
    }

    @Override // I1.u
    public final I1.i U(I1.n nVar, C1530q c1530q, MediaCrypto mediaCrypto, float f5) {
        boolean z4;
        C1522i c1522i;
        int i5;
        j jVar;
        Point point;
        int i6;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        boolean z5;
        int i7;
        char c5;
        boolean z6;
        Pair d5;
        int A0;
        n nVar2 = this.f6251g1;
        boolean z7 = nVar.f3159f;
        if (nVar2 != null && nVar2.f6276n != z7) {
            G0();
        }
        C1530q[] c1530qArr = this.f1549w;
        c1530qArr.getClass();
        int i8 = c1530q.f15484t;
        int C02 = C0(nVar, c1530q);
        int length = c1530qArr.length;
        float f6 = c1530q.f15486v;
        int i9 = c1530q.f15484t;
        C1522i c1522i2 = c1530q.f15455A;
        int i10 = c1530q.f15485u;
        if (length == 1) {
            if (C02 != -1 && (A0 = A0(nVar, c1530q)) != -1) {
                C02 = Math.min((int) (C02 * 1.5f), A0);
            }
            jVar = new j(i8, i10, C02);
            z4 = z7;
            c1522i = c1522i2;
            i5 = i10;
        } else {
            int length2 = c1530qArr.length;
            int i11 = i10;
            int i12 = 0;
            boolean z8 = false;
            while (i12 < length2) {
                C1530q c1530q2 = c1530qArr[i12];
                C1530q[] c1530qArr2 = c1530qArr;
                if (c1522i2 != null && c1530q2.f15455A == null) {
                    C1529p a5 = c1530q2.a();
                    a5.f15419z = c1522i2;
                    c1530q2 = new C1530q(a5);
                }
                if (nVar.b(c1530q, c1530q2).f1574d != 0) {
                    int i13 = c1530q2.f15485u;
                    i7 = length2;
                    int i14 = c1530q2.f15484t;
                    z5 = z7;
                    c5 = 65535;
                    z8 |= i14 == -1 || i13 == -1;
                    i8 = Math.max(i8, i14);
                    i11 = Math.max(i11, i13);
                    C02 = Math.max(C02, C0(nVar, c1530q2));
                } else {
                    z5 = z7;
                    i7 = length2;
                    c5 = 65535;
                }
                i12++;
                c1530qArr = c1530qArr2;
                length2 = i7;
                z7 = z5;
            }
            z4 = z7;
            if (z8) {
                x1.c.x("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i8 + "x" + i11);
                boolean z9 = i10 > i9;
                int i15 = z9 ? i10 : i9;
                int i16 = z9 ? i9 : i10;
                c1522i = c1522i2;
                float f7 = i16 / i15;
                int[] iArr = f6236y1;
                i5 = i10;
                int i17 = 0;
                while (i17 < 9) {
                    int i18 = iArr[i17];
                    int[] iArr2 = iArr;
                    int i19 = (int) (i18 * f7);
                    if (i18 <= i15 || i19 <= i16) {
                        break;
                    }
                    float f8 = f7;
                    int i20 = i15;
                    if (x1.y.f16720a >= 21) {
                        int i21 = z9 ? i19 : i18;
                        if (!z9) {
                            i18 = i19;
                        }
                        MediaCodecInfo.CodecCapabilities codecCapabilities = nVar.f3157d;
                        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                            i6 = i16;
                            point = null;
                        } else {
                            int widthAlignment = videoCapabilities.getWidthAlignment();
                            int heightAlignment = videoCapabilities.getHeightAlignment();
                            i6 = i16;
                            point = new Point(x1.y.f(i21, widthAlignment) * widthAlignment, x1.y.f(i18, heightAlignment) * heightAlignment);
                        }
                        if (point != null && nVar.f(point.x, point.y, f6)) {
                            break;
                        }
                        i17++;
                        iArr = iArr2;
                        f7 = f8;
                        i15 = i20;
                        i16 = i6;
                    } else {
                        i6 = i16;
                        try {
                            int f9 = x1.y.f(i18, 16) * 16;
                            int f10 = x1.y.f(i19, 16) * 16;
                            if (f9 * f10 <= C.j()) {
                                int i22 = z9 ? f10 : f9;
                                if (!z9) {
                                    f9 = f10;
                                }
                                point = new Point(i22, f9);
                            } else {
                                i17++;
                                iArr = iArr2;
                                f7 = f8;
                                i15 = i20;
                                i16 = i6;
                            }
                        } catch (I1.y unused) {
                        }
                    }
                }
                point = null;
                if (point != null) {
                    i8 = Math.max(i8, point.x);
                    i11 = Math.max(i11, point.y);
                    C1529p a6 = c1530q.a();
                    a6.f15412s = i8;
                    a6.f15413t = i11;
                    C02 = Math.max(C02, A0(nVar, new C1530q(a6)));
                    x1.c.x("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i8 + "x" + i11);
                }
            } else {
                c1522i = c1522i2;
                i5 = i10;
            }
            jVar = new j(i8, i11, C02);
        }
        this.f6244Z0 = jVar;
        int i23 = this.f6265u1 ? this.f6266v1 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", nVar.f3156c);
        mediaFormat.setInteger("width", i9);
        mediaFormat.setInteger("height", i5);
        x1.c.v(mediaFormat, c1530q.f15481q);
        if (f6 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f6);
        }
        x1.c.u(mediaFormat, "rotation-degrees", c1530q.f15487w);
        if (c1522i != null) {
            C1522i c1522i3 = c1522i;
            x1.c.u(mediaFormat, "color-transfer", c1522i3.f15249c);
            x1.c.u(mediaFormat, "color-standard", c1522i3.f15247a);
            x1.c.u(mediaFormat, "color-range", c1522i3.f15248b);
            byte[] bArr = c1522i3.f15250d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(c1530q.f15478n) && (d5 = C.d(c1530q)) != null) {
            x1.c.u(mediaFormat, "profile", ((Integer) d5.first).intValue());
        }
        mediaFormat.setInteger("max-width", jVar.f6230a);
        mediaFormat.setInteger("max-height", jVar.f6231b);
        x1.c.u(mediaFormat, "max-input-size", jVar.f6232c);
        int i24 = x1.y.f16720a;
        if (i24 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f5 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f5);
            }
        }
        if (this.f6241W0) {
            z6 = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z6 = true;
        }
        if (i23 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z6);
            mediaFormat.setInteger("audio-session-id", i23);
        }
        if (i24 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f6264t1));
        }
        if (this.f6250f1 == null) {
            if (!J0(nVar)) {
                throw new IllegalStateException();
            }
            if (this.f6251g1 == null) {
                this.f6251g1 = n.d(this.f6238S0, z4);
            }
            this.f6250f1 = this.f6251g1;
        }
        d dVar = this.f6247c1;
        if (dVar != null && !x1.y.C(dVar.f6192a)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        if (this.f6247c1 == null) {
            return new I1.i(nVar, mediaFormat, c1530q, this.f6250f1, mediaCrypto);
        }
        x1.c.i(false);
        x1.c.j(null);
        throw null;
    }

    @Override // I1.u
    public final void V(C1.g gVar) {
        if (this.f6246b1) {
            ByteBuffer byteBuffer = gVar.f1145u;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b5 = byteBuffer.get();
                short s5 = byteBuffer.getShort();
                short s6 = byteBuffer.getShort();
                byte b6 = byteBuffer.get();
                byte b7 = byteBuffer.get();
                byteBuffer.position(0);
                if (b5 == -75 && s5 == 60 && s6 == 1 && b6 == 4) {
                    if (b7 == 0 || b7 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        I1.k kVar = this.f3207Y;
                        kVar.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        kVar.e(bundle);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v13, types: [android.view.Surface] */
    @Override // D1.AbstractC0120e, D1.p0
    public final void a(int i5, Object obj) {
        Handler handler;
        p pVar = this.f6242X0;
        if (i5 == 1) {
            n nVar = obj instanceof Surface ? (Surface) obj : null;
            if (nVar == null) {
                n nVar2 = this.f6251g1;
                if (nVar2 != null) {
                    nVar = nVar2;
                } else {
                    I1.n nVar3 = this.f3214f0;
                    if (nVar3 != null && J0(nVar3)) {
                        nVar = n.d(this.f6238S0, nVar3.f3159f);
                        this.f6251g1 = nVar;
                    }
                }
            }
            Surface surface = this.f6250f1;
            C0167v c0167v = this.f6240U0;
            if (surface == nVar) {
                if (nVar == null || nVar == this.f6251g1) {
                    return;
                }
                r0 r0Var = this.f6263s1;
                if (r0Var != null) {
                    c0167v.b(r0Var);
                }
                Surface surface2 = this.f6250f1;
                if (surface2 == null || !this.f6253i1 || (handler = c0167v.f2475a) == null) {
                    return;
                }
                handler.post(new w(c0167v, surface2, SystemClock.elapsedRealtime()));
                return;
            }
            this.f6250f1 = nVar;
            if (this.f6247c1 == null) {
                t tVar = pVar.f6282b;
                tVar.getClass();
                n nVar4 = nVar instanceof n ? null : nVar;
                if (tVar.f6304e != nVar4) {
                    tVar.b();
                    tVar.f6304e = nVar4;
                    tVar.d(true);
                }
                pVar.c(1);
            }
            this.f6253i1 = false;
            int i6 = this.f1547u;
            I1.k kVar = this.f3207Y;
            if (kVar != null && this.f6247c1 == null) {
                if (x1.y.f16720a < 23 || nVar == null || this.f6245a1) {
                    n0();
                    Y();
                } else {
                    kVar.r(nVar);
                }
            }
            if (nVar == null || nVar == this.f6251g1) {
                this.f6263s1 = null;
                d dVar = this.f6247c1;
                if (dVar != null) {
                    e eVar = dVar.f6203l;
                    eVar.getClass();
                    int i7 = x1.s.f16709c.f16710a;
                    eVar.f6214j = null;
                }
            } else {
                r0 r0Var2 = this.f6263s1;
                if (r0Var2 != null) {
                    c0167v.b(r0Var2);
                }
                if (i6 == 2) {
                    pVar.b(true);
                }
            }
            F0();
            return;
        }
        if (i5 == 7) {
            obj.getClass();
            K k5 = (K) obj;
            this.f6268x1 = k5;
            d dVar2 = this.f6247c1;
            if (dVar2 != null) {
                dVar2.f6203l.f6212h = k5;
                return;
            }
            return;
        }
        if (i5 == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            if (this.f6266v1 != intValue) {
                this.f6266v1 = intValue;
                if (this.f6265u1) {
                    n0();
                    return;
                }
                return;
            }
            return;
        }
        if (i5 == 16) {
            obj.getClass();
            this.f6264t1 = ((Integer) obj).intValue();
            I1.k kVar2 = this.f3207Y;
            if (kVar2 != null && x1.y.f16720a >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.f6264t1));
                kVar2.e(bundle);
                return;
            }
            return;
        }
        if (i5 == 4) {
            obj.getClass();
            int intValue2 = ((Integer) obj).intValue();
            this.f6254j1 = intValue2;
            I1.k kVar3 = this.f3207Y;
            if (kVar3 != null) {
                kVar3.l(intValue2);
                return;
            }
            return;
        }
        if (i5 == 5) {
            obj.getClass();
            int intValue3 = ((Integer) obj).intValue();
            t tVar2 = pVar.f6282b;
            if (tVar2.f6309j == intValue3) {
                return;
            }
            tVar2.f6309j = intValue3;
            tVar2.d(true);
            return;
        }
        if (i5 == 13) {
            obj.getClass();
            List list = (List) obj;
            this.f6249e1 = list;
            d dVar3 = this.f6247c1;
            if (dVar3 != null) {
                ArrayList arrayList = dVar3.f6194c;
                if (arrayList.equals(list)) {
                    return;
                }
                arrayList.clear();
                arrayList.addAll(list);
                dVar3.c();
                return;
            }
            return;
        }
        if (i5 != 14) {
            if (i5 == 11) {
                this.f3202T = (N) obj;
                return;
            }
            return;
        }
        obj.getClass();
        x1.s sVar = (x1.s) obj;
        if (sVar.f16710a == 0 || sVar.f16711b == 0) {
            return;
        }
        this.f6252h1 = sVar;
        d dVar4 = this.f6247c1;
        if (dVar4 != null) {
            Surface surface3 = this.f6250f1;
            x1.c.j(surface3);
            dVar4.e(surface3, sVar);
        }
    }

    @Override // I1.u
    public final void a0(Exception exc) {
        x1.c.o("MediaCodecVideoRenderer", "Video codec error", exc);
        C0167v c0167v = this.f6240U0;
        Handler handler = c0167v.f2475a;
        if (handler != null) {
            handler.post(new A(c0167v, 8, exc));
        }
    }

    @Override // I1.u
    public final void b0(long j5, long j6, String str) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        C0167v c0167v = this.f6240U0;
        Handler handler = c0167v.f2475a;
        if (handler != null) {
            handler.post(new F1.r(c0167v, str, j5, j6, 1));
        }
        this.f6245a1 = z0(str);
        I1.n nVar = this.f3214f0;
        nVar.getClass();
        boolean z4 = false;
        if (x1.y.f16720a >= 29 && "video/x-vnd.on2.vp9".equals(nVar.f3155b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = nVar.f3157d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    break;
                }
                if (codecProfileLevelArr[i5].profile == 16384) {
                    z4 = true;
                    break;
                }
                i5++;
            }
        }
        this.f6246b1 = z4;
        F0();
    }

    @Override // I1.u
    public final void c0(String str) {
        C0167v c0167v = this.f6240U0;
        Handler handler = c0167v.f2475a;
        if (handler != null) {
            handler.post(new A(c0167v, 9, str));
        }
    }

    @Override // I1.u
    public final C0122g d0(E.v vVar) {
        C0122g d02 = super.d0(vVar);
        C1530q c1530q = (C1530q) vVar.f1835p;
        c1530q.getClass();
        C0167v c0167v = this.f6240U0;
        Handler handler = c0167v.f2475a;
        if (handler != null) {
            handler.post(new b0(c0167v, c1530q, d02, 6));
        }
        return d02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0081, code lost:
    
        if (r9.f6247c1 == null) goto L36;
     */
    @Override // I1.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e0(u1.C1530q r10, android.media.MediaFormat r11) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O1.l.e0(u1.q, android.media.MediaFormat):void");
    }

    @Override // D1.AbstractC0120e
    public final void f() {
        d dVar = this.f6247c1;
        if (dVar != null) {
            p pVar = dVar.f6203l.f6206b;
            if (pVar.f6285e == 0) {
                pVar.f6285e = 1;
                return;
            }
            return;
        }
        p pVar2 = this.f6242X0;
        if (pVar2.f6285e == 0) {
            pVar2.f6285e = 1;
        }
    }

    @Override // I1.u
    public final void g0(long j5) {
        super.g0(j5);
        if (this.f6265u1) {
            return;
        }
        this.f6258n1--;
    }

    @Override // I1.u
    public final void h0() {
        d dVar = this.f6247c1;
        if (dVar != null) {
            long j5 = this.f3195O0.f3170c;
            if (dVar.f6196e == j5) {
                int i5 = (dVar.f6197f > 0L ? 1 : (dVar.f6197f == 0L ? 0 : -1));
            }
            dVar.f6196e = j5;
            dVar.f6197f = 0L;
        } else {
            this.f6242X0.c(2);
        }
        F0();
    }

    @Override // I1.u
    public final void i0(C1.g gVar) {
        Surface surface;
        boolean z4 = this.f6265u1;
        if (!z4) {
            this.f6258n1++;
        }
        if (x1.y.f16720a >= 23 || !z4) {
            return;
        }
        long j5 = gVar.f1144t;
        y0(j5);
        E0(this.f6262r1);
        this.f3193N0.f1558e++;
        p pVar = this.f6242X0;
        boolean z5 = pVar.f6285e != 3;
        pVar.f6285e = 3;
        pVar.f6292l.getClass();
        pVar.f6287g = x1.y.F(SystemClock.elapsedRealtime());
        if (z5 && (surface = this.f6250f1) != null) {
            C0167v c0167v = this.f6240U0;
            Handler handler = c0167v.f2475a;
            if (handler != null) {
                handler.post(new w(c0167v, surface, SystemClock.elapsedRealtime()));
            }
            this.f6253i1 = true;
        }
        g0(j5);
    }

    @Override // I1.u
    public final void j0(C1530q c1530q) {
        d dVar = this.f6247c1;
        if (dVar == null) {
            return;
        }
        try {
            dVar.b(c1530q);
            throw null;
        } catch (z e5) {
            throw e(e5, c1530q, false, 7000);
        }
    }

    @Override // I1.u
    public final boolean l0(long j5, long j6, I1.k kVar, ByteBuffer byteBuffer, int i5, int i6, int i7, long j7, boolean z4, boolean z5, C1530q c1530q) {
        kVar.getClass();
        I1.t tVar = this.f3195O0;
        long j8 = j7 - tVar.f3170c;
        int a5 = this.f6242X0.a(j7, j5, j6, tVar.f3169b, z5, this.f6243Y0);
        if (a5 == 4) {
            return false;
        }
        if (z4 && !z5) {
            K0(kVar, i5);
            return true;
        }
        Surface surface = this.f6250f1;
        n nVar = this.f6251g1;
        o oVar = this.f6243Y0;
        if (surface == nVar && this.f6247c1 == null) {
            if (oVar.f6279a >= 30000) {
                return false;
            }
            K0(kVar, i5);
            M0(oVar.f6279a);
            return true;
        }
        d dVar = this.f6247c1;
        if (dVar != null) {
            try {
                dVar.d(j5, j6);
                d dVar2 = this.f6247c1;
                dVar2.getClass();
                x1.c.i(false);
                x1.c.i(dVar2.f6193b != -1);
                long j9 = dVar2.f6200i;
                if (j9 != -9223372036854775807L) {
                    e eVar = dVar2.f6203l;
                    if (eVar.f6215k == 0) {
                        long j10 = eVar.f6207c.f6326j;
                        if (j10 != -9223372036854775807L && j10 >= j9) {
                            dVar2.c();
                            dVar2.f6200i = -9223372036854775807L;
                        }
                    }
                    return false;
                }
                x1.c.j(null);
                throw null;
            } catch (z e5) {
                throw e(e5, e5.f6336n, false, 7001);
            }
        }
        if (a5 == 0) {
            this.f1546t.getClass();
            long nanoTime = System.nanoTime();
            K k5 = this.f6268x1;
            if (k5 != null) {
                k5.d(j8, nanoTime);
            }
            if (x1.y.f16720a >= 21) {
                I0(kVar, i5, nanoTime);
            } else {
                H0(kVar, i5);
            }
            M0(oVar.f6279a);
            return true;
        }
        if (a5 != 1) {
            if (a5 == 2) {
                Trace.beginSection("dropVideoBuffer");
                kVar.j(i5, false);
                Trace.endSection();
                L0(0, 1);
                M0(oVar.f6279a);
                return true;
            }
            if (a5 != 3) {
                if (a5 == 5) {
                    return false;
                }
                throw new IllegalStateException(String.valueOf(a5));
            }
            K0(kVar, i5);
            M0(oVar.f6279a);
            return true;
        }
        long j11 = oVar.f6280b;
        long j12 = oVar.f6279a;
        if (x1.y.f16720a >= 21) {
            if (j11 == this.f6261q1) {
                K0(kVar, i5);
            } else {
                K k6 = this.f6268x1;
                if (k6 != null) {
                    k6.d(j8, j11);
                }
                I0(kVar, i5, j11);
            }
            M0(j12);
            this.f6261q1 = j11;
        } else {
            if (j12 >= 30000) {
                return false;
            }
            if (j12 > 11000) {
                try {
                    Thread.sleep((j12 - 10000) / 1000);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return false;
                }
            }
            K k7 = this.f6268x1;
            if (k7 != null) {
                k7.d(j8, j11);
            }
            H0(kVar, i5);
            M0(j12);
        }
        return true;
    }

    @Override // D1.AbstractC0120e
    public final String m() {
        return "MediaCodecVideoRenderer";
    }

    @Override // D1.AbstractC0120e
    public final boolean o() {
        if (this.f3185J0) {
            d dVar = this.f6247c1;
            if (dVar == null) {
                return true;
            }
            dVar.getClass();
        }
        return false;
    }

    @Override // I1.u
    public final void p0() {
        super.p0();
        this.f6258n1 = 0;
    }

    @Override // I1.u, D1.AbstractC0120e
    public final boolean q() {
        n nVar;
        boolean z4 = super.q() && this.f6247c1 == null;
        if (z4 && (((nVar = this.f6251g1) != null && this.f6250f1 == nVar) || this.f3207Y == null || this.f6265u1)) {
            return true;
        }
        p pVar = this.f6242X0;
        if (z4 && pVar.f6285e == 3) {
            pVar.f6289i = -9223372036854775807L;
        } else {
            if (pVar.f6289i == -9223372036854775807L) {
                return false;
            }
            pVar.f6292l.getClass();
            if (SystemClock.elapsedRealtime() >= pVar.f6289i) {
                pVar.f6289i = -9223372036854775807L;
                return false;
            }
        }
        return true;
    }

    @Override // I1.u, D1.AbstractC0120e
    public final void r() {
        C0167v c0167v = this.f6240U0;
        this.f6263s1 = null;
        d dVar = this.f6247c1;
        if (dVar != null) {
            dVar.f6203l.f6206b.c(0);
        } else {
            this.f6242X0.c(0);
        }
        F0();
        this.f6253i1 = false;
        this.f6267w1 = null;
        try {
            super.r();
            C0121f c0121f = this.f3193N0;
            c0167v.getClass();
            synchronized (c0121f) {
            }
            Handler handler = c0167v.f2475a;
            if (handler != null) {
                handler.post(new x(c0167v, c0121f, 1));
            }
            c0167v.b(r0.f15493e);
        } catch (Throwable th) {
            C0121f c0121f2 = this.f3193N0;
            c0167v.getClass();
            synchronized (c0121f2) {
                Handler handler2 = c0167v.f2475a;
                if (handler2 != null) {
                    handler2.post(new x(c0167v, c0121f2, 1));
                }
                c0167v.b(r0.f15493e);
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, D1.f] */
    @Override // D1.AbstractC0120e
    public final void s(boolean z4, boolean z5) {
        this.f3193N0 = new Object();
        u0 u0Var = this.f1543q;
        u0Var.getClass();
        boolean z6 = u0Var.f1735b;
        x1.c.i((z6 && this.f6266v1 == 0) ? false : true);
        if (this.f6265u1 != z6) {
            this.f6265u1 = z6;
            n0();
        }
        C0121f c0121f = this.f3193N0;
        C0167v c0167v = this.f6240U0;
        Handler handler = c0167v.f2475a;
        if (handler != null) {
            handler.post(new x(c0167v, c0121f, 0));
        }
        boolean z7 = this.f6248d1;
        p pVar = this.f6242X0;
        if (!z7) {
            if ((this.f6249e1 != null || !this.f6239T0) && this.f6247c1 == null) {
                C0307m c0307m = new C0307m(this.f6238S0, pVar);
                x1.t tVar = this.f1546t;
                tVar.getClass();
                c0307m.f4581f = tVar;
                x1.c.i(!c0307m.f4576a);
                if (((b) c0307m.f4580e) == null) {
                    if (((a) c0307m.f4579d) == null) {
                        c0307m.f4579d = new Object();
                    }
                    c0307m.f4580e = new b((a) c0307m.f4579d);
                }
                e eVar = new e(c0307m);
                c0307m.f4576a = true;
                this.f6247c1 = eVar.f6205a;
            }
            this.f6248d1 = true;
        }
        d dVar = this.f6247c1;
        if (dVar == null) {
            x1.t tVar2 = this.f1546t;
            tVar2.getClass();
            pVar.f6292l = tVar2;
            pVar.f6285e = z5 ? 1 : 0;
            return;
        }
        C0032v c0032v = new C0032v(this);
        g3.p pVar2 = g3.p.f9775n;
        dVar.f6201j = c0032v;
        dVar.f6202k = pVar2;
        K k5 = this.f6268x1;
        if (k5 != null) {
            dVar.f6203l.f6212h = k5;
        }
        if (this.f6250f1 != null && !this.f6252h1.equals(x1.s.f16709c)) {
            this.f6247c1.e(this.f6250f1, this.f6252h1);
        }
        d dVar2 = this.f6247c1;
        float f5 = this.f3205W;
        u uVar = dVar2.f6203l.f6207c;
        uVar.getClass();
        x1.c.d(f5 > 0.0f);
        p pVar3 = uVar.f6318b;
        if (f5 != pVar3.f6291k) {
            pVar3.f6291k = f5;
            t tVar3 = pVar3.f6282b;
            tVar3.f6308i = f5;
            tVar3.f6312m = 0L;
            tVar3.f6315p = -1L;
            tVar3.f6313n = -1L;
            tVar3.d(false);
        }
        List list = this.f6249e1;
        if (list != null) {
            d dVar3 = this.f6247c1;
            ArrayList arrayList = dVar3.f6194c;
            if (!arrayList.equals(list)) {
                arrayList.clear();
                arrayList.addAll(list);
                dVar3.c();
            }
        }
        this.f6247c1.f6203l.f6206b.f6285e = z5 ? 1 : 0;
    }

    @Override // I1.u, D1.AbstractC0120e
    public final void t(long j5, boolean z4) {
        d dVar = this.f6247c1;
        if (dVar != null) {
            dVar.a(true);
            d dVar2 = this.f6247c1;
            long j6 = this.f3195O0.f3170c;
            if (dVar2.f6196e == j6) {
                int i5 = (dVar2.f6197f > 0L ? 1 : (dVar2.f6197f == 0L ? 0 : -1));
            }
            dVar2.f6196e = j6;
            dVar2.f6197f = 0L;
        }
        super.t(j5, z4);
        d dVar3 = this.f6247c1;
        p pVar = this.f6242X0;
        if (dVar3 == null) {
            t tVar = pVar.f6282b;
            tVar.f6312m = 0L;
            tVar.f6315p = -1L;
            tVar.f6313n = -1L;
            pVar.f6288h = -9223372036854775807L;
            pVar.f6286f = -9223372036854775807L;
            pVar.c(1);
            pVar.f6289i = -9223372036854775807L;
        }
        if (z4) {
            pVar.b(false);
        }
        F0();
        this.f6257m1 = 0;
    }

    @Override // I1.u
    public final boolean t0(I1.n nVar) {
        return this.f6250f1 != null || J0(nVar);
    }

    @Override // D1.AbstractC0120e
    public final void u() {
        d dVar = this.f6247c1;
        if (dVar == null || !this.f6239T0) {
            return;
        }
        e eVar = dVar.f6203l;
        if (eVar.f6216l == 2) {
            return;
        }
        x1.v vVar = eVar.f6213i;
        if (vVar != null) {
            vVar.f16715a.removeCallbacksAndMessages(null);
        }
        eVar.f6214j = null;
        eVar.f6216l = 2;
    }

    @Override // D1.AbstractC0120e
    public final void v() {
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
            this.f6248d1 = false;
            if (this.f6251g1 != null) {
                G0();
            }
        }
    }

    @Override // I1.u
    public final int v0(I1.v vVar, C1530q c1530q) {
        boolean z4;
        int i5 = 8;
        int i6 = 0;
        if (!M.h(c1530q.f15478n)) {
            return AbstractC0120e.b(0, 0, 0, 0);
        }
        boolean z5 = c1530q.f15482r != null;
        Context context = this.f6238S0;
        List B02 = B0(context, vVar, c1530q, z5, false);
        if (z5 && B02.isEmpty()) {
            B02 = B0(context, vVar, c1530q, false, false);
        }
        if (B02.isEmpty()) {
            return AbstractC0120e.b(1, 0, 0, 0);
        }
        int i7 = c1530q.f15463K;
        if (i7 != 0 && i7 != 2) {
            return AbstractC0120e.b(2, 0, 0, 0);
        }
        I1.n nVar = (I1.n) B02.get(0);
        boolean d5 = nVar.d(c1530q);
        if (!d5) {
            for (int i8 = 1; i8 < B02.size(); i8++) {
                I1.n nVar2 = (I1.n) B02.get(i8);
                if (nVar2.d(c1530q)) {
                    d5 = true;
                    z4 = false;
                    nVar = nVar2;
                    break;
                }
            }
        }
        z4 = true;
        int i9 = d5 ? 4 : 3;
        int i10 = nVar.e(c1530q) ? 16 : 8;
        int i11 = nVar.f3160g ? 64 : 0;
        int i12 = z4 ? 128 : 0;
        if (x1.y.f16720a >= 26 && "video/dolby-vision".equals(c1530q.f15478n) && !i.a(context)) {
            i12 = 256;
        }
        if (d5) {
            List B03 = B0(context, vVar, c1530q, z5, true);
            if (!B03.isEmpty()) {
                Pattern pattern = C.f3102a;
                ArrayList arrayList = new ArrayList(B03);
                Collections.sort(arrayList, new I1.w(i6, new G(i5, c1530q)));
                I1.n nVar3 = (I1.n) arrayList.get(0);
                if (nVar3.d(c1530q) && nVar3.e(c1530q)) {
                    i6 = 32;
                }
            }
        }
        return i9 | i10 | i6 | i11 | i12;
    }

    @Override // D1.AbstractC0120e
    public final void w() {
        this.f6256l1 = 0;
        this.f1546t.getClass();
        this.f6255k1 = SystemClock.elapsedRealtime();
        this.f6259o1 = 0L;
        this.f6260p1 = 0;
        d dVar = this.f6247c1;
        if (dVar != null) {
            dVar.f6203l.f6206b.d();
        } else {
            this.f6242X0.d();
        }
    }

    @Override // D1.AbstractC0120e
    public final void x() {
        D0();
        int i5 = this.f6260p1;
        if (i5 != 0) {
            long j5 = this.f6259o1;
            C0167v c0167v = this.f6240U0;
            Handler handler = c0167v.f2475a;
            if (handler != null) {
                handler.post(new v(c0167v, j5, i5));
            }
            this.f6259o1 = 0L;
            this.f6260p1 = 0;
        }
        d dVar = this.f6247c1;
        if (dVar != null) {
            dVar.f6203l.f6206b.e();
        } else {
            this.f6242X0.e();
        }
    }
}
