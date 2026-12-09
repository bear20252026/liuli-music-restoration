package z0;

import android.view.ActionMode;
import android.view.View;

/* loaded from: classes.dex */
public final class M0 {

    /* renamed from: a, reason: collision with root package name */
    public static final M0 f17414a = new Object();

    public final void a(ActionMode actionMode) {
        actionMode.invalidateContentRect();
    }

    public final ActionMode b(View view, ActionMode.Callback callback, int i5) {
        return view.startActionMode(callback, i5);
    }
}
