package h1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: b, reason: collision with root package name */
    public static final U f9912b;

    /* renamed from: a, reason: collision with root package name */
    public final Q f9913a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f9912b = P.f9909q;
        } else {
            f9912b = Q.f9910b;
        }
    }

    public U(WindowInsets windowInsets) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 30) {
            this.f9913a = new P(this, windowInsets);
            return;
        }
        if (i5 >= 29) {
            this.f9913a = new O(this, windowInsets);
        } else if (i5 >= 28) {
            this.f9913a = new M(this, windowInsets);
        } else {
            this.f9913a = new L(this, windowInsets);
        }
    }

    public static U b(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        U u4 = new U(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            int i5 = AbstractC0803t.f9936a;
            U a5 = AbstractC0798n.a(view);
            Q q5 = u4.f9913a;
            q5.q(a5);
            q5.d(view.getRootView());
        }
        return u4;
    }

    public final WindowInsets a() {
        Q q5 = this.f9913a;
        if (q5 instanceof K) {
            return ((K) q5).f9900c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        return Objects.equals(this.f9913a, ((U) obj).f9913a);
    }

    public final int hashCode() {
        Q q5 = this.f9913a;
        if (q5 == null) {
            return 0;
        }
        return q5.hashCode();
    }

    public U() {
        this.f9913a = new Q(this);
    }
}
