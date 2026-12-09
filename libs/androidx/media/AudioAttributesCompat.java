package androidx.media;

import J2.d;
import android.util.SparseIntArray;

/* loaded from: classes.dex */
public class AudioAttributesCompat implements d {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f8597b = 0;

    /* renamed from: a, reason: collision with root package name */
    public AudioAttributesImpl f8598a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f8598a;
        return audioAttributesImpl == null ? audioAttributesCompat.f8598a == null : audioAttributesImpl.equals(audioAttributesCompat.f8598a);
    }

    public final int hashCode() {
        return this.f8598a.hashCode();
    }

    public final String toString() {
        return this.f8598a.toString();
    }
}
