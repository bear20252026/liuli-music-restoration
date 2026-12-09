package E1;

import android.media.metrics.LogSessionId;
import java.util.Objects;
import x1.y;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final String f1975a;

    /* renamed from: b, reason: collision with root package name */
    public final k f1976b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1977c;

    static {
        if (y.f16720a < 31) {
            new l("");
        } else {
            new l(k.f1973b, "");
        }
    }

    public l(String str) {
        x1.c.i(y.f16720a < 31);
        this.f1975a = str;
        this.f1976b = null;
        this.f1977c = new Object();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Objects.equals(this.f1975a, lVar.f1975a) && Objects.equals(this.f1976b, lVar.f1976b) && Objects.equals(this.f1977c, lVar.f1977c);
    }

    public final int hashCode() {
        return Objects.hash(this.f1975a, this.f1976b, this.f1977c);
    }

    public l(LogSessionId logSessionId, String str) {
        this(new k(logSessionId), str);
    }

    public l(k kVar, String str) {
        this.f1976b = kVar;
        this.f1975a = str;
        this.f1977c = new Object();
    }
}
