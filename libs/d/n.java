package d;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final int f9121a = Color.argb(230, 255, 255, 255);

    /* renamed from: b, reason: collision with root package name */
    public static final int f9122b = Color.argb(128, 27, 27, 27);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v7, types: [d.o] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public static void a(l lVar) {
        C0627E c0627e = C0627E.f9064p;
        G g5 = new G(0, 0, c0627e);
        G g6 = new G(f9121a, f9122b, c0627e);
        C3.l.f(lVar, "<this>");
        View decorView = lVar.getWindow().getDecorView();
        C3.l.e(decorView, "window.decorView");
        Resources resources = decorView.getResources();
        C3.l.e(resources, "view.resources");
        boolean booleanValue = ((Boolean) c0627e.invoke(resources)).booleanValue();
        Resources resources2 = decorView.getResources();
        C3.l.e(resources2, "view.resources");
        boolean booleanValue2 = ((Boolean) c0627e.invoke(resources2)).booleanValue();
        int i5 = Build.VERSION.SDK_INT;
        o obj = i5 >= 30 ? new Object() : i5 >= 29 ? new Object() : i5 >= 28 ? new Object() : new Object();
        Window window = lVar.getWindow();
        C3.l.e(window, "window");
        obj.b(g5, g6, window, decorView, booleanValue, booleanValue2);
        Window window2 = lVar.getWindow();
        C3.l.e(window2, "window");
        obj.a(window2);
    }
}
