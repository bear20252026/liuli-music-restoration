package h1;

import android.view.View;
import com.liuli.music.R;
import j1.AbstractC0845a;
import java.util.Objects;
import m.C0993G;

/* renamed from: h1.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0800p {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View$OnUnhandledKeyEventListener, java.lang.Object] */
    public static void a(View view, r rVar) {
        C0993G c0993g = (C0993G) view.getTag(R.id.tag_unhandled_key_listeners);
        C0993G c0993g2 = c0993g;
        if (c0993g == null) {
            C0993G c0993g3 = new C0993G(0);
            view.setTag(R.id.tag_unhandled_key_listeners, c0993g3);
            c0993g2 = c0993g3;
        }
        Objects.requireNonNull(rVar);
        ?? obj = new Object();
        c0993g2.put(rVar, obj);
        view.addOnUnhandledKeyEventListener(obj);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, r rVar) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        C0993G c0993g = (C0993G) view.getTag(R.id.tag_unhandled_key_listeners);
        if (c0993g == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) c0993g.get(rVar)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i5) {
        return (T) view.requireViewById(i5);
    }

    public static void g(View view, boolean z4) {
        view.setAccessibilityHeading(z4);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, AbstractC0845a abstractC0845a) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z4) {
        view.setScreenReaderFocusable(z4);
    }
}
