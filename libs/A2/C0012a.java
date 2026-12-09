package A2;

import android.media.AudioAttributes;
import java.util.Objects;

/* renamed from: A2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0012a {

    /* renamed from: a, reason: collision with root package name */
    public final AudioAttributes f201a;

    public C0012a(AudioAttributes audioAttributes) {
        this.f201a = audioAttributes;
    }

    public final int a() {
        AudioAttributes audioAttributes = this.f201a;
        audioAttributes.getClass();
        return audioAttributes.getContentType();
    }

    public final int b() {
        AudioAttributes audioAttributes = this.f201a;
        audioAttributes.getClass();
        return audioAttributes.getFlags();
    }

    public final int c() {
        AudioAttributes audioAttributes = this.f201a;
        audioAttributes.getClass();
        return audioAttributes.getUsage();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0012a) {
            return Objects.equals(this.f201a, ((C0012a) obj).f201a);
        }
        return false;
    }

    public final int hashCode() {
        AudioAttributes audioAttributes = this.f201a;
        audioAttributes.getClass();
        return audioAttributes.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f201a;
    }
}
