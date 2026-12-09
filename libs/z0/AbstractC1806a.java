package z0;

import C.C0093p0;
import K.C0254k0;
import N.AbstractC0375s;
import N.C0372q;
import android.content.Context;
import android.os.IBinder;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import e1.AbstractC0672c;
import java.lang.ref.WeakReference;
import u1.C1528o;

/* renamed from: z0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1806a extends ViewGroup {

    /* renamed from: n, reason: collision with root package name */
    public WeakReference f17477n;

    /* renamed from: o, reason: collision with root package name */
    public IBinder f17478o;

    /* renamed from: p, reason: collision with root package name */
    public k1 f17479p;

    /* renamed from: q, reason: collision with root package name */
    public AbstractC0375s f17480q;

    /* renamed from: r, reason: collision with root package name */
    public C0254k0 f17481r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f17482s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f17483t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f17484u;

    public /* synthetic */ AbstractC1806a(Context context) {
        this(context, null, 0);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(AbstractC0375s abstractC0375s) {
        if (this.f17480q != abstractC0375s) {
            this.f17480q = abstractC0375s;
            if (abstractC0375s != null) {
                this.f17477n = null;
            }
            k1 k1Var = this.f17479p;
            if (k1Var != null) {
                k1Var.a();
                this.f17479p = null;
                if (isAttachedToWindow()) {
                    e();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f17478o != iBinder) {
            this.f17478o = iBinder;
            this.f17477n = null;
        }
    }

    public abstract void a(int i5, C0372q c0372q);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i5, layoutParams);
    }

    public final void b() {
        if (this.f17483t) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        if (this.f17480q == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.".toString());
        }
        e();
    }

    public final void d() {
        k1 k1Var = this.f17479p;
        if (k1Var != null) {
            k1Var.a();
        }
        this.f17479p = null;
        requestLayout();
    }

    public final void e() {
        if (this.f17479p == null) {
            try {
                this.f17483t = true;
                this.f17479p = m1.a(this, h(), new V.a(-656146368, new C0093p0(16, this), true));
            } finally {
                this.f17483t = false;
            }
        }
    }

    public void f(boolean z4, int i5, int i6, int i7, int i8) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i7 - i5) - getPaddingRight(), (i8 - i6) - getPaddingBottom());
        }
    }

    public void g(int i5, int i6) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i5, i6);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i5) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i5)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i6) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i6)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    public final boolean getHasComposition() {
        return this.f17479p != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f17482s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        if (r3 > 0) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Type inference failed for: r1v0, types: [N.s] */
    /* JADX WARN: Type inference failed for: r1v1, types: [N.s] */
    /* JADX WARN: Type inference failed for: r1v18, types: [N.y0] */
    /* JADX WARN: Type inference failed for: r1v2, types: [N.s] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [N.k0] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r7v0, types: [C3.w, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final N.AbstractC0375s h() {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.AbstractC1806a.h():N.s");
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f17484u || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            e();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        f(z4, i5, i6, i7, i8);
    }

    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        e();
        g(i5, i6);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i5) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i5);
    }

    public final void setParentCompositionContext(AbstractC0375s abstractC0375s) {
        setParentContext(abstractC0375s);
    }

    public final void setShowLayoutBounds(boolean z4) {
        this.f17482s = z4;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((C1842s) ((y0.e0) childAt)).setShowLayoutBounds(z4);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z4) {
        super.setTransitionGroup(z4);
        this.f17484u = true;
    }

    public final void setViewCompositionStrategy(N0 n02) {
        C0254k0 c0254k0 = this.f17481r;
        if (c0254k0 != null) {
            c0254k0.a();
        }
        ((AbstractC1798K) n02).getClass();
        ViewOnAttachStateChangeListenerC1848v viewOnAttachStateChangeListenerC1848v = new ViewOnAttachStateChangeListenerC1848v(1, this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC1848v);
        C1528o c1528o = new C1528o(16);
        AbstractC0672c.t(this).f11025a.add(c1528o);
        this.f17481r = new C0254k0(this, viewOnAttachStateChangeListenerC1848v, c1528o, 11);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public AbstractC1806a(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        setClipChildren(false);
        setClipToPadding(false);
        ViewOnAttachStateChangeListenerC1848v viewOnAttachStateChangeListenerC1848v = new ViewOnAttachStateChangeListenerC1848v(1, this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC1848v);
        C1528o c1528o = new C1528o(16);
        AbstractC0672c.t(this).f11025a.add(c1528o);
        this.f17481r = new C0254k0(this, viewOnAttachStateChangeListenerC1848v, c1528o, 11);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i5) {
        b();
        super.addView(view, i5);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i5, ViewGroup.LayoutParams layoutParams, boolean z4) {
        b();
        return super.addViewInLayout(view, i5, layoutParams, z4);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i5, int i6) {
        b();
        super.addView(view, i5, i6);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i5, layoutParams);
    }
}
