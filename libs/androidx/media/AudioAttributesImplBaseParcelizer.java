package androidx.media;

import J2.b;

/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(b bVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f8601a = bVar.f(audioAttributesImplBase.f8601a, 1);
        audioAttributesImplBase.f8602b = bVar.f(audioAttributesImplBase.f8602b, 2);
        audioAttributesImplBase.f8603c = bVar.f(audioAttributesImplBase.f8603c, 3);
        audioAttributesImplBase.f8604d = bVar.f(audioAttributesImplBase.f8604d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, b bVar) {
        bVar.getClass();
        bVar.j(audioAttributesImplBase.f8601a, 1);
        bVar.j(audioAttributesImplBase.f8602b, 2);
        bVar.j(audioAttributesImplBase.f8603c, 3);
        bVar.j(audioAttributesImplBase.f8604d, 4);
    }
}
