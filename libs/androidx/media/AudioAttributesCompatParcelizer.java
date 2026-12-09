package androidx.media;

import J2.b;
import J2.d;

/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(b bVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        d dVar = audioAttributesCompat.f8598a;
        if (bVar.e(1)) {
            dVar = bVar.h();
        }
        audioAttributesCompat.f8598a = (AudioAttributesImpl) dVar;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, b bVar) {
        bVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f8598a;
        bVar.i(1);
        bVar.l(audioAttributesImpl);
    }
}
