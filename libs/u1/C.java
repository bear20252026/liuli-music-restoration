package u1;

import android.net.Uri;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: d, reason: collision with root package name */
    public static final C f14928d = new C(new B2.C(20));

    /* renamed from: e, reason: collision with root package name */
    public static final String f14929e;

    /* renamed from: f, reason: collision with root package name */
    public static final String f14930f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f14931g;

    /* renamed from: a, reason: collision with root package name */
    public final Uri f14932a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14933b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f14934c;

    static {
        int i5 = x1.y.f16720a;
        f14929e = Integer.toString(0, 36);
        f14930f = Integer.toString(1, 36);
        f14931g = Integer.toString(2, 36);
    }

    public C(B2.C c5) {
        this.f14932a = (Uri) c5.f450o;
        this.f14933b = (String) c5.f451p;
        this.f14934c = (Bundle) c5.f452q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c5 = (C) obj;
        if (x1.y.a(this.f14932a, c5.f14932a) && x1.y.a(this.f14933b, c5.f14933b)) {
            if ((this.f14934c == null) == (c5.f14934c == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Uri uri = this.f14932a;
        int hashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        String str = this.f14933b;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f14934c != null ? 1 : 0);
    }
}
