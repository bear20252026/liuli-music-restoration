package A2;

import android.text.TextUtils;
import java.util.Objects;

/* loaded from: classes.dex */
public class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f234a;

    /* renamed from: b, reason: collision with root package name */
    public final int f235b;

    /* renamed from: c, reason: collision with root package name */
    public final int f236c;

    public j0(int i5, int i6, String str) {
        this.f234a = str;
        this.f235b = i5;
        this.f236c = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        int i5 = this.f236c;
        String str = this.f234a;
        int i6 = this.f235b;
        return (i6 < 0 || j0Var.f235b < 0) ? TextUtils.equals(str, j0Var.f234a) && i5 == j0Var.f236c : TextUtils.equals(str, j0Var.f234a) && i6 == j0Var.f235b && i5 == j0Var.f236c;
    }

    public final int hashCode() {
        return Objects.hash(this.f234a, Integer.valueOf(this.f236c));
    }
}
