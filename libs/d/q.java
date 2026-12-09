package d;

import android.os.Build;
import android.view.View;
import android.view.Window;
import h1.C0792h;
import h1.V;
import h1.W;

/* loaded from: classes.dex */
public class q extends p {
    /* JADX WARN: Type inference failed for: r2v10, types: [h1.h, h1.j] */
    @Override // d.o
    public void b(G g5, G g6, Window window, View view, boolean z4, boolean z5) {
        C3.l.f(g5, "statusBarStyle");
        C3.l.f(g6, "navigationBarStyle");
        C3.l.f(window, "window");
        C3.l.f(view, "view");
        e3.d.V(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(true);
        if (Build.VERSION.SDK_INT >= 30) {
            new C0792h(0, view).f9928p = view;
        }
        e3.f w4 = Build.VERSION.SDK_INT >= 30 ? new W(window) : new V(window);
        w4.B(!z4);
        w4.A(!z5);
    }
}
