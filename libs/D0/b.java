package D0;

import B1.s;
import C3.l;
import android.content.res.Resources;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Resources.Theme f1321a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1322b;

    public b(Resources.Theme theme, int i5) {
        this.f1321a = theme;
        this.f1322b = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.a(this.f1321a, bVar.f1321a) && this.f1322b == bVar.f1322b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1322b) + (this.f1321a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Key(theme=");
        sb.append(this.f1321a);
        sb.append(", id=");
        return s.j(sb, this.f1322b, ')');
    }
}
