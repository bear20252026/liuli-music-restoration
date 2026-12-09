package O0;

import C3.l;
import java.util.Locale;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Locale f6183a;

    public a(Locale locale) {
        this.f6183a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return l.a(this.f6183a.toLanguageTag(), ((a) obj).f6183a.toLanguageTag());
    }

    public final int hashCode() {
        return this.f6183a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f6183a.toLanguageTag();
    }
}
