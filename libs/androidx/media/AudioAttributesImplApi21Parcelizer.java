package androidx.media;

import J2.b;
import android.media.AudioAttributes;

/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(b bVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f8599a = (AudioAttributes) bVar.g(audioAttributesImplApi21.f8599a, 1);
        audioAttributesImplApi21.f8600b = bVar.f(audioAttributesImplApi21.f8600b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, b bVar) {
        bVar.getClass();
        bVar.k(audioAttributesImplApi21.f8599a, 1);
        bVar.j(audioAttributesImplApi21.f8600b, 2);
    }
}
