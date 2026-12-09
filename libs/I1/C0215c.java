package I1;

import F1.I;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Surface;
import c3.f0;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: I1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0215c implements k {

    /* renamed from: n, reason: collision with root package name */
    public int f3110n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f3111o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f3112p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f3113q;

    /* renamed from: r, reason: collision with root package name */
    public final Object f3114r;

    public C0215c(Context context) {
        String E4;
        TelephonyManager telephonyManager;
        this.f3112p = context == null ? null : context.getApplicationContext();
        int i5 = x1.y.f16720a;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                E4 = android.support.v4.media.session.b.E(networkCountryIso);
                int[] a5 = N1.g.a(E4);
                HashMap hashMap = new HashMap(8);
                hashMap.put(0, 1000000L);
                f0 f0Var = N1.g.f5924n;
                hashMap.put(2, (Long) f0Var.get(a5[0]));
                hashMap.put(3, (Long) N1.g.f5925o.get(a5[1]));
                hashMap.put(4, (Long) N1.g.f5926p.get(a5[2]));
                hashMap.put(5, (Long) N1.g.f5927q.get(a5[3]));
                hashMap.put(10, (Long) N1.g.f5928r.get(a5[4]));
                hashMap.put(9, (Long) N1.g.f5929s.get(a5[5]));
                hashMap.put(7, (Long) f0Var.get(a5[0]));
                this.f3113q = hashMap;
                this.f3110n = 2000;
                this.f3114r = x1.t.f16712a;
                this.f3111o = true;
            }
        }
        E4 = android.support.v4.media.session.b.E(Locale.getDefault().getCountry());
        int[] a52 = N1.g.a(E4);
        HashMap hashMap2 = new HashMap(8);
        hashMap2.put(0, 1000000L);
        f0 f0Var2 = N1.g.f5924n;
        hashMap2.put(2, (Long) f0Var2.get(a52[0]));
        hashMap2.put(3, (Long) N1.g.f5925o.get(a52[1]));
        hashMap2.put(4, (Long) N1.g.f5926p.get(a52[2]));
        hashMap2.put(5, (Long) N1.g.f5927q.get(a52[3]));
        hashMap2.put(10, (Long) N1.g.f5928r.get(a52[4]));
        hashMap2.put(9, (Long) N1.g.f5929s.get(a52[5]));
        hashMap2.put(7, (Long) f0Var2.get(a52[0]));
        this.f3113q = hashMap2;
        this.f3110n = 2000;
        this.f3114r = x1.t.f16712a;
        this.f3111o = true;
    }

    public static void c(C0215c c0215c, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i5) {
        f fVar = (f) c0215c.f3113q;
        x1.c.i(fVar.f3131c == null);
        HandlerThread handlerThread = fVar.f3130b;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = (MediaCodec) c0215c.f3112p;
        mediaCodec.setCallback(fVar, handler);
        fVar.f3131c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i5);
        Trace.endSection();
        ((l) c0215c.f3114r).start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        c0215c.f3110n = 1;
    }

    public static String d(int i5, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i5 == 1) {
            sb.append("Audio");
        } else if (i5 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i5);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // I1.k
    public void a() {
        try {
            if (this.f3110n == 1) {
                ((l) this.f3114r).shutdown();
                f fVar = (f) this.f3113q;
                synchronized (fVar.f3129a) {
                    fVar.f3141m = true;
                    fVar.f3130b.quit();
                    fVar.a();
                }
            }
            this.f3110n = 2;
            if (this.f3111o) {
                return;
            }
            try {
                int i5 = x1.y.f16720a;
                if (i5 >= 30 && i5 < 33) {
                    ((MediaCodec) this.f3112p).stop();
                }
            } finally {
            }
        } catch (Throwable th) {
            if (!this.f3111o) {
                try {
                    int i6 = x1.y.f16720a;
                    if (i6 >= 30 && i6 < 33) {
                        ((MediaCodec) this.f3112p).stop();
                    }
                } finally {
                }
            }
            throw th;
        }
    }

    @Override // I1.k
    public void b(int i5, int i6, int i7, long j5) {
        ((l) this.f3114r).b(i5, i6, i7, j5);
    }

    @Override // I1.k
    public void e(Bundle bundle) {
        ((l) this.f3114r).e(bundle);
    }

    @Override // I1.k
    public void f(int i5, C1.c cVar, long j5, int i6) {
        ((l) this.f3114r).f(i5, cVar, j5, i6);
    }

    @Override // I1.k
    public void flush() {
        ((l) this.f3114r).flush();
        ((MediaCodec) this.f3112p).flush();
        f fVar = (f) this.f3113q;
        synchronized (fVar.f3129a) {
            fVar.f3140l++;
            Handler handler = fVar.f3131c;
            int i5 = x1.y.f16720a;
            handler.post(new I(3, fVar));
        }
        ((MediaCodec) this.f3112p).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030 A[Catch: all -> 0x0032, DONT_GENERATE, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:22:0x0034, B:26:0x003f, B:29:0x0043, B:31:0x0051, B:32:0x0078, B:35:0x006e, B:36:0x007a, B:37:0x007f, B:39:0x0080, B:40:0x0082, B:41:0x0083, B:42:0x0085, B:43:0x0086, B:44:0x0088), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0034 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:22:0x0034, B:26:0x003f, B:29:0x0043, B:31:0x0051, B:32:0x0078, B:35:0x006e, B:36:0x007a, B:37:0x007f, B:39:0x0080, B:40:0x0082, B:41:0x0083, B:42:0x0085, B:43:0x0086, B:44:0x0088), top: B:3:0x000e }] */
    @Override // I1.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int g(android.media.MediaCodec.BufferInfo r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.f3114r
            I1.l r0 = (I1.l) r0
            r0.a()
            java.lang.Object r0 = r12.f3113q
            I1.f r0 = (I1.f) r0
            java.lang.Object r1 = r0.f3129a
            monitor-enter(r1)
            java.lang.IllegalStateException r2 = r0.f3142n     // Catch: java.lang.Throwable -> L32
            r3 = 0
            if (r2 != 0) goto L86
            android.media.MediaCodec$CodecException r2 = r0.f3138j     // Catch: java.lang.Throwable -> L32
            if (r2 != 0) goto L83
            android.media.MediaCodec$CryptoException r2 = r0.f3139k     // Catch: java.lang.Throwable -> L32
            if (r2 != 0) goto L80
            long r2 = r0.f3140l     // Catch: java.lang.Throwable -> L32
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 > 0) goto L2c
            boolean r2 = r0.f3141m     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L2a
            goto L2c
        L2a:
            r2 = r3
            goto L2d
        L2c:
            r2 = r4
        L2d:
            r5 = -1
            if (r2 == 0) goto L34
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L32
            goto L79
        L32:
            r13 = move-exception
            goto L89
        L34:
            G.n r2 = r0.f3133e     // Catch: java.lang.Throwable -> L32
            int r6 = r2.f2637b     // Catch: java.lang.Throwable -> L32
            int r7 = r2.f2638c     // Catch: java.lang.Throwable -> L32
            if (r6 != r7) goto L3d
            r3 = r4
        L3d:
            if (r3 == 0) goto L41
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L32
            goto L79
        L41:
            if (r6 == r7) goto L7a
            java.lang.Object r3 = r2.f2640e     // Catch: java.lang.Throwable -> L32
            int[] r3 = (int[]) r3     // Catch: java.lang.Throwable -> L32
            r5 = r3[r6]     // Catch: java.lang.Throwable -> L32
            int r6 = r6 + r4
            int r3 = r2.f2639d     // Catch: java.lang.Throwable -> L32
            r3 = r3 & r6
            r2.f2637b = r3     // Catch: java.lang.Throwable -> L32
            if (r5 < 0) goto L6b
            android.media.MediaFormat r2 = r0.f3136h     // Catch: java.lang.Throwable -> L32
            x1.c.j(r2)     // Catch: java.lang.Throwable -> L32
            java.util.ArrayDeque r0 = r0.f3134f     // Catch: java.lang.Throwable -> L32
            java.lang.Object r0 = r0.remove()     // Catch: java.lang.Throwable -> L32
            android.media.MediaCodec$BufferInfo r0 = (android.media.MediaCodec.BufferInfo) r0     // Catch: java.lang.Throwable -> L32
            int r7 = r0.offset     // Catch: java.lang.Throwable -> L32
            int r8 = r0.size     // Catch: java.lang.Throwable -> L32
            long r9 = r0.presentationTimeUs     // Catch: java.lang.Throwable -> L32
            int r11 = r0.flags     // Catch: java.lang.Throwable -> L32
            r6 = r13
            r6.set(r7, r8, r9, r11)     // Catch: java.lang.Throwable -> L32
            goto L78
        L6b:
            r13 = -2
            if (r5 != r13) goto L78
            java.util.ArrayDeque r13 = r0.f3135g     // Catch: java.lang.Throwable -> L32
            java.lang.Object r13 = r13.remove()     // Catch: java.lang.Throwable -> L32
            android.media.MediaFormat r13 = (android.media.MediaFormat) r13     // Catch: java.lang.Throwable -> L32
            r0.f3136h = r13     // Catch: java.lang.Throwable -> L32
        L78:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L32
        L79:
            return r5
        L7a:
            java.lang.ArrayIndexOutOfBoundsException r13 = new java.lang.ArrayIndexOutOfBoundsException     // Catch: java.lang.Throwable -> L32
            r13.<init>()     // Catch: java.lang.Throwable -> L32
            throw r13     // Catch: java.lang.Throwable -> L32
        L80:
            r0.f3139k = r3     // Catch: java.lang.Throwable -> L32
            throw r2     // Catch: java.lang.Throwable -> L32
        L83:
            r0.f3138j = r3     // Catch: java.lang.Throwable -> L32
            throw r2     // Catch: java.lang.Throwable -> L32
        L86:
            r0.f3142n = r3     // Catch: java.lang.Throwable -> L32
            throw r2     // Catch: java.lang.Throwable -> L32
        L89:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L32
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.C0215c.g(android.media.MediaCodec$BufferInfo):int");
    }

    @Override // I1.k
    public void i(long j5, int i5) {
        ((MediaCodec) this.f3112p).releaseOutputBuffer(i5, j5);
    }

    @Override // I1.k
    public void j(int i5, boolean z4) {
        ((MediaCodec) this.f3112p).releaseOutputBuffer(i5, z4);
    }

    @Override // I1.k
    public void l(int i5) {
        ((MediaCodec) this.f3112p).setVideoScalingMode(i5);
    }

    @Override // I1.k
    public MediaFormat o() {
        MediaFormat mediaFormat;
        f fVar = (f) this.f3113q;
        synchronized (fVar.f3129a) {
            try {
                mediaFormat = fVar.f3136h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // I1.k
    public void p(O1.k kVar, Handler handler) {
        ((MediaCodec) this.f3112p).setOnFrameRenderedListener(new C0213a(this, kVar, 0), handler);
    }

    @Override // I1.k
    public ByteBuffer q(int i5) {
        return ((MediaCodec) this.f3112p).getInputBuffer(i5);
    }

    @Override // I1.k
    public void r(Surface surface) {
        ((MediaCodec) this.f3112p).setOutputSurface(surface);
    }

    @Override // I1.k
    public ByteBuffer s(int i5) {
        return ((MediaCodec) this.f3112p).getOutputBuffer(i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030 A[Catch: all -> 0x0032, DONT_GENERATE, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:22:0x0034, B:27:0x004e, B:29:0x0042, B:30:0x0050, B:31:0x0055, B:33:0x0056, B:34:0x0058, B:35:0x0059, B:36:0x005b, B:37:0x005c, B:38:0x005e), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0034 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:22:0x0034, B:27:0x004e, B:29:0x0042, B:30:0x0050, B:31:0x0055, B:33:0x0056, B:34:0x0058, B:35:0x0059, B:36:0x005b, B:37:0x005c, B:38:0x005e), top: B:3:0x000e }] */
    @Override // I1.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int u() {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f3114r
            I1.l r0 = (I1.l) r0
            r0.a()
            java.lang.Object r0 = r7.f3113q
            I1.f r0 = (I1.f) r0
            java.lang.Object r1 = r0.f3129a
            monitor-enter(r1)
            java.lang.IllegalStateException r2 = r0.f3142n     // Catch: java.lang.Throwable -> L32
            r3 = 0
            if (r2 != 0) goto L5c
            android.media.MediaCodec$CodecException r2 = r0.f3138j     // Catch: java.lang.Throwable -> L32
            if (r2 != 0) goto L59
            android.media.MediaCodec$CryptoException r2 = r0.f3139k     // Catch: java.lang.Throwable -> L32
            if (r2 != 0) goto L56
            long r2 = r0.f3140l     // Catch: java.lang.Throwable -> L32
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 > 0) goto L2c
            boolean r2 = r0.f3141m     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L2a
            goto L2c
        L2a:
            r2 = r3
            goto L2d
        L2c:
            r2 = r4
        L2d:
            r5 = -1
            if (r2 == 0) goto L34
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L32
            goto L4f
        L32:
            r0 = move-exception
            goto L5f
        L34:
            G.n r0 = r0.f3132d     // Catch: java.lang.Throwable -> L32
            int r2 = r0.f2637b     // Catch: java.lang.Throwable -> L32
            int r6 = r0.f2638c     // Catch: java.lang.Throwable -> L32
            if (r2 != r6) goto L3d
            r3 = r4
        L3d:
            if (r3 == 0) goto L40
            goto L4e
        L40:
            if (r2 == r6) goto L50
            java.lang.Object r3 = r0.f2640e     // Catch: java.lang.Throwable -> L32
            int[] r3 = (int[]) r3     // Catch: java.lang.Throwable -> L32
            r5 = r3[r2]     // Catch: java.lang.Throwable -> L32
            int r2 = r2 + r4
            int r3 = r0.f2639d     // Catch: java.lang.Throwable -> L32
            r2 = r2 & r3
            r0.f2637b = r2     // Catch: java.lang.Throwable -> L32
        L4e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L32
        L4f:
            return r5
        L50:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException     // Catch: java.lang.Throwable -> L32
            r0.<init>()     // Catch: java.lang.Throwable -> L32
            throw r0     // Catch: java.lang.Throwable -> L32
        L56:
            r0.f3139k = r3     // Catch: java.lang.Throwable -> L32
            throw r2     // Catch: java.lang.Throwable -> L32
        L59:
            r0.f3138j = r3     // Catch: java.lang.Throwable -> L32
            throw r2     // Catch: java.lang.Throwable -> L32
        L5c:
            r0.f3142n = r3     // Catch: java.lang.Throwable -> L32
            throw r2     // Catch: java.lang.Throwable -> L32
        L5f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L32
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.C0215c.u():int");
    }

    @Override // I1.k
    public boolean v(s sVar) {
        f fVar = (f) this.f3113q;
        synchronized (fVar.f3129a) {
            fVar.f3143o = sVar;
        }
        return true;
    }

    public C0215c(MediaCodec mediaCodec, HandlerThread handlerThread, l lVar) {
        this.f3112p = mediaCodec;
        this.f3113q = new f(handlerThread);
        this.f3114r = lVar;
        this.f3110n = 0;
    }
}
