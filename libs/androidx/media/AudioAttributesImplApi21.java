package androidx.media;

import android.media.AudioAttributes;

/* loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    public AudioAttributes f8599a;

    /* renamed from: b, reason: collision with root package name */
    public int f8600b = -1;

    public final boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f8599a.equals(((AudioAttributesImplApi21) obj).f8599a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8599a.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f8599a;
    }
}
