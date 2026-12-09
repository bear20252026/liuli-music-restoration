package e;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.J;
import d.l;
import z0.C1817f0;

/* renamed from: e.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0651d {

    /* renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f9182a = new ViewGroup.LayoutParams(-2, -2);

    public static void a(l lVar, V.a aVar) {
        View childAt = ((ViewGroup) lVar.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        C1817f0 c1817f0 = childAt instanceof C1817f0 ? (C1817f0) childAt : null;
        if (c1817f0 != null) {
            c1817f0.setParentCompositionContext(null);
            c1817f0.setContent(aVar);
            return;
        }
        C1817f0 c1817f02 = new C1817f0(lVar);
        c1817f02.setParentCompositionContext(null);
        c1817f02.setContent(aVar);
        View decorView = lVar.getWindow().getDecorView();
        if (J.h(decorView) == null) {
            J.o(decorView, lVar);
        }
        if (J.i(decorView) == null) {
            J.p(decorView, lVar);
        }
        if (E3.a.P(decorView) == null) {
            E3.a.i0(decorView, lVar);
        }
        lVar.setContentView(c1817f02, f9182a);
    }
}
