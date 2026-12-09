package h1;

import android.view.DisplayCutout;
import java.util.Objects;

/* renamed from: h1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0789e {

    /* renamed from: a, reason: collision with root package name */
    public final DisplayCutout f9921a;

    public C0789e(DisplayCutout displayCutout) {
        this.f9921a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0789e.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f9921a, ((C0789e) obj).f9921a);
    }

    public final int hashCode() {
        int hashCode;
        DisplayCutout displayCutout = this.f9921a;
        if (displayCutout == null) {
            return 0;
        }
        hashCode = displayCutout.hashCode();
        return hashCode;
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f9921a + "}";
    }
}
