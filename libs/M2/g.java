package M2;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f5434a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5435b;

    public g(BitmapDrawable bitmapDrawable, boolean z4) {
        this.f5434a = bitmapDrawable;
        this.f5435b = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (C3.l.a(this.f5434a, gVar.f5434a) && this.f5435b == gVar.f5435b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5435b) + (this.f5434a.hashCode() * 31);
    }
}
