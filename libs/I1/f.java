package I1;

import D1.N;
import G.C0185n;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class f extends MediaCodec.Callback {

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f3130b;

    /* renamed from: c, reason: collision with root package name */
    public Handler f3131c;

    /* renamed from: h, reason: collision with root package name */
    public MediaFormat f3136h;

    /* renamed from: i, reason: collision with root package name */
    public MediaFormat f3137i;

    /* renamed from: j, reason: collision with root package name */
    public MediaCodec.CodecException f3138j;

    /* renamed from: k, reason: collision with root package name */
    public MediaCodec.CryptoException f3139k;

    /* renamed from: l, reason: collision with root package name */
    public long f3140l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3141m;

    /* renamed from: n, reason: collision with root package name */
    public IllegalStateException f3142n;

    /* renamed from: o, reason: collision with root package name */
    public s f3143o;

    /* renamed from: a, reason: collision with root package name */
    public final Object f3129a = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final C0185n f3132d = new C0185n();

    /* renamed from: e, reason: collision with root package name */
    public final C0185n f3133e = new C0185n();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayDeque f3134f = new ArrayDeque();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayDeque f3135g = new ArrayDeque();

    public f(HandlerThread handlerThread) {
        this.f3130b = handlerThread;
    }

    public final void a() {
        ArrayDeque arrayDeque = this.f3135g;
        if (!arrayDeque.isEmpty()) {
            this.f3137i = (MediaFormat) arrayDeque.getLast();
        }
        C0185n c0185n = this.f3132d;
        c0185n.f2638c = c0185n.f2637b;
        C0185n c0185n2 = this.f3133e;
        c0185n2.f2638c = c0185n2.f2637b;
        this.f3134f.clear();
        arrayDeque.clear();
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f3129a) {
            this.f3139k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f3129a) {
            this.f3138j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i5) {
        N n5;
        synchronized (this.f3129a) {
            this.f3132d.a(i5);
            s sVar = this.f3143o;
            if (sVar != null && (n5 = sVar.f3166a.f3202T) != null) {
                n5.a();
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i5, MediaCodec.BufferInfo bufferInfo) {
        N n5;
        synchronized (this.f3129a) {
            try {
                MediaFormat mediaFormat = this.f3137i;
                if (mediaFormat != null) {
                    this.f3133e.a(-2);
                    this.f3135g.add(mediaFormat);
                    this.f3137i = null;
                }
                this.f3133e.a(i5);
                this.f3134f.add(bufferInfo);
                s sVar = this.f3143o;
                if (sVar != null && (n5 = sVar.f3166a.f3202T) != null) {
                    n5.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f3129a) {
            this.f3133e.a(-2);
            this.f3135g.add(mediaFormat);
            this.f3137i = null;
        }
    }
}
