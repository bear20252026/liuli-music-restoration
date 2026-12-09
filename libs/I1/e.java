package I1;

import B2.e0;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class e implements l {

    /* renamed from: t, reason: collision with root package name */
    public static final ArrayDeque f3121t = new ArrayDeque();

    /* renamed from: u, reason: collision with root package name */
    public static final Object f3122u = new Object();

    /* renamed from: n, reason: collision with root package name */
    public final MediaCodec f3123n;

    /* renamed from: o, reason: collision with root package name */
    public final HandlerThread f3124o;

    /* renamed from: p, reason: collision with root package name */
    public A2.B f3125p;

    /* renamed from: q, reason: collision with root package name */
    public final AtomicReference f3126q;

    /* renamed from: r, reason: collision with root package name */
    public final e0 f3127r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f3128s;

    /* JADX WARN: Type inference failed for: r0v0, types: [B2.e0, java.lang.Object] */
    public e(MediaCodec mediaCodec, HandlerThread handlerThread) {
        ?? obj = new Object();
        this.f3123n = mediaCodec;
        this.f3124o = handlerThread;
        this.f3127r = obj;
        this.f3126q = new AtomicReference();
    }

    public static d c() {
        ArrayDeque arrayDeque = f3121t;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new d();
                }
                return (d) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // I1.l
    public final void a() {
        RuntimeException runtimeException = (RuntimeException) this.f3126q.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // I1.l
    public final void b(int i5, int i6, int i7, long j5) {
        a();
        d c5 = c();
        c5.f3115a = i5;
        c5.f3116b = 0;
        c5.f3117c = i6;
        c5.f3119e = j5;
        c5.f3120f = i7;
        A2.B b5 = this.f3125p;
        int i8 = x1.y.f16720a;
        b5.obtainMessage(1, c5).sendToTarget();
    }

    @Override // I1.l
    public final void e(Bundle bundle) {
        a();
        A2.B b5 = this.f3125p;
        int i5 = x1.y.f16720a;
        b5.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // I1.l
    public final void f(int i5, C1.c cVar, long j5, int i6) {
        a();
        d c5 = c();
        c5.f3115a = i5;
        c5.f3116b = 0;
        c5.f3117c = 0;
        c5.f3119e = j5;
        c5.f3120f = i6;
        int i7 = cVar.f1135f;
        MediaCodec.CryptoInfo cryptoInfo = c5.f3118d;
        cryptoInfo.numSubSamples = i7;
        int[] iArr = cVar.f1133d;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 == null || iArr2.length < iArr.length) {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = cVar.f1134e;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 == null || iArr4.length < iArr3.length) {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            } else {
                System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = cVar.f1131b;
        byte[] bArr2 = cryptoInfo.key;
        if (bArr != null) {
            if (bArr2 == null || bArr2.length < bArr.length) {
                bArr2 = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            }
        }
        bArr2.getClass();
        cryptoInfo.key = bArr2;
        byte[] bArr3 = cVar.f1130a;
        byte[] bArr4 = cryptoInfo.iv;
        if (bArr3 != null) {
            if (bArr4 == null || bArr4.length < bArr3.length) {
                bArr4 = Arrays.copyOf(bArr3, bArr3.length);
            } else {
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            }
        }
        bArr4.getClass();
        cryptoInfo.iv = bArr4;
        cryptoInfo.mode = cVar.f1132c;
        if (x1.y.f16720a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.f1136g, cVar.f1137h));
        }
        this.f3125p.obtainMessage(2, c5).sendToTarget();
    }

    @Override // I1.l
    public final void flush() {
        if (this.f3128s) {
            try {
                A2.B b5 = this.f3125p;
                b5.getClass();
                b5.removeCallbacksAndMessages(null);
                e0 e0Var = this.f3127r;
                e0Var.d();
                A2.B b6 = this.f3125p;
                b6.getClass();
                b6.obtainMessage(3).sendToTarget();
                e0Var.c();
            } catch (InterruptedException e5) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e5);
            }
        }
    }

    @Override // I1.l
    public final void shutdown() {
        if (this.f3128s) {
            flush();
            this.f3124o.quit();
        }
        this.f3128s = false;
    }

    @Override // I1.l
    public final void start() {
        if (this.f3128s) {
            return;
        }
        HandlerThread handlerThread = this.f3124o;
        handlerThread.start();
        this.f3125p = new A2.B(this, handlerThread.getLooper(), 4);
        this.f3128s = true;
    }
}
