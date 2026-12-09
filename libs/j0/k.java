package j0;

import android.graphics.Outline;
import g0.C0732i;
import g0.J;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f10327a = new Object();

    public final void a(Outline outline, J j5) {
        if (!(j5 instanceof C0732i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((C0732i) j5).f9667a);
    }
}
