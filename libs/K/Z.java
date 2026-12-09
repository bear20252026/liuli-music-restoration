package K;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes.dex */
public final class Z extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3852a;

    public /* synthetic */ Z(int i5) {
        this.f3852a = i5;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Outline outline2;
        switch (this.f3852a) {
            case 0:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
            case 1:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
            case 2:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
            case 3:
                if (!(view instanceof j0.o) || (outline2 = ((j0.o) view).f10336r) == null) {
                    return;
                }
                outline.set(outline2);
                return;
            default:
                C3.l.d(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
                Outline b5 = ((z0.Q0) view).f17437r.b();
                C3.l.c(b5);
                outline.set(b5);
                return;
        }
    }
}
