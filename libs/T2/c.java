package T2;

import C3.l;
import android.graphics.Bitmap;
import java.util.Map;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f7223a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f7224b;

    public c(Bitmap bitmap, Map map) {
        this.f7223a = bitmap;
        this.f7224b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (l.a(this.f7223a, cVar.f7223a) && l.a(this.f7224b, cVar.f7224b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7224b.hashCode() + (this.f7223a.hashCode() * 31);
    }

    public final String toString() {
        return "Value(bitmap=" + this.f7223a + ", extras=" + this.f7224b + ')';
    }
}
