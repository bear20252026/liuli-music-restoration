package z0;

import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import com.liuli.music.R;
import h1.C0805v;
import java.util.Iterator;

/* renamed from: z0.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC1848v implements View.OnAttachStateChangeListener {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17702n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f17703o;

    public /* synthetic */ ViewOnAttachStateChangeListenerC1848v(int i5, Object obj) {
        this.f17702n = i5;
        this.f17703o = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f17702n) {
            case 0:
                C1791D c1791d = (C1791D) this.f17703o;
                AccessibilityManager accessibilityManager = c1791d.f17328g;
                accessibilityManager.addAccessibilityStateChangeListener(c1791d.f17330i);
                accessibilityManager.addTouchExplorationStateChangeListener(c1791d.f17331j);
                return;
            case 1:
            default:
                return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z4;
        switch (this.f17702n) {
            case 0:
                C1791D c1791d = (C1791D) this.f17703o;
                c1791d.f17333l.removeCallbacks(c1791d.f17322K);
                AccessibilityManager accessibilityManager = c1791d.f17328g;
                accessibilityManager.removeAccessibilityStateChangeListener(c1791d.f17330i);
                accessibilityManager.removeTouchExplorationStateChangeListener(c1791d.f17331j);
                return;
            case 1:
                AbstractC1806a abstractC1806a = (AbstractC1806a) this.f17703o;
                C3.l.f(abstractC1806a, "<this>");
                Iterator it = J3.m.v0(abstractC1806a.getParent(), C0805v.f9937v).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            View view2 = (View) obj;
                            C3.l.f(view2, "<this>");
                            Object tag = view2.getTag(R.id.is_pooling_container_tag);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z4 = true;
                            }
                        }
                    }
                }
                if (z4) {
                    return;
                }
                abstractC1806a.d();
                return;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((N3.Y) this.f17703o).c(null);
                return;
        }
    }
}
