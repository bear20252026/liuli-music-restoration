package h1;

import android.view.View;

/* renamed from: h1.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0801q {
    public static int a(View view) {
        return view.getImportantForContentCapture();
    }

    public static CharSequence b(View view) {
        return view.getStateDescription();
    }

    public static boolean c(View view) {
        return view.isImportantForContentCapture();
    }

    public static void d(View view, int i5) {
        view.setImportantForContentCapture(i5);
    }

    public static void e(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}
