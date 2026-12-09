package P2;

import android.graphics.drawable.Drawable;
import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class d extends e {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f6422a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f6423b;

    /* renamed from: c, reason: collision with root package name */
    public final M2.f f6424c;

    public d(Drawable drawable, boolean z4, M2.f fVar) {
        this.f6422a = drawable;
        this.f6423b = z4;
        this.f6424c = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (C3.l.a(this.f6422a, dVar.f6422a) && this.f6423b == dVar.f6423b && this.f6424c == dVar.f6424c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6424c.hashCode() + AbstractC0703a.d(this.f6422a.hashCode() * 31, 31, this.f6423b);
    }
}
