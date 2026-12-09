package W0;

import C.S;
import D1.G;
import K.Z;
import N.AbstractC0375s;
import N.C0346d;
import N.C0357i0;
import N.C0372q;
import N.C0374r0;
import N.F;
import N.V;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.lifecycle.J;
import com.liuli.music.R;
import f0.C0699c;
import java.util.UUID;
import w0.InterfaceC1650t;
import z0.AbstractC1806a;

/* loaded from: classes.dex */
public final class u extends AbstractC1806a {

    /* renamed from: A */
    public final WindowManager f7609A;

    /* renamed from: B */
    public final WindowManager.LayoutParams f7610B;

    /* renamed from: C */
    public x f7611C;

    /* renamed from: D */
    public T0.k f7612D;

    /* renamed from: E */
    public final C0357i0 f7613E;

    /* renamed from: F */
    public final C0357i0 f7614F;

    /* renamed from: G */
    public T0.i f7615G;
    public final F H;
    public final Rect I;

    /* renamed from: J */
    public final X.x f7616J;

    /* renamed from: K */
    public Object f7617K;

    /* renamed from: L */
    public final C0357i0 f7618L;

    /* renamed from: M */
    public boolean f7619M;

    /* renamed from: N */
    public final int[] f7620N;

    /* renamed from: v */
    public B3.a f7621v;

    /* renamed from: w */
    public y f7622w;

    /* renamed from: x */
    public String f7623x;

    /* renamed from: y */
    public final View f7624y;

