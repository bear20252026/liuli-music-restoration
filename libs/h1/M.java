package h1;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* loaded from: classes.dex */
public class M extends L {
    public M(U u4, WindowInsets windowInsets) {
        super(u4, windowInsets);
    }

    @Override // h1.Q
    public U a() {
        WindowInsets consumeDisplayCutout;
        consumeDisplayCutout = this.f9900c.consumeDisplayCutout();
        return U.b(null, consumeDisplayCutout);
    }

    @Override // h1.Q
    public C0789e e() {
        DisplayCutout displayCutout;
        displayCutout = this.f9900c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0789e(displayCutout);
    }

    @Override // h1.K, h1.Q
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m2 = (M) obj;
        return Objects.equals(this.f9900c, m2.f9900c) && Objects.equals(this.f9904g, m2.f9904g);
    }

    @Override // h1.Q
    public int hashCode() {
        return this.f9900c.hashCode();
    }
}
