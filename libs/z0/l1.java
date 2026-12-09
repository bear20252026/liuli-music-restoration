package z0;

import android.view.ViewParent;

/* loaded from: classes.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public static final l1 f17576a = new Object();

    public final void a(C1842s c1842s) {
        ViewParent parent = c1842s.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(c1842s, c1842s);
        }
    }
}
