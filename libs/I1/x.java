package I1;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final String f3238a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f3239b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3240c;

    public x(String str, boolean z4, boolean z5) {
        this.f3238a = str;
        this.f3239b = z4;
        this.f3240c = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != x.class) {
            return false;
        }
        x xVar = (x) obj;
        return TextUtils.equals(this.f3238a, xVar.f3238a) && this.f3239b == xVar.f3239b && this.f3240c == xVar.f3240c;
    }

    public final int hashCode() {
        return ((B1.s.a(31, 31, this.f3238a) + (this.f3239b ? 1231 : 1237)) * 31) + (this.f3240c ? 1231 : 1237);
    }
}
