package F1;

import android.media.AudioTrack;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public final B f2229a;

    /* renamed from: b, reason: collision with root package name */
    public int f2230b;

    /* renamed from: c, reason: collision with root package name */
    public long f2231c;

    /* renamed from: d, reason: collision with root package name */
    public long f2232d;

    /* renamed from: e, reason: collision with root package name */
    public long f2233e;

    /* renamed from: f, reason: collision with root package name */
    public long f2234f;

    public C(AudioTrack audioTrack) {
        this.f2229a = new B(audioTrack);
        a();
    }

    public final void a() {
        if (this.f2229a != null) {
            b(0);
        }
    }

    public final void b(int i5) {
        this.f2230b = i5;
        if (i5 == 0) {
            this.f2233e = 0L;
            this.f2234f = -1L;
            this.f2231c = System.nanoTime() / 1000;
            this.f2232d = 10000L;
            return;
        }
        if (i5 == 1) {
            this.f2232d = 10000L;
            return;
        }
        if (i5 == 2 || i5 == 3) {
            this.f2232d = 10000000L;
        } else {
            if (i5 != 4) {
                throw new IllegalStateException();
            }
            this.f2232d = 500000L;
        }
    }
}
