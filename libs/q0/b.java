package q0;

import C3.l;
import android.view.KeyEvent;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final KeyEvent f13946a;

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return l.a(this.f13946a, ((b) obj).f13946a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13946a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f13946a + ')';
    }
}
