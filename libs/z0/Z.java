package z0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import f1.AbstractC0703a;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class Z extends ViewGroup {

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f17473n;

    /* renamed from: o, reason: collision with root package name */
    public final HashMap f17474o;

    public Z(Context context) {
        super(context);
        setClipChildren(false);
        this.f17473n = new HashMap();
        this.f17474o = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<Object, y0.D> getHolderToLayoutNode() {
        return this.f17473n;
    }

    public final HashMap<y0.D, Object> getLayoutNodeToHolder() {
        return this.f17474o;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        Iterator it = this.f17473n.keySet().iterator();
        if (it.hasNext()) {
            AbstractC0703a.p(it.next());
            throw null;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        if (!(View.MeasureSpec.getMode(i5) == 1073741824)) {
            e3.d.X("widthMeasureSpec should be EXACTLY");
            throw null;
        }
        if (!(View.MeasureSpec.getMode(i6) == 1073741824)) {
            e3.d.X("heightMeasureSpec should be EXACTLY");
            throw null;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i5), View.MeasureSpec.getSize(i6));
        Iterator it = this.f17473n.keySet().iterator();
        if (it.hasNext()) {
            AbstractC0703a.p(it.next());
            throw null;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            y0.D d5 = (y0.D) this.f17473n.get(childAt);
            if (childAt.isLayoutRequested() && d5 != null) {
                y0.D.S(d5, false, 7);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
