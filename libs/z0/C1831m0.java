package z0;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import com.liuli.music.R;
import g0.AbstractC0727d;

/* renamed from: z0.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1831m0 extends ViewGroup {

    /* renamed from: n, reason: collision with root package name */
    public boolean f17582n;

    public C1831m0(Context context) {
        super(context);
        setClipChildren(false);
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final void a(g0.r rVar, View view, long j5) {
        super.drawChild(AbstractC0727d.a(rVar), view, j5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int childCount = super.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            C3.l.d(childAt, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            if (((Q0) childAt).f17440u) {
                this.f17582n = true;
                try {
                    super.dispatchDraw(canvas);
                    return;
                } finally {
                    this.f17582n = false;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        if (this.f17582n) {
            return super.getChildCount();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
    }

    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
