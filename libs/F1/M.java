package F1;

import android.media.AudioAttributes;
import android.media.AudioTrack;
import u1.C1518e;
import u1.C1530q;
import v.AbstractC1557c;
import v1.C1580a;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public final C1530q f2287a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2288b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2289c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2290d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2291e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2292f;

    /* renamed from: g, reason: collision with root package name */
    public final int f2293g;

    /* renamed from: h, reason: collision with root package name */
    public final int f2294h;

    /* renamed from: i, reason: collision with root package name */
    public final C1580a f2295i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f2296j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f2297k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f2298l;

    public M(C1530q c1530q, int i5, int i6, int i7, int i8, int i9, int i10, int i11, C1580a c1580a, boolean z4, boolean z5, boolean z6) {
        this.f2287a = c1530q;
        this.f2288b = i5;
        this.f2289c = i6;
        this.f2290d = i7;
        this.f2291e = i8;
        this.f2292f = i9;
        this.f2293g = i10;
        this.f2294h = i11;
        this.f2295i = c1580a;
        this.f2296j = z4;
        this.f2297k = z5;
        this.f2298l = z6;
    }

    public static AudioAttributes c(C1518e c1518e, boolean z4) {
        return z4 ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : (AudioAttributes) c1518e.b().f15096a;
    }

    public final AudioTrack a(C1518e c1518e, int i5) {
        int i6 = this.f2289c;
        try {
            AudioTrack b5 = b(c1518e, i5);
            int state = b5.getState();
            if (state == 1) {
                return b5;
            }
            try {
                b5.release();
            } catch (Exception unused) {
            }
            throw new C0169x(state, this.f2291e, this.f2292f, this.f2294h, this.f2287a, i6 == 1, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e5) {
            throw new C0169x(0, this.f2291e, this.f2292f, this.f2294h, this.f2287a, i6 == 1, e5);
        }
    }

    public final AudioTrack b(C1518e c1518e, int i5) {
        char c5;
        AudioTrack.Builder offloadedPlayback;
        int i6 = x1.y.f16720a;
        char c6 = 0;
        boolean z4 = this.f2298l;
        int i7 = this.f2291e;
        int i8 = this.f2293g;
        int i9 = this.f2292f;
        if (i6 >= 29) {
            offloadedPlayback = new AudioTrack.Builder().setAudioAttributes(c(c1518e, z4)).setAudioFormat(x1.y.o(i7, i9, i8)).setTransferMode(1).setBufferSizeInBytes(this.f2294h).setSessionId(i5).setOffloadedPlayback(this.f2289c == 1);
            return offloadedPlayback.build();
        }
        if (i6 >= 21) {
            return new AudioTrack(c(c1518e, z4), x1.y.o(i7, i9, i8), this.f2294h, 1, i5);
        }
        int i10 = c1518e.f15182c;
        if (i10 != 13) {
            switch (i10) {
                case 2:
                    break;
                case 3:
                    c5 = '\b';
                    break;
                case 4:
                    c5 = 4;
                    break;
                case AbstractC1557c.f15657f /* 5 */:
                case 7:
                case 8:
                case AbstractC1557c.f15654c /* 9 */:
                case AbstractC1557c.f15656e /* 10 */:
                    c5 = 5;
                    break;
                case AbstractC1557c.f15655d /* 6 */:
                    c5 = 2;
                    break;
                default:
                    c5 = 3;
                    break;
            }
            c6 = c5;
        } else {
            c6 = 1;
        }
        if (i5 == 0) {
            return new AudioTrack(c6, this.f2291e, this.f2292f, this.f2293g, this.f2294h, 1);
        }
        return new AudioTrack(c6, this.f2291e, this.f2292f, this.f2293g, this.f2294h, 1, i5);
    }
}