    /* renamed from: z */
    public final w f7625z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [W0.w] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public u(B3.a aVar, y yVar, String str, View view, T0.b bVar, x xVar, UUID uuid) {
        super(view.getContext());
        ?? obj = Build.VERSION.SDK_INT >= 29 ? new Object() : new Object();
        this.f7621v = aVar;
        this.f7622w = yVar;
        this.f7623x = str;
        this.f7624y = view;
        this.f7625z = obj;
        Object systemService = view.getContext().getSystemService("window");
        C3.l.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f7609A = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        y yVar2 = this.f7622w;
        boolean b5 = k.b(view);
        boolean z4 = yVar2.f7627b;
        int i5 = yVar2.f7626a;
        if (z4 && b5) {
            i5 |= 8192;
        } else if (z4 && !b5) {
            i5 &= -8193;
        }
        layoutParams.flags = i5;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.f7610B = layoutParams;
        this.f7611C = xVar;
        this.f7612D = T0.k.f7205n;
        V v4 = V.f5595s;
        this.f7613E = C0346d.Q(null, v4);
        this.f7614F = C0346d.Q(null, v4);
        this.H = C0346d.F(new A.b(23, this));
        this.I = new Rect();
        this.f7616J = new X.x(new h(this, 2));
        setId(android.R.id.content);
        J.o(this, J.h(view));
        J.p(this, J.i(view));
        E3.a.i0(this, E3.a.P(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(bVar.B((float) 8));
        setOutlineProvider(new Z(2));
        this.f7618L = C0346d.Q(o.f7589a, v4);
        this.f7620N = new int[2];
    }

    private final B3.e getContent() {
        return (B3.e) this.f7618L.getValue();
    }

    private final int getDisplayHeight() {
        return Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    public final InterfaceC1650t getParentLayoutCoordinates() {
        return (InterfaceC1650t) this.f7614F.getValue();
    }

    public static final /* synthetic */ InterfaceC1650t i(u uVar) {
        return uVar.getParentLayoutCoordinates();
    }

    private final void setContent(B3.e eVar) {
        this.f7618L.setValue(eVar);
    }

    private final void setParentLayoutCoordinates(InterfaceC1650t interfaceC1650t) {
        this.f7614F.setValue(interfaceC1650t);
    }

    @Override // z0.AbstractC1806a
    public final void a(int i5, C0372q c0372q) {
        int i6;
        c0372q.Z(-857613600);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(this) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            getContent().invoke(c0372q, 0);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new S(i5, 5, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4 && this.f7622w.f7628c) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                B3.a aVar = this.f7621v;
                if (aVar != null) {
                    aVar.a();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // z0.AbstractC1806a
    public final void f(boolean z4, int i5, int i6, int i7, int i8) {
        super.f(z4, i5, i6, i7, i8);
        this.f7622w.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.f7610B;
        layoutParams.width = childAt.getMeasuredWidth();
        layoutParams.height = childAt.getMeasuredHeight();
        this.f7625z.getClass();
        this.f7609A.updateViewLayout(this, layoutParams);
    }

    @Override // z0.AbstractC1806a
    public final void g(int i5, int i6) {
        this.f7622w.getClass();
        super.g(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.H.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.f7610B;
    }

    public final T0.k getParentLayoutDirection() {
        return this.f7612D;
    }

    /* renamed from: getPopupContentSize-bOM6tXw */
    public final T0.j m0getPopupContentSizebOM6tXw() {
        return (T0.j) this.f7613E.getValue();
    }

    public final x getPositionProvider() {
        return this.f7611C;
    }

    @Override // z0.AbstractC1806a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f7619M;
    }

    public AbstractC1806a getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.f7623x;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    public final void j(AbstractC0375s abstractC0375s, B3.e eVar) {
        setParentCompositionContext(abstractC0375s);
        setContent(eVar);
        this.f7619M = true;
    }

    public final void k(B3.a aVar, y yVar, String str, T0.k kVar) {
        int i5;
        this.f7621v = aVar;
        this.f7623x = str;
        if (!C3.l.a(this.f7622w, yVar)) {
            yVar.getClass();
            WindowManager.LayoutParams layoutParams = this.f7610B;
            this.f7622w = yVar;
            boolean b5 = k.b(this.f7624y);
            boolean z4 = yVar.f7627b;
            int i6 = yVar.f7626a;
            if (z4 && b5) {
                i6 |= 8192;
            } else if (z4 && !b5) {
                i6 &= -8193;
            }
            layoutParams.flags = i6;
            this.f7625z.getClass();
            this.f7609A.updateViewLayout(this, layoutParams);
        }
        int ordinal = kVar.ordinal();
        if (ordinal != 0) {
            i5 = 1;
            if (ordinal != 1) {
                throw new RuntimeException();
            }
        } else {
            i5 = 0;
        }
        super.setLayoutDirection(i5);
    }

    public final void l() {
        InterfaceC1650t parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.J()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long X3 = parentLayoutCoordinates.X();
            long g5 = parentLayoutCoordinates.g(0L);
            long a5 = m4.l.a(Math.round(C0699c.d(g5)), Math.round(C0699c.e(g5)));
            int i5 = (int) (a5 >> 32);
            int i6 = (int) (a5 & 4294967295L);
            T0.i iVar = new T0.i(i5, i6, ((int) (X3 >> 32)) + i5, ((int) (X3 & 4294967295L)) + i6);
            if (iVar.equals(this.f7615G)) {
                return;
            }
            this.f7615G = iVar;
            n();
        }
    }

    public final void m(InterfaceC1650t interfaceC1650t) {
        setParentLayoutCoordinates(interfaceC1650t);
        l();
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [C3.v, java.lang.Object] */
    public final void n() {
        T0.j m0getPopupContentSizebOM6tXw;
        T0.i iVar = this.f7615G;
        if (iVar == null || (m0getPopupContentSizebOM6tXw = m0getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        w wVar = this.f7625z;
        wVar.getClass();
        View view = this.f7624y;
        Rect rect = this.I;
        view.getWindowVisibleDisplayFrame(rect);
        long d5 = q0.c.d(rect.right - rect.left, rect.bottom - rect.top);
        ?? obj = new Object();
        obj.f1300n = 0L;
        this.f7616J.c(this, b.f7557u, new t(obj, this, iVar, d5, m0getPopupContentSizebOM6tXw.f7204a));
        WindowManager.LayoutParams layoutParams = this.f7610B;
        long j5 = obj.f1300n;
        layoutParams.x = (int) (j5 >> 32);
        layoutParams.y = (int) (j5 & 4294967295L);
        if (this.f7622w.f7630e) {
            wVar.a(this, (int) (d5 >> 32), (int) (d5 & 4294967295L));
        }
        wVar.getClass();
        this.f7609A.updateViewLayout(this, layoutParams);
    }

    @Override // z0.AbstractC1806a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f7616J.d();
        if (!this.f7622w.f7628c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.f7617K == null) {
            this.f7617K = l.a(this.f7621v);
        }
        l.b(this, this.f7617K);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        X.x xVar = this.f7616J;
        G g5 = xVar.f7794g;
        if (g5 != null) {
            g5.e();
        }
        xVar.b();
        if (Build.VERSION.SDK_INT >= 33) {
            l.c(this, this.f7617K);
        }
        this.f7617K = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f7622w.f7629d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            B3.a aVar = this.f7621v;
            if (aVar != null) {
                aVar.a();
            }
            return true;
        }
        if (motionEvent == null || motionEvent.getAction() != 4) {
            return super.onTouchEvent(motionEvent);
        }
        B3.a aVar2 = this.f7621v;
        if (aVar2 != null) {
            aVar2.a();
        }
        return true;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i5) {
    }

    public final void setParentLayoutDirection(T0.k kVar) {
        this.f7612D = kVar;
    }

    /* renamed from: setPopupContentSize-fhxjrPA */
    public final void m1setPopupContentSizefhxjrPA(T0.j jVar) {
        this.f7613E.setValue(jVar);
    }

    public final void setPositionProvider(x xVar) {
        this.f7611C = xVar;
    }

    public final void setTestTag(String str) {
        this.f7623x = str;
    }
}
