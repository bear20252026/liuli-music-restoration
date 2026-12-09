package F1;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import c3.AbstractC0582K;
import c3.AbstractC0584M;
import c3.AbstractC0586O;
import c3.C0579H;
import c3.u0;
import u1.C1518e;

/* renamed from: F1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0149c {
    public static AbstractC0582K a(C1518e c1518e) {
        boolean isDirectPlaybackSupported;
        C0579H j5 = AbstractC0582K.j();
        AbstractC0584M abstractC0584M = C0152f.f2425e;
        AbstractC0586O abstractC0586O = abstractC0584M.f8811o;
        if (abstractC0586O == null) {
            abstractC0586O = abstractC0584M.d();
            abstractC0584M.f8811o = abstractC0586O;
        }
        u0 it = abstractC0586O.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            if (x1.y.f16720a >= x1.y.n(intValue)) {
                isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), (AudioAttributes) c1518e.b().f15096a);
                if (isDirectPlaybackSupported) {
                    j5.a(num);
                }
            }
        }
        j5.a(2);
        return j5.h();
    }

    public static int b(int i5, int i6, C1518e c1518e) {
        boolean isDirectPlaybackSupported;
        for (int i7 = 10; i7 > 0; i7--) {
            int p4 = x1.y.p(i7);
            if (p4 != 0) {
                isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i5).setSampleRate(i6).setChannelMask(p4).build(), (AudioAttributes) c1518e.b().f15096a);
                if (isDirectPlaybackSupported) {
                    return i7;
                }
            }
        }
        return 0;
    }
}
