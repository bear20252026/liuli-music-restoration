package B0;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import f0.C0700d;

/* loaded from: classes.dex */
public final class a extends ActionMode.Callback2 {

    /* renamed from: a, reason: collision with root package name */
    public final b f339a;

    public a(b bVar) {
        this.f339a = bVar;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return this.f339a.m(actionMode, menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        this.f339a.n(actionMode, menu);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        B3.a aVar = (B3.a) this.f339a.f340a;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        C0700d c0700d = (C0700d) this.f339a.f345f;
        if (rect != null) {
            rect.set((int) c0700d.f9517a, (int) c0700d.f9518b, (int) c0700d.f9519c, (int) c0700d.f9520d);
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        b bVar = this.f339a;
        bVar.getClass();
        if (actionMode == null || menu == null) {
            return false;
        }
        b.d(menu, 1, (B3.a) bVar.f341b);
        b.d(menu, 2, (B3.a) bVar.f342c);
        b.d(menu, 3, (B3.a) bVar.f343d);
        b.d(menu, 4, (B3.a) bVar.f344e);
        return true;
    }
}
