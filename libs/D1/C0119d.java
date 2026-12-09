package D1;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import u1.C1518e;
import v.AbstractC1557c;

/* renamed from: D1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0119d {

    /* renamed from: a, reason: collision with root package name */
    public final AudioManager f1528a;

    /* renamed from: b, reason: collision with root package name */
    public final C0118c f1529b;

    /* renamed from: c, reason: collision with root package name */
    public final J f1530c;

    /* renamed from: d, reason: collision with root package name */
    public C1518e f1531d;

    /* renamed from: e, reason: collision with root package name */
    public int f1532e;

    /* renamed from: f, reason: collision with root package name */
    public int f1533f;

    /* renamed from: g, reason: collision with root package name */
    public float f1534g = 1.0f;

    /* renamed from: h, reason: collision with root package name */
    public AudioFocusRequest f1535h;

    public C0119d(Context context, Handler handler, J j5) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        audioManager.getClass();
        this.f1528a = audioManager;
        this.f1530c = j5;
        this.f1529b = new C0118c(this, handler);
        this.f1532e = 0;
    }

    public final void a() {
        int i5 = this.f1532e;
        if (i5 == 1 || i5 == 0) {
            return;
        }
        int i6 = x1.y.f16720a;
        AudioManager audioManager = this.f1528a;
        if (i6 < 26) {
            audioManager.abandonAudioFocus(this.f1529b);
            return;
        }
        AudioFocusRequest audioFocusRequest = this.f1535h;
        if (audioFocusRequest != null) {
            audioManager.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0023, code lost:
    
        if (r7.f15180a == 1) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(u1.C1518e r7) {
        /*
            r6 = this;
            u1.e r0 = r6.f1531d
            boolean r0 = x1.y.a(r0, r7)
            if (r0 != 0) goto L3b
            r6.f1531d = r7
            r0 = 0
            r1 = 1
            if (r7 != 0) goto L10
        Le:
            r2 = r0
            goto L2f
        L10:
            r2 = 3
            r3 = 2
            java.lang.String r4 = "AudioFocusManager"
            int r5 = r7.f15182c
            switch(r5) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L25;
                case 3: goto Le;
                case 4: goto L25;
                case 5: goto L2f;
                case 6: goto L2f;
                case 7: goto L2f;
                case 8: goto L2f;
                case 9: goto L2f;
                case 10: goto L2f;
                case 11: goto L21;
                case 12: goto L2f;
                case 13: goto L2f;
                case 14: goto L27;
                case 15: goto L19;
                case 16: goto L1f;
                default: goto L19;
            }
        L19:
            java.lang.String r7 = "Unidentified audio usage: "
            f1.AbstractC0703a.q(r7, r5, r4)
            goto Le
        L1f:
            r2 = 4
            goto L2f
        L21:
            int r7 = r7.f15180a
            if (r7 != r1) goto L2f
        L25:
            r2 = r3
            goto L2f
        L27:
            r2 = r1
            goto L2f
        L29:
            java.lang.String r7 = "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default."
            x1.c.x(r4, r7)
            goto L27
        L2f:
            r6.f1533f = r2
            if (r2 == r1) goto L35
            if (r2 != 0) goto L36
        L35:
            r0 = r1
        L36:
            java.lang.String r7 = "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME."
            x1.c.c(r7, r0)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: D1.C0119d.b(u1.e):void");
    }

    public final void c(int i5) {
        if (this.f1532e == i5) {
            return;
        }
        this.f1532e = i5;
        float f5 = i5 == 4 ? 0.2f : 1.0f;
        if (this.f1534g == f5) {
            return;
        }
        this.f1534g = f5;
        J j5 = this.f1530c;
        if (j5 != null) {
            M m2 = j5.f1342a;
            m2.p1(1, 2, Float.valueOf(m2.f1365T * m2.f1400y.f1534g));
        }
    }

    public final int d(int i5, boolean z4) {
        int requestAudioFocus;
        int i6 = 0;
        r1 = false;
        boolean z5 = false;
        if (i5 == 1 || this.f1533f != 1) {
            a();
            c(0);
            return 1;
        }
        if (!z4) {
            int i7 = this.f1532e;
            if (i7 != 1) {
                return i7 != 3 ? 1 : 0;
            }
            return -1;
        }
        if (this.f1532e == 2) {
            return 1;
        }
        int i8 = x1.y.f16720a;
        AudioManager audioManager = this.f1528a;
        C0118c c0118c = this.f1529b;
        if (i8 >= 26) {
            AudioFocusRequest audioFocusRequest = this.f1535h;
            if (audioFocusRequest == null) {
                AudioFocusRequest.Builder builder = audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f1533f) : new AudioFocusRequest.Builder(this.f1535h);
                C1518e c1518e = this.f1531d;
                if (c1518e != null && c1518e.f15180a == 1) {
                    z5 = true;
                }
                c1518e.getClass();
                this.f1535h = builder.setAudioAttributes((AudioAttributes) c1518e.b().f15096a).setWillPauseWhenDucked(z5).setOnAudioFocusChangeListener(c0118c).build();
            }
            requestAudioFocus = audioManager.requestAudioFocus(this.f1535h);
        } else {
            C1518e c1518e2 = this.f1531d;
            c1518e2.getClass();
            int i9 = c1518e2.f15182c;
            if (i9 != 13) {
                switch (i9) {
                    case 2:
                        break;
                    case 3:
                        i6 = 8;
                        break;
                    case 4:
                        i6 = 4;
                        break;
                    case AbstractC1557c.f15657f /* 5 */:
                    case 7:
                    case 8:
                    case AbstractC1557c.f15654c /* 9 */:
                    case AbstractC1557c.f15656e /* 10 */:
                        i6 = 5;
                        break;
                    case AbstractC1557c.f15655d /* 6 */:
                        i6 = 2;
                        break;
                    default:
                        i6 = 3;
                        break;
                }
            } else {
                i6 = 1;
            }
            requestAudioFocus = audioManager.requestAudioFocus(c0118c, i6, this.f1533f);
        }
        if (requestAudioFocus == 1) {
            c(2);
            return 1;
        }
        c(1);
        return -1;
    }
}
