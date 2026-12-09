package z0;

import A2.RunnableC0025n;
import B2.C0042f;
import C.C0074g;
import N.C0346d;
import N.C0357i0;
import N.C0379u;
import X.C0467b;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.lifecycle.InterfaceC0510e;
import androidx.lifecycle.InterfaceC0524t;
import b0.C0531a;
import b1.C0537e;
import c0.InterfaceC0557a;
import d.C0624B;
import e0.AbstractC0661d;
import e0.C0659b;
import e0.C0663f;
import e0.C0666i;
import e0.InterfaceC0664g;
import f0.C0699c;
import f0.C0700d;
import f1.AbstractC0703a;
import g0.C0726c;
import g0.C0729f;
import g0.C0741s;
import g0.InterfaceC0723A;
import h1.AbstractC0803t;
import h1.AbstractC0804u;
import h1.C0792h;
import j0.C0839b;
import j3.C0853D;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import m.C0987A;
import o0.C1214b;
import o0.InterfaceC1213a;
import o3.InterfaceC1228c;
import p.AbstractC1254i;
import p0.C1275a;
import p0.C1277c;
import p0.InterfaceC1276b;
import p3.AbstractC1304l;
import s0.C1465B;
import s0.C1470e;
import s0.InterfaceC1479n;
import s3.InterfaceC1493i;
import u0.C1511a;
import u0.C1512b;
import w0.AbstractC1623Q;
import w0.AbstractC1626U;
import w0.C1613G;
import w0.C1627V;
import x0.C1728c;
import y0.AbstractC1753f;
import y0.AbstractC1760m;
import y0.C1766t;

/* renamed from: z0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1842s extends ViewGroup implements y0.e0, y0.k0, s0.u, InterfaceC0510e {

    /* renamed from: L0, reason: collision with root package name */
    public static Class f17627L0;

    /* renamed from: M0, reason: collision with root package name */
    public static Method f17628M0;

    /* renamed from: A, reason: collision with root package name */
    public b0.c f17629A;
    public long A0;

    /* renamed from: B, reason: collision with root package name */
    public final C1818g f17630B;

    /* renamed from: B0, reason: collision with root package name */
    public final C0853D f17631B0;

    /* renamed from: C, reason: collision with root package name */
    public final C0729f f17632C;

    /* renamed from: C0, reason: collision with root package name */
    public final P.d f17633C0;

    /* renamed from: D, reason: collision with root package name */
    public final a0.f f17634D;

    /* renamed from: D0, reason: collision with root package name */
    public final RunnableC0025n f17635D0;

    /* renamed from: E, reason: collision with root package name */
    public final ArrayList f17636E;

    /* renamed from: E0, reason: collision with root package name */
    public final F1.I f17637E0;

    /* renamed from: F, reason: collision with root package name */
    public ArrayList f17638F;

    /* renamed from: F0, reason: collision with root package name */
    public boolean f17639F0;

    /* renamed from: G, reason: collision with root package name */
    public boolean f17640G;

    /* renamed from: G0, reason: collision with root package name */
    public final C1838q f17641G0;
    public final C1470e H;

    /* renamed from: H0, reason: collision with root package name */
    public final InterfaceC1807a0 f17642H0;
    public final J.E I;

    /* renamed from: I0, reason: collision with root package name */
    public boolean f17643I0;

    /* renamed from: J, reason: collision with root package name */
    public B3.c f17644J;

    /* renamed from: J0, reason: collision with root package name */
    public final E0.k f17645J0;

    /* renamed from: K, reason: collision with root package name */
    public final a0.a f17646K;

    /* renamed from: K0, reason: collision with root package name */
    public final C1836p f17647K0;

    /* renamed from: L, reason: collision with root package name */
    public boolean f17648L;

    /* renamed from: M, reason: collision with root package name */
    public final C1820h f17649M;

    /* renamed from: N, reason: collision with root package name */
    public final y0.g0 f17650N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f17651O;

    /* renamed from: P, reason: collision with root package name */
    public Z f17652P;

    /* renamed from: Q, reason: collision with root package name */
    public C1831m0 f17653Q;

    /* renamed from: R, reason: collision with root package name */
    public T0.a f17654R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f17655S;

    /* renamed from: T, reason: collision with root package name */
    public final y0.P f17656T;

    /* renamed from: U, reason: collision with root package name */
    public final X f17657U;

    /* renamed from: V, reason: collision with root package name */
    public long f17658V;

    /* renamed from: W, reason: collision with root package name */
    public final int[] f17659W;

    /* renamed from: a0, reason: collision with root package name */
    public final float[] f17660a0;

    /* renamed from: b0, reason: collision with root package name */
    public final float[] f17661b0;

    /* renamed from: c0, reason: collision with root package name */
    public final float[] f17662c0;

    /* renamed from: d0, reason: collision with root package name */
    public long f17663d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f17664e0;

    /* renamed from: f0, reason: collision with root package name */
    public long f17665f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f17666g0;

    /* renamed from: h0, reason: collision with root package name */
    public final C0357i0 f17667h0;

    /* renamed from: i0, reason: collision with root package name */
    public final N.F f17668i0;

    /* renamed from: j0, reason: collision with root package name */
    public B3.c f17669j0;

    /* renamed from: k0, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC1822i f17670k0;

    /* renamed from: l0, reason: collision with root package name */
    public final ViewTreeObserverOnScrollChangedListenerC1824j f17671l0;

    /* renamed from: m0, reason: collision with root package name */
    public final ViewTreeObserverOnTouchModeChangeListenerC1826k f17672m0;

    /* renamed from: n, reason: collision with root package name */
    public long f17673n;

    /* renamed from: n0, reason: collision with root package name */
    public final N0.B f17674n0;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f17675o;

    /* renamed from: o0, reason: collision with root package name */
    public final N0.z f17676o0;

    /* renamed from: p, reason: collision with root package name */
    public final y0.F f17677p;

    /* renamed from: p0, reason: collision with root package name */
    public final AtomicReference f17678p0;

    /* renamed from: q, reason: collision with root package name */
    public final C0357i0 f17679q;

    /* renamed from: q0, reason: collision with root package name */
    public final C1823i0 f17680q0;

    /* renamed from: r, reason: collision with root package name */
    public final androidx.compose.ui.focus.b f17681r;

    /* renamed from: r0, reason: collision with root package name */
    public final C1839q0 f17682r0;

    /* renamed from: s, reason: collision with root package name */
    public InterfaceC1493i f17683s;

    /* renamed from: s0, reason: collision with root package name */
    public final C0357i0 f17684s0;

    /* renamed from: t, reason: collision with root package name */
    public final ViewOnDragListenerC1829l0 f17685t;

    /* renamed from: t0, reason: collision with root package name */
    public int f17686t0;

    /* renamed from: u, reason: collision with root package name */
    public final V0 f17687u;

    /* renamed from: u0, reason: collision with root package name */
    public final C0357i0 f17688u0;

    /* renamed from: v, reason: collision with root package name */
    public final C0741s f17689v;
    public final C1214b v0;

    /* renamed from: w, reason: collision with root package name */
    public final y0.D f17690w;

    /* renamed from: w0, reason: collision with root package name */
    public final C1277c f17691w0;

    /* renamed from: x, reason: collision with root package name */
    public final C1842s f17692x;

    /* renamed from: x0, reason: collision with root package name */
    public final C1728c f17693x0;

    /* renamed from: y, reason: collision with root package name */
    public final F0.n f17694y;

    /* renamed from: y0, reason: collision with root package name */
    public final C1805S f17695y0;

    /* renamed from: z, reason: collision with root package name */
    public final C1791D f17696z;

    /* renamed from: z0, reason: collision with root package name */
    public MotionEvent f17697z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v20, types: [z0.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v25, types: [J.E, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v0, types: [F0.d, Z.n] */
    /* JADX WARN: Type inference failed for: r3v13, types: [z0.i] */
    /* JADX WARN: Type inference failed for: r3v14, types: [z0.j] */
    /* JADX WARN: Type inference failed for: r3v15, types: [z0.k] */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.lang.Object, z0.q0] */
    public C1842s(Context context, InterfaceC1493i interfaceC1493i) {
        super(context);
        int i5 = 0;
        this.f17673n = 9205357640488583168L;
        int i6 = 1;
        this.f17675o = true;
        this.f17677p = new y0.F();
        T0.d D4 = E3.a.D(context);
        N.V v4 = N.V.f5593q;
        this.f17679q = C0346d.Q(D4, v4);
        ?? nVar = new Z.n();
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(nVar);
        this.f17681r = new androidx.compose.ui.focus.b(new C.A0(1, this, C1842s.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", 0, 2), new c4.k(2, this, C1842s.class, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z", 0, 1), new C.A0(1, this, C1842s.class, "onMoveFocusInChildren", "onMoveFocusInChildren-3ESFkO8(I)Z", 0, 3), new C0624B(0, this, C1842s.class, "onClearFocusForOwner", "onClearFocusForOwner()V", 0, 5), new C0624B(0, this, C1842s.class, "onFetchFocusRect", "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;", 0, 6), new L.F(0, 1, C1842s.class, this, "layoutDirection", "getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;"));
        ViewOnDragListenerC1829l0 viewOnDragListenerC1829l0 = new ViewOnDragListenerC1829l0();
        this.f17683s = interfaceC1493i;
        this.f17685t = viewOnDragListenerC1829l0;
        this.f17687u = new V0();
        Z.o a5 = androidx.compose.ui.input.key.a.a(new C1834o(this, i5));
        Z.o a6 = androidx.compose.ui.input.rotary.a.a();
        this.f17689v = new C0741s();
        y0.D d5 = new y0.D(3, 0, false);
        d5.Y(C1627V.f16044b);
        d5.V(getDensity());
        d5.Z(emptySemanticsElement.i(a6).i(a5).i(((androidx.compose.ui.focus.b) getFocusOwner()).f8454i).i(viewOnDragListenerC1829l0.f17575c));
        this.f17690w = d5;
        this.f17692x = this;
        this.f17694y = new F0.n(getRoot(), nVar);
        C1791D c1791d = new C1791D(this);
        this.f17696z = c1791d;
        this.f17629A = new b0.c(this, new C0624B(0, this, AbstractC1798K.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 4));
        ?? obj = new Object();
        Object systemService = context.getSystemService("accessibility");
        C3.l.d(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f17630B = obj;
        this.f17632C = new C0729f(this);
        this.f17634D = new a0.f();
        this.f17636E = new ArrayList();
        this.H = new C1470e();
        y0.D root = getRoot();
        ?? obj2 = new Object();
        obj2.f3253b = root;
        obj2.f3254c = new B2.C((C1766t) root.I.f5730c);
        obj2.f3255d = new C0792h(12);
        obj2.f3256e = new y0.r();
        this.I = obj2;
        this.f17644J = C1830m.f17577p;
        this.f17646K = new a0.a(this, getAutofillTree());
        this.f17649M = new C1820h(context);
        this.f17650N = new y0.g0(new C1834o(this, i6));
        this.f17656T = new y0.P(getRoot());
        this.f17657U = new X(ViewConfiguration.get(context));
        this.f17658V = m4.l.a(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f17659W = new int[]{0, 0};
        float[] a7 = g0.E.a();
        this.f17660a0 = a7;
        this.f17661b0 = g0.E.a();
        this.f17662c0 = g0.E.a();
        this.f17663d0 = -1L;
        this.f17665f0 = 9187343241974906880L;
        this.f17666g0 = true;
        N.V v5 = N.V.f5595s;
        this.f17667h0 = C0346d.Q(null, v5);
        this.f17668i0 = C0346d.F(new C1838q(this, i6));
        this.f17670k0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: z0.i
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C1842s.this.K();
            }
        };
        this.f17671l0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: z0.j
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                C1842s.this.K();
            }
        };
        this.f17672m0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: z0.k
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z4) {
                C1277c c1277c = C1842s.this.f17691w0;
                int i7 = z4 ? 1 : 2;
                c1277c.getClass();
                c1277c.f13562a.setValue(new C1275a(i7));
            }
        };
        N0.B b5 = new N0.B(getView(), this);
        this.f17674n0 = b5;
        this.f17676o0 = new N0.z(b5);
        this.f17678p0 = new AtomicReference(null);
        this.f17680q0 = new C1823i0(getTextInputService());
        this.f17682r0 = new Object();
        this.f17684s0 = C0346d.Q(m4.d.v(context), v4);
        Configuration configuration = context.getResources().getConfiguration();
        int i7 = Build.VERSION.SDK_INT;
        this.f17686t0 = i7 >= 31 ? configuration.fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        T0.k kVar = T0.k.f7205n;
        T0.k kVar2 = layoutDirection != 0 ? layoutDirection != 1 ? null : T0.k.f7206o : kVar;
        this.f17688u0 = C0346d.Q(kVar2 != null ? kVar2 : kVar, v5);
        this.v0 = new C1214b(this);
        this.f17691w0 = new C1277c(isInTouchMode() ? 1 : 2);
        this.f17693x0 = new C1728c(this);
        this.f17695y0 = new C1805S(this);
        this.f17631B0 = new C0853D(15);
        this.f17633C0 = new P.d(new B3.a[16]);
        this.f17635D0 = new RunnableC0025n(3, this);
        this.f17637E0 = new F1.I(14, this);
        this.f17641G0 = new C1838q(this, i5);
        this.f17642H0 = i7 < 29 ? new C0537e(a7) : new C1809b0();
        addOnAttachStateChangeListener(this.f17629A);
        setWillNotDraw(false);
        setFocusable(true);
        C1797J.f17377a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        int i8 = AbstractC0803t.f9936a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        setAccessibilityDelegate(c1791d.f9920b);
        setOnDragListener(viewOnDragListenerC1829l0);
        getRoot().e(this);
        if (i7 >= 29) {
            C1793F.f17363a.a(this);
        }
        this.f17645J0 = i7 >= 31 ? new E0.k() : null;
        this.f17647K0 = new C1836p(this);
    }

    public static final boolean e(C1842s c1842s, C0659b c0659b, C0700d c0700d) {
        Integer J4;
        if (c1842s.isFocused() || c1842s.hasFocus()) {
            return true;
        }
        return super.requestFocus((c0659b == null || (J4 = AbstractC0661d.J(c0659b.f9198a)) == null) ? 130 : J4.intValue(), c0700d != null ? g0.L.D(c0700d) : null);
    }

    @InterfaceC1228c
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1828l get_viewTreeOwners() {
        return (C1828l) this.f17667h0.getValue();
    }

    public static void h(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = viewGroup.getChildAt(i5);
            if (childAt instanceof C1842s) {
                ((C1842s) childAt).x();
            } else if (childAt instanceof ViewGroup) {
                h((ViewGroup) childAt);
            }
        }
    }

    public static long j(int i5) {
        long j5;
        long j6;
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        if (mode == Integer.MIN_VALUE) {
            j5 = 0 << 32;
        } else {
            if (mode != 0) {
                if (mode != 1073741824) {
                    throw new IllegalStateException();
                }
                j6 = size;
                j5 = j6 << 32;
                return j5 | j6;
            }
            j5 = 0 << 32;
            size = Integer.MAX_VALUE;
        }
        j6 = size;
        return j5 | j6;
    }

    public static View l(View view, int i5) {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (C3.l.a(declaredMethod.invoke(view, null), Integer.valueOf(i5))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View l5 = l(viewGroup.getChildAt(i6), i5);
                    if (l5 != null) {
                        return l5;
                    }
                }
            }
        }
        return null;
    }

    public static void o(y0.D d5) {
        d5.z();
        P.d v4 = d5.v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                o((y0.D) objArr[i6]);
                i6++;
            } while (i6 < i5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082 A[LOOP:0: B:20:0x004c->B:35:0x0082, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085 A[EDGE_INSN: B:36:0x0085->B:39:0x0085 BREAK  A[LOOP:0: B:20:0x004c->B:35:0x0082], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean q(android.view.MotionEvent r6) {
        /*
            float r0 = r6.getX()
            boolean r1 = java.lang.Float.isInfinite(r0)
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            float r0 = r6.getY()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            float r0 = r6.getRawX()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            float r0 = r6.getRawY()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            r0 = r2
            goto L45
        L44:
            r0 = r3
        L45:
            if (r0 != 0) goto L85
            int r1 = r6.getPointerCount()
            r4 = r3
        L4c:
            if (r4 >= r1) goto L85
            float r0 = r6.getX(r4)
            boolean r5 = java.lang.Float.isInfinite(r0)
            if (r5 != 0) goto L7f
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L7f
            float r0 = r6.getY(r4)
            boolean r5 = java.lang.Float.isInfinite(r0)
            if (r5 != 0) goto L7f
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L7f
            int r0 = android.os.Build.VERSION.SDK_INT
            r5 = 29
            if (r0 < r5) goto L7d
            z0.v0 r0 = z0.C1849v0.f17704a
            boolean r0 = r0.a(r6, r4)
            if (r0 != 0) goto L7d
            goto L7f
        L7d:
            r0 = r2
            goto L80
        L7f:
            r0 = r3
        L80:
            if (r0 != 0) goto L85
            int r4 = r4 + 1
            goto L4c
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.C1842s.q(android.view.MotionEvent):boolean");
    }

    private void setDensity(T0.b bVar) {
        this.f17679q.setValue(bVar);
    }

    private void setFontFamilyResolver(M0.d dVar) {
        this.f17684s0.setValue(dVar);
    }

    private void setLayoutDirection(T0.k kVar) {
        this.f17688u0.setValue(kVar);
    }

    private final void set_viewTreeOwners(C1828l c1828l) {
        this.f17667h0.setValue(c1828l);
    }

    public final void A(y0.D d5, boolean z4, boolean z5, boolean z6) {
        y0.D s5;
        y0.D s6;
        y0.I i5;
        y0.E e5;
        y0.P p4 = this.f17656T;
        if (!z4) {
            if (p4.p(d5, z5) && z6) {
                F(d5);
                return;
            }
            return;
        }
        p4.getClass();
        if (d5.f16967p == null) {
            e3.d.Y("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
            throw null;
        }
        y0.K k5 = d5.f16955J;
        int c5 = AbstractC1254i.c(k5.f17039c);
        if (c5 != 0) {
            if (c5 == 1) {
                return;
            }
            if (c5 != 2 && c5 != 3) {
                if (c5 != 4) {
                    throw new RuntimeException();
                }
                if (!k5.f17043g || z5) {
                    k5.f17043g = true;
                    k5.f17040d = true;
                    if (d5.f16962Q) {
                        return;
                    }
                    boolean a5 = C3.l.a(d5.G(), Boolean.TRUE);
                    C0853D c0853d = p4.f17075b;
                    if ((a5 || (k5.f17043g && (d5.q() == 1 || !((i5 = k5.f17055s) == null || (e5 = i5.f16997D) == null || !e5.f())))) && ((s5 = d5.s()) == null || !s5.f16955J.f17043g)) {
                        c0853d.r(d5, true);
                    } else if ((d5.F() || y0.P.h(d5)) && ((s6 = d5.s()) == null || !s6.f16955J.f17040d)) {
                        c0853d.r(d5, false);
                    }
                    if (p4.f17077d || !z6) {
                        return;
                    }
                    F(d5);
                    return;
                }
                return;
            }
        }
        p4.f17081h.b(new y0.O(d5, true, z5));
    }

    public final void B(y0.D d5, boolean z4, boolean z5) {
        y0.P p4 = this.f17656T;
        if (!z4) {
            p4.getClass();
            int c5 = AbstractC1254i.c(d5.f16955J.f17039c);
            if (c5 == 0 || c5 == 1 || c5 == 2 || c5 == 3) {
                return;
            }
            if (c5 != 4) {
                throw new RuntimeException();
            }
            y0.K k5 = d5.f16955J;
            if (!z5 && d5.F() == k5.f17054r.f17016F && (k5.f17040d || k5.f17041e)) {
                return;
            }
            k5.f17041e = true;
            k5.f17042f = true;
            if (!d5.f16962Q && k5.f17054r.f17016F) {
                y0.D s5 = d5.s();
                if ((s5 == null || !s5.f16955J.f17041e) && (s5 == null || !s5.f16955J.f17040d)) {
                    p4.f17075b.r(d5, false);
                }
                if (p4.f17077d) {
                    return;
                }
                F(null);
                return;
            }
            return;
        }
        p4.getClass();
        int c6 = AbstractC1254i.c(d5.f16955J.f17039c);
        if (c6 != 0) {
            if (c6 == 1) {
                return;
            }
            if (c6 != 2) {
                if (c6 == 3) {
                    return;
                }
                if (c6 != 4) {
                    throw new RuntimeException();
                }
            }
        }
        y0.K k6 = d5.f16955J;
        if ((k6.f17043g || k6.f17044h) && !z5) {
            return;
        }
        k6.f17044h = true;
        k6.f17045i = true;
        k6.f17041e = true;
        k6.f17042f = true;
        if (d5.f16962Q) {
            return;
        }
        y0.D s6 = d5.s();
        boolean a5 = C3.l.a(d5.G(), Boolean.TRUE);
        C0853D c0853d = p4.f17075b;
        if (a5 && ((s6 == null || !s6.f16955J.f17043g) && (s6 == null || !s6.f16955J.f17044h))) {
            c0853d.r(d5, true);
        } else if (d5.F() && ((s6 == null || !s6.f16955J.f17041e) && (s6 == null || !s6.f16955J.f17040d))) {
            c0853d.r(d5, false);
        }
        if (p4.f17077d) {
            return;
        }
        F(null);
    }

    public final void C() {
        C1791D c1791d = this.f17696z;
        c1791d.f17346y = true;
        if (c1791d.q() && !c1791d.f17321J) {
            c1791d.f17321J = true;
            c1791d.f17333l.post(c1791d.f17322K);
        }
        b0.c cVar = this.f17629A;
        cVar.f8626u = true;
        if (!cVar.e() || cVar.f8617C) {
            return;
        }
        cVar.f8617C = true;
        cVar.f8629x.post(cVar.f8618D);
    }

    public final void D() {
        if (this.f17664e0) {
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (currentAnimationTimeMillis != this.f17663d0) {
            this.f17663d0 = currentAnimationTimeMillis;
            InterfaceC1807a0 interfaceC1807a0 = this.f17642H0;
            float[] fArr = this.f17661b0;
            interfaceC1807a0.a(this, fArr);
            AbstractC1798K.q(fArr, this.f17662c0);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f17659W;
            view.getLocationOnScreen(iArr);
            float f5 = iArr[0];
            float f6 = iArr[1];
            view.getLocationInWindow(iArr);
            this.f17665f0 = e3.d.r(f5 - iArr[0], f6 - iArr[1]);
        }
    }

    public final void E(y0.d0 d0Var) {
        C0853D c0853d;
        Reference poll;
        P.d dVar;
        if (this.f17653Q != null) {
            K.Z z4 = Q0.f17426C;
        }
        do {
            c0853d = this.f17631B0;
            poll = ((ReferenceQueue) c0853d.f10394o).poll();
            dVar = (P.d) c0853d.f10393n;
            if (poll != null) {
                dVar.m(poll);
            }
        } while (poll != null);
        dVar.b(new WeakReference(d0Var, (ReferenceQueue) c0853d.f10394o));
    }

    public final void F(y0.D d5) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (d5 != null) {
            while (d5 != null && d5.f16955J.f17054r.f17034x == 1) {
                if (!this.f17655S) {
                    y0.D s5 = d5.s();
                    if (s5 == null) {
                        break;
                    }
                    long j5 = ((C1766t) s5.I.f5730c).f16037q;
                    if (T0.a.f(j5) && T0.a.e(j5)) {
                        break;
                    }
                }
                d5 = d5.s();
            }
            if (d5 == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long G(long j5) {
        D();
        float d5 = C0699c.d(j5) - C0699c.d(this.f17665f0);
        float e5 = C0699c.e(j5) - C0699c.e(this.f17665f0);
        return g0.E.b(e3.d.r(d5, e5), this.f17662c0);
    }

    public final int H(MotionEvent motionEvent) {
        Object obj;
        int i5 = 0;
        if (this.f17643I0) {
            this.f17643I0 = false;
            int metaState = motionEvent.getMetaState();
            this.f17687u.getClass();
            V0.f17465b.setValue(new s0.t(metaState));
        }
        C1470e c1470e = this.H;
        C0853D a5 = c1470e.a(motionEvent, this);
        J.E e5 = this.I;
        if (a5 != null) {
            List list = (List) a5.f10393n;
            int size = list.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i6 = size - 1;
                    obj = list.get(size);
                    if (((s0.s) obj).f14658e) {
                        break;
                    }
                    if (i6 < 0) {
                        break;
                    }
                    size = i6;
                }
            }
            obj = null;
            s0.s sVar = (s0.s) obj;
            if (sVar != null) {
                this.f17673n = sVar.f14657d;
            }
            i5 = e5.e(a5, this, r(motionEvent));
            int actionMasked = motionEvent.getActionMasked();
            if ((actionMasked == 0 || actionMasked == 5) && (i5 & 1) == 0) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                c1470e.f14610c.delete(pointerId);
                c1470e.f14609b.delete(pointerId);
            }
        } else {
            e5.f();
        }
        return i5;
    }

    public final void I(MotionEvent motionEvent, int i5, long j5, boolean z4) {
        int actionMasked = motionEvent.getActionMasked();
        int i6 = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                i6 = motionEvent.getActionIndex();
            }
        } else if (i5 != 9 && i5 != 10) {
            i6 = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (i6 >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i7 = 0; i7 < pointerCount; i7++) {
            pointerPropertiesArr[i7] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i8 = 0; i8 < pointerCount; i8++) {
            pointerCoordsArr[i8] = new MotionEvent.PointerCoords();
        }
        int i9 = 0;
        while (i9 < pointerCount) {
            int i10 = ((i6 < 0 || i9 < i6) ? 0 : 1) + i9;
            motionEvent.getPointerProperties(i10, pointerPropertiesArr[i9]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i9];
            motionEvent.getPointerCoords(i10, pointerCoords);
            long t4 = t(e3.d.r(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = C0699c.d(t4);
            pointerCoords.y = C0699c.e(t4);
            i9++;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j5 : motionEvent.getDownTime(), j5, i5, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z4 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        C0853D a5 = this.H.a(obtain, this);
        C3.l.c(a5);
        this.I.e(a5, this, true);
        obtain.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J(E.C0145e r6, s3.InterfaceC1488d r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof z0.C1840r
            if (r0 == 0) goto L13
            r0 = r7
            z0.r r0 = (z0.C1840r) r0
            int r1 = r0.f17621p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17621p = r1
            goto L18
        L13:
            z0.r r0 = new z0.r
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f17619n
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f17621p
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2b:
            e3.d.a0(r7)
            goto L49
        L2f:
            e3.d.a0(r7)
            java.util.concurrent.atomic.AtomicReference r7 = r5.f17678p0
            z0.o r2 = new z0.o
            r4 = 2
            r2.<init>(r5, r4)
            r0.f17621p = r3
            Z.r r3 = new Z.r
            r4 = 0
            r3.<init>(r2, r7, r6, r4)
            java.lang.Object r6 = N3.AbstractC0419y.f(r3, r0)
            if (r6 != r1) goto L49
            return
        L49:
            D0.e r6 = new D0.e
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.C1842s.J(E.e, s3.d):void");
    }

    public final void K() {
        int[] iArr = this.f17659W;
        getLocationOnScreen(iArr);
        long j5 = this.f17658V;
        int i5 = (int) (j5 >> 32);
        int i6 = (int) (j5 & 4294967295L);
        boolean z4 = false;
        int i7 = iArr[0];
        if (i5 != i7 || i6 != iArr[1]) {
            this.f17658V = m4.l.a(i7, iArr[1]);
            if (i5 != Integer.MAX_VALUE && i6 != Integer.MAX_VALUE) {
                getRoot().f16955J.f17054r.x0();
                z4 = true;
            }
        }
        this.f17656T.a(z4);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        a0.a aVar = this.f17646K;
        if (aVar != null) {
            int size = sparseArray.size();
            for (int i5 = 0; i5 < size; i5++) {
                int keyAt = sparseArray.keyAt(i5);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(keyAt);
                a0.d dVar = a0.d.f8048a;
                if (dVar.d(autofillValue)) {
                    dVar.i(autofillValue).toString();
                    AbstractC0703a.p(aVar.f8045b.f8050a.get(Integer.valueOf(keyAt)));
                } else {
                    if (dVar.b(autofillValue)) {
                        throw new Error("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (dVar.c(autofillValue)) {
                        throw new Error("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (dVar.e(autofillValue)) {
                        throw new Error("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC0510e
    public final void b(InterfaceC0524t interfaceC0524t) {
        setShowLayoutBounds(C1839q0.a());
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i5) {
        return this.f17696z.e(i5, this.f17673n, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i5) {
        return this.f17696z.e(i5, this.f17673n, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z4;
        if (!isAttachedToWindow()) {
            o(getRoot());
        }
        u(true);
        synchronized (X.n.f7749b) {
            C0987A c0987a = ((C0467b) X.n.f7756i.get()).f7712h;
            if (c0987a != null) {
                z4 = c0987a.h();
            }
        }
        if (z4) {
            X.n.a();
        }
        this.f17640G = true;
        C0741s c0741s = this.f17689v;
        C0726c c0726c = c0741s.f9680a;
        Canvas canvas2 = c0726c.f9656a;
        c0726c.f9656a = canvas;
        getRoot().j(c0726c, null);
        c0741s.f9680a.f9656a = canvas2;
        if (true ^ this.f17636E.isEmpty()) {
            int size = this.f17636E.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((y0.d0) this.f17636E.get(i5)).i();
            }
        }
        if (Q0.f17430G) {
            int save = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(save);
        }
        this.f17636E.clear();
        this.f17640G = false;
        ArrayList arrayList = this.f17638F;
        if (arrayList != null) {
            this.f17636E.addAll(arrayList);
            arrayList.clear();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        C1511a c1511a;
        int size;
        C0379u c0379u;
        Z.n nVar;
        C0379u c0379u2;
        if (this.f17639F0) {
            F1.I i5 = this.f17637E0;
            removeCallbacks(i5);
            if (motionEvent.getActionMasked() == 8) {
                this.f17639F0 = false;
            } else {
                i5.run();
            }
        }
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (q(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (motionEvent.isFromSource(4194304)) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            float f5 = -motionEvent.getAxisValue(26);
            getContext();
            float b5 = AbstractC0804u.b(viewConfiguration) * f5;
            getContext();
            C1512b c1512b = new C1512b(b5, AbstractC0804u.a(viewConfiguration) * f5, motionEvent.getDeviceId(), motionEvent.getEventTime());
            androidx.compose.ui.focus.b bVar = (androidx.compose.ui.focus.b) getFocusOwner();
            if (!(!bVar.f8452g.a())) {
                throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.".toString());
            }
            e0.s g5 = AbstractC0661d.g(bVar.f8451f);
            if (g5 != null) {
                Z.n nVar2 = g5.f7933n;
                if (!nVar2.f7945z) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                y0.D t4 = AbstractC1753f.t(g5);
                loop0: while (true) {
                    if (t4 == null) {
                        nVar = null;
                        break;
                    }
                    if ((((Z.n) t4.I.f5733f).f7936q & 16384) != 0) {
                        while (nVar2 != null) {
                            if ((nVar2.f7935p & 16384) != 0) {
                                P.d dVar = null;
                                nVar = nVar2;
                                while (nVar != null) {
                                    if (nVar instanceof C1511a) {
                                        break loop0;
                                    }
                                    if ((nVar.f7935p & 16384) != 0 && (nVar instanceof AbstractC1760m)) {
                                        int i6 = 0;
                                        for (Z.n nVar3 = ((AbstractC1760m) nVar).f17180B; nVar3 != null; nVar3 = nVar3.f7938s) {
                                            if ((nVar3.f7935p & 16384) != 0) {
                                                i6++;
                                                if (i6 == 1) {
                                                    nVar = nVar3;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new P.d(new Z.n[16]);
                                                    }
                                                    if (nVar != null) {
                                                        dVar.b(nVar);
                                                        nVar = null;
                                                    }
                                                    dVar.b(nVar3);
                                                }
                                            }
                                        }
                                        if (i6 == 1) {
                                        }
                                    }
                                    nVar = AbstractC1753f.f(dVar);
                                }
                            }
                            nVar2 = nVar2.f7937r;
                        }
                    }
                    t4 = t4.s();
                    nVar2 = (t4 == null || (c0379u2 = t4.I) == null) ? null : (y0.m0) c0379u2.f5732e;
                }
                c1511a = (C1511a) nVar;
            } else {
                c1511a = null;
            }
            if (c1511a == null) {
                return false;
            }
            C1511a c1511a2 = c1511a;
            Z.n nVar4 = c1511a2.f7933n;
            if (!nVar4.f7945z) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            Z.n nVar5 = nVar4.f7937r;
            y0.D t5 = AbstractC1753f.t(c1511a);
            ArrayList arrayList = null;
            while (t5 != null) {
                if ((((Z.n) t5.I.f5733f).f7936q & 16384) != 0) {
                    while (nVar5 != null) {
                        if ((nVar5.f7935p & 16384) != 0) {
                            Z.n nVar6 = nVar5;
                            P.d dVar2 = null;
                            while (nVar6 != null) {
                                if (nVar6 instanceof C1511a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nVar6);
                                } else if ((nVar6.f7935p & 16384) != 0 && (nVar6 instanceof AbstractC1760m)) {
                                    int i7 = 0;
                                    for (Z.n nVar7 = ((AbstractC1760m) nVar6).f17180B; nVar7 != null; nVar7 = nVar7.f7938s) {
                                        if ((nVar7.f7935p & 16384) != 0) {
                                            i7++;
                                            if (i7 == 1) {
                                                nVar6 = nVar7;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new P.d(new Z.n[16]);
                                                }
                                                if (nVar6 != null) {
                                                    dVar2.b(nVar6);
                                                    nVar6 = null;
                                                }
                                                dVar2.b(nVar7);
                                            }
                                        }
                                    }
                                    if (i7 == 1) {
                                    }
                                }
                                nVar6 = AbstractC1753f.f(dVar2);
                            }
                        }
                        nVar5 = nVar5.f7937r;
                    }
                }
                t5 = t5.s();
                nVar5 = (t5 == null || (c0379u = t5.I) == null) ? null : (y0.m0) c0379u.f5732e;
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i8 = size - 1;
                    B3.c cVar = ((C1511a) arrayList.get(size)).f14895B;
                    if (cVar != null ? ((Boolean) cVar.invoke(c1512b)).booleanValue() : false) {
                        break;
                    }
                    if (i8 < 0) {
                        break;
                    }
                    size = i8;
                }
            }
            Z.n nVar8 = c1511a2.f7933n;
            P.d dVar3 = null;
            while (true) {
                if (nVar8 != null) {
                    if (nVar8 instanceof C1511a) {
                        B3.c cVar2 = ((C1511a) nVar8).f14895B;
                        if (cVar2 != null ? ((Boolean) cVar2.invoke(c1512b)).booleanValue() : false) {
                            break;
                        }
                    } else if ((nVar8.f7935p & 16384) != 0 && (nVar8 instanceof AbstractC1760m)) {
                        int i9 = 0;
                        for (Z.n nVar9 = ((AbstractC1760m) nVar8).f17180B; nVar9 != null; nVar9 = nVar9.f7938s) {
                            if ((nVar9.f7935p & 16384) != 0) {
                                i9++;
                                if (i9 == 1) {
                                    nVar8 = nVar9;
                                } else {
                                    if (dVar3 == null) {
                                        dVar3 = new P.d(new Z.n[16]);
                                    }
                                    if (nVar8 != null) {
                                        dVar3.b(nVar8);
                                        nVar8 = null;
                                    }
                                    dVar3.b(nVar9);
                                }
                            }
                        }
                        if (i9 == 1) {
                        }
                    }
                    nVar8 = AbstractC1753f.f(dVar3);
                } else {
                    Z.n nVar10 = c1511a2.f7933n;
                    P.d dVar4 = null;
                    while (true) {
                        if (nVar10 == null) {
                            if (arrayList == null) {
                                return false;
                            }
                            int size2 = arrayList.size();
                            for (int i10 = 0; i10 < size2; i10++) {
                                B3.c cVar3 = ((C1511a) arrayList.get(i10)).f14894A;
                                if (!(cVar3 != null ? ((Boolean) cVar3.invoke(c1512b)).booleanValue() : false)) {
                                }
                            }
                            return false;
                        }
                        if (nVar10 instanceof C1511a) {
                            B3.c cVar4 = ((C1511a) nVar10).f14894A;
                            if (cVar4 != null ? ((Boolean) cVar4.invoke(c1512b)).booleanValue() : false) {
                                break;
                            }
                        } else if ((nVar10.f7935p & 16384) != 0 && (nVar10 instanceof AbstractC1760m)) {
                            int i11 = 0;
                            for (Z.n nVar11 = ((AbstractC1760m) nVar10).f17180B; nVar11 != null; nVar11 = nVar11.f7938s) {
                                if ((nVar11.f7935p & 16384) != 0) {
                                    i11++;
                                    if (i11 == 1) {
                                        nVar10 = nVar11;
                                    } else {
                                        if (dVar4 == null) {
                                            dVar4 = new P.d(new Z.n[16]);
                                        }
                                        if (nVar10 != null) {
                                            dVar4.b(nVar10);
                                            nVar10 = null;
                                        }
                                        dVar4.b(nVar11);
                                    }
                                }
                            }
                            if (i11 == 1) {
                            }
                        }
                        nVar10 = AbstractC1753f.f(dVar4);
                    }
                }
            }
        } else if ((n(motionEvent) & 1) == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0106  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r25) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.C1842s.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((androidx.compose.ui.focus.b) getFocusOwner()).c(keyEvent, new C0074g(this, 16, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.f17687u.getClass();
        V0.f17465b.setValue(new s0.t(metaState));
        return ((androidx.compose.ui.focus.b) getFocusOwner()).c(keyEvent, C0663f.f9206p) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        C0379u c0379u;
        if (isFocused()) {
            androidx.compose.ui.focus.b bVar = (androidx.compose.ui.focus.b) getFocusOwner();
            if (!(!bVar.f8452g.a())) {
                throw new IllegalStateException("Dispatching intercepted soft keyboard event while focus system is invalidated.".toString());
            }
            e0.s g5 = AbstractC0661d.g(bVar.f8451f);
            if (g5 != null) {
                Z.n nVar = g5.f7933n;
                if (!nVar.f7945z) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                y0.D t4 = AbstractC1753f.t(g5);
                while (t4 != null) {
                    if ((((Z.n) t4.I.f5733f).f7936q & 131072) != 0) {
                        while (nVar != null) {
                            if ((nVar.f7935p & 131072) != 0) {
                                Z.n nVar2 = nVar;
                                P.d dVar = null;
                                while (nVar2 != null) {
                                    if ((nVar2.f7935p & 131072) != 0 && (nVar2 instanceof AbstractC1760m)) {
                                        int i5 = 0;
                                        for (Z.n nVar3 = ((AbstractC1760m) nVar2).f17180B; nVar3 != null; nVar3 = nVar3.f7938s) {
                                            if ((nVar3.f7935p & 131072) != 0) {
                                                i5++;
                                                if (i5 == 1) {
                                                    nVar2 = nVar3;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new P.d(new Z.n[16]);
                                                    }
                                                    if (nVar2 != null) {
                                                        dVar.b(nVar2);
                                                        nVar2 = null;
                                                    }
                                                    dVar.b(nVar3);
                                                }
                                            }
                                        }
                                        if (i5 == 1) {
                                        }
                                    }
                                    nVar2 = AbstractC1753f.f(dVar);
                                }
                            }
                            nVar = nVar.f7937r;
                        }
                    }
                    t4 = t4.s();
                    nVar = (t4 == null || (c0379u = t4.I) == null) ? null : (y0.m0) c0379u.f5732e;
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            C1792E.f17349a.a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f17639F0) {
            F1.I i5 = this.f17637E0;
            removeCallbacks(i5);
            MotionEvent motionEvent2 = this.f17697z0;
            C3.l.c(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.f17639F0 = false;
            } else {
                i5.run();
            }
        }
        if (q(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !s(motionEvent)) {
            return false;
        }
        int n5 = n(motionEvent);
        if ((n5 & 2) != 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return (n5 & 1) != 0;
    }

    public final View findViewByAccessibilityIdTraversal(int i5) {
        View view = null;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(this, Integer.valueOf(i5));
                if (invoke instanceof View) {
                    view = (View) invoke;
                }
            } else {
                view = l(this, i5);
            }
        } catch (NoSuchMethodException unused) {
        }
        return view;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i5) {
        if (view != null) {
            C0700d d5 = AbstractC0661d.d(view);
            C0659b K4 = AbstractC0661d.K(i5);
            if (C3.l.a(((androidx.compose.ui.focus.b) getFocusOwner()).d(K4 != null ? K4.f9198a : 6, d5, C1830m.f17578q), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(view, i5);
    }

    public final Z getAndroidViewsHandler$ui_release() {
        if (this.f17652P == null) {
            Z z4 = new Z(getContext());
            this.f17652P = z4;
            addView(z4, -1);
            requestLayout();
        }
        Z z5 = this.f17652P;
        C3.l.c(z5);
        return z5;
    }

    public a0.b getAutofill() {
        return this.f17646K;
    }

    public a0.f getAutofillTree() {
        return this.f17634D;
    }

    public final B3.c getConfigurationChangeObserver() {
        return this.f17644J;
    }

    public final b0.c getContentCaptureManager$ui_release() {
        return this.f17629A;
    }

    public InterfaceC1493i getCoroutineContext() {
        return this.f17683s;
    }

    public T0.b getDensity() {
        return (T0.b) this.f17679q.getValue();
    }

    public InterfaceC0557a getDragAndDropManager() {
        return this.f17685t;
    }

    public InterfaceC0664g getFocusOwner() {
        return this.f17681r;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        o3.z zVar;
        C0700d y2 = y();
        if (y2 != null) {
            rect.left = Math.round(y2.f9517a);
            rect.top = Math.round(y2.f9518b);
            rect.right = Math.round(y2.f9519c);
            rect.bottom = Math.round(y2.f9520d);
            zVar = o3.z.f13166a;
        } else {
            zVar = null;
        }
        if (zVar == null) {
            super.getFocusedRect(rect);
        }
    }

    public M0.d getFontFamilyResolver() {
        return (M0.d) this.f17684s0.getValue();
    }

    public M0.c getFontLoader() {
        return this.f17682r0;
    }

    public InterfaceC0723A getGraphicsContext() {
        return this.f17632C;
    }

    public InterfaceC1213a getHapticFeedBack() {
        return this.v0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f17656T.f17075b.y();
    }

    public InterfaceC1276b getInputModeManager() {
        return this.f17691w0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f17663d0;
    }

    @Override // android.view.View, android.view.ViewParent
    public T0.k getLayoutDirection() {
        return (T0.k) this.f17688u0.getValue();
    }

    public long getMeasureIteration() {
        y0.P p4 = this.f17656T;
        if (p4.f17076c) {
            return p4.f17080g;
        }
        e3.d.X("measureIteration should be only used during the measure/layout pass");
        throw null;
    }

    public C1728c getModifierLocalManager() {
        return this.f17693x0;
    }

    public AbstractC1623Q getPlacementScope() {
        int i5 = AbstractC1626U.f16043b;
        return new C1613G(1, this);
    }

    public InterfaceC1479n getPointerIconService() {
        return this.f17647K0;
    }

    public y0.D getRoot() {
        return this.f17690w;
    }

    public y0.k0 getRootForTest() {
        return this.f17692x;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        E0.k kVar;
        if (Build.VERSION.SDK_INT < 31 || (kVar = this.f17645J0) == null) {
            return false;
        }
        return ((Boolean) kVar.f1898a.getValue()).booleanValue();
    }

    public F0.n getSemanticsOwner() {
        return this.f17694y;
    }

    public y0.F getSharedDrawScope() {
        return this.f17677p;
    }

    public boolean getShowLayoutBounds() {
        return this.f17651O;
    }

    public y0.g0 getSnapshotObserver() {
        return this.f17650N;
    }

    public K0 getSoftwareKeyboardController() {
        return this.f17680q0;
    }

    public N0.z getTextInputService() {
        return this.f17676o0;
    }

    public L0 getTextToolbar() {
        return this.f17695y0;
    }

    public View getView() {
        return this;
    }

    public O0 getViewConfiguration() {
        return this.f17657U;
    }

    public final C1828l getViewTreeOwners() {
        return (C1828l) this.f17668i0.getValue();
    }

    public U0 getWindowInfo() {
        return this.f17687u;
    }

    public final y0.d0 k(B3.e eVar, B3.a aVar, C0839b c0839b) {
        Reference poll;
        P.d dVar;
        Object obj;
        if (c0839b != null) {
            return new C1837p0(c0839b, null, this, eVar, aVar);
        }
        do {
            C0853D c0853d = this.f17631B0;
            poll = ((ReferenceQueue) c0853d.f10394o).poll();
            dVar = (P.d) c0853d.f10393n;
            if (poll != null) {
                dVar.m(poll);
            }
        } while (poll != null);
        while (true) {
            if (!dVar.l()) {
                obj = null;
                break;
            }
            obj = ((Reference) dVar.n(dVar.f6367p - 1)).get();
            if (obj != null) {
                break;
            }
        }
        y0.d0 d0Var = (y0.d0) obj;
        if (d0Var != null) {
            d0Var.l(eVar, aVar);
            return d0Var;
        }
        if (isHardwareAccelerated() && Build.VERSION.SDK_INT != 28) {
            return new C1837p0(getGraphicsContext().b(), getGraphicsContext(), this, eVar, aVar);
        }
        if (isHardwareAccelerated() && this.f17666g0) {
            try {
                return new E0(this, eVar, aVar);
            } catch (Throwable unused) {
                this.f17666g0 = false;
            }
        }
        if (this.f17653Q == null) {
            if (!Q0.f17429F) {
                AbstractC1798K.z(new View(getContext()));
            }
            C1831m0 c1831m0 = Q0.f17430G ? new C1831m0(getContext()) : new C1831m0(getContext());
            this.f17653Q = c1831m0;
            addView(c1831m0, -1);
        }
        C1831m0 c1831m02 = this.f17653Q;
        C3.l.c(c1831m02);
        return new Q0(this, c1831m02, eVar, aVar);
    }

    public final void m(y0.D d5, boolean z4) {
        this.f17656T.f(d5, z4);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0085 A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:5:0x004f, B:7:0x0058, B:12:0x006b, B:14:0x0075, B:19:0x0085, B:22:0x00ae, B:23:0x008c, B:29:0x0098, B:32:0x00a0, B:34:0x00b1, B:42:0x00c4, B:44:0x00ca, B:46:0x00de, B:47:0x00e1, B:49:0x00e5, B:51:0x00eb, B:53:0x00ef, B:54:0x00f5, B:57:0x00fd, B:60:0x0105, B:61:0x0111, B:63:0x0117, B:65:0x011d, B:67:0x0123, B:68:0x0129, B:70:0x012d, B:71:0x0131, B:76:0x0144, B:78:0x0148, B:79:0x014f, B:85:0x015f, B:86:0x0169, B:92:0x0176), top: B:4:0x004f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int n(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.C1842s.n(android.view.MotionEvent):int");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        InterfaceC0524t interfaceC0524t;
        androidx.lifecycle.J f5;
        InterfaceC0524t interfaceC0524t2;
        InterfaceC0524t interfaceC0524t3;
        super.onAttachedToWindow();
        this.f17687u.f17466a.setValue(Boolean.valueOf(hasWindowFocus()));
        p(getRoot());
        o(getRoot());
        getSnapshotObserver().f17157a.d();
        a0.a aVar = this.f17646K;
        if (aVar != null) {
            a0.e.f8049a.a(aVar);
        }
        InterfaceC0524t h5 = androidx.lifecycle.J.h(this);
        F2.f P4 = E3.a.P(this);
        C1828l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (h5 != null && P4 != null && (h5 != (interfaceC0524t3 = viewTreeOwners.f17571a) || P4 != interfaceC0524t3))) {
            if (h5 == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (P4 == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (interfaceC0524t = viewTreeOwners.f17571a) != null && (f5 = interfaceC0524t.f()) != null) {
                f5.n(this);
            }
            h5.f().a(this);
            C1828l c1828l = new C1828l(h5, P4);
            set_viewTreeOwners(c1828l);
            B3.c cVar = this.f17669j0;
            if (cVar != null) {
                cVar.invoke(c1828l);
            }
            this.f17669j0 = null;
        }
        int i5 = isInTouchMode() ? 1 : 2;
        C1277c c1277c = this.f17691w0;
        c1277c.getClass();
        c1277c.f13562a.setValue(new C1275a(i5));
        C1828l viewTreeOwners2 = getViewTreeOwners();
        androidx.lifecycle.J f6 = (viewTreeOwners2 == null || (interfaceC0524t2 = viewTreeOwners2.f17571a) == null) ? null : interfaceC0524t2.f();
        if (f6 == null) {
            e3.d.Z("No lifecycle owner exists");
            throw null;
        }
        f6.a(this);
        f6.a(this.f17629A);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f17670k0);
        getViewTreeObserver().addOnScrollChangedListener(this.f17671l0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f17672m0);
        if (Build.VERSION.SDK_INT >= 31) {
            C1795H.f17367a.b(this);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        Z.q qVar = (Z.q) this.f17678p0.get();
        C1804Q c1804q = (C1804Q) (qVar != null ? qVar.f7948b : null);
        if (c1804q == null) {
            return this.f17674n0.f5824d;
        }
        Z.q qVar2 = (Z.q) c1804q.f17425q.get();
        C1841r0 c1841r0 = (C1841r0) (qVar2 != null ? qVar2.f7948b : null);
        return c1841r0 != null && (c1841r0.f17626e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(E3.a.D(getContext()));
        int i5 = Build.VERSION.SDK_INT;
        if ((i5 >= 31 ? configuration.fontWeightAdjustment : 0) != this.f17686t0) {
            this.f17686t0 = i5 >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(m4.d.v(getContext()));
        }
        this.f17644J.invoke(configuration);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        if (r6 != false) goto L14;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r15) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.C1842s.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        b0.c cVar = this.f17629A;
        cVar.getClass();
        C0531a.f8609a.b(cVar, jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        InterfaceC0524t interfaceC0524t;
        super.onDetachedFromWindow();
        X.x xVar = getSnapshotObserver().f17157a;
        D1.G g5 = xVar.f7794g;
        if (g5 != null) {
            g5.e();
        }
        xVar.b();
        C1828l viewTreeOwners = getViewTreeOwners();
        androidx.lifecycle.J f5 = (viewTreeOwners == null || (interfaceC0524t = viewTreeOwners.f17571a) == null) ? null : interfaceC0524t.f();
        if (f5 == null) {
            e3.d.Z("No lifecycle owner exists");
            throw null;
        }
        f5.n(this.f17629A);
        f5.n(this);
        a0.a aVar = this.f17646K;
        if (aVar != null) {
            a0.e.f8049a.b(aVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f17670k0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f17671l0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f17672m0);
        if (Build.VERSION.SDK_INT >= 31) {
            C1795H.f17367a.a(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z4, int i5, Rect rect) {
        super.onFocusChanged(z4, i5, rect);
        if (z4 || hasFocus()) {
            return;
        }
        androidx.compose.ui.focus.b bVar = (androidx.compose.ui.focus.b) getFocusOwner();
        C0042f c0042f = bVar.f8453h;
        boolean z5 = c0042f.f581o;
        e0.s sVar = bVar.f8451f;
        if (z5) {
            AbstractC0661d.e(sVar, true, true);
            return;
        }
        try {
            c0042f.f581o = true;
            AbstractC0661d.e(sVar, true, true);
        } finally {
            C0042f.b(c0042f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        this.f17656T.j(this.f17641G0);
        this.f17654R = null;
        K();
        if (this.f17652P != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i7 - i5, i8 - i6);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        y0.P p4 = this.f17656T;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                p(getRoot());
            }
            long j5 = j(i5);
            int i7 = (int) (j5 >>> 32);
            int i8 = (int) (j5 & 4294967295L);
            long j6 = j(i6);
            int i9 = (int) (4294967295L & j6);
            int min = Math.min((int) (j6 >>> 32), 262142);
            int i10 = Integer.MAX_VALUE;
            int min2 = i9 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i9, 262142);
            int A4 = J2.a.A(min2 == Integer.MAX_VALUE ? min : min2);
            if (i8 != Integer.MAX_VALUE) {
                i10 = Math.min(A4, i8);
            }
            long s5 = J2.a.s(Math.min(A4, i7), i10, min, min2);
            T0.a aVar = this.f17654R;
            if (aVar == null) {
                this.f17654R = new T0.a(s5);
                this.f17655S = false;
            } else if (!T0.a.b(aVar.f7189a, s5)) {
                this.f17655S = true;
            }
            p4.q(s5);
            p4.l();
            setMeasuredDimension(getRoot().f16955J.f17054r.f16034n, getRoot().f16955J.f17054r.f16035o);
            if (this.f17652P != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().f16955J.f17054r.f16034n, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().f16955J.f17054r.f16035o, 1073741824));
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i5) {
        a0.a aVar;
        if (viewStructure == null || (aVar = this.f17646K) == null) {
            return;
        }
        a0.c cVar = a0.c.f8047a;
        a0.f fVar = aVar.f8045b;
        int a5 = cVar.a(viewStructure, fVar.f8050a.size());
        for (Map.Entry entry : fVar.f8050a.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            AbstractC0703a.p(entry.getValue());
            ViewStructure b5 = cVar.b(viewStructure, a5);
            if (b5 != null) {
                a0.d dVar = a0.d.f8048a;
                AutofillId a6 = dVar.a(viewStructure);
                C3.l.c(a6);
                dVar.g(b5, a6, intValue);
                cVar.d(b5, intValue, aVar.f8044a.getContext().getPackageName(), null, null);
                dVar.h(b5, 1);
                throw null;
            }
            a5++;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i5) {
        if (this.f17675o) {
            T0.k kVar = T0.k.f7205n;
            T0.k kVar2 = i5 != 0 ? i5 != 1 ? null : T0.k.f7206o : kVar;
            if (kVar2 != null) {
                kVar = kVar2;
            }
            setLayoutDirection(kVar);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        E0.k kVar;
        if (Build.VERSION.SDK_INT < 31 || (kVar = this.f17645J0) == null) {
            return;
        }
        kVar.a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        b0.c cVar = this.f17629A;
        cVar.getClass();
        C0531a.f8609a.c(cVar, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z4) {
        boolean a5;
        this.f17687u.f17466a.setValue(Boolean.valueOf(z4));
        this.f17643I0 = true;
        super.onWindowFocusChanged(z4);
        if (!z4 || getShowLayoutBounds() == (a5 = C1839q0.a())) {
            return;
        }
        setShowLayoutBounds(a5);
        o(getRoot());
    }

    public final void p(y0.D d5) {
        int i5 = 0;
        this.f17656T.p(d5, false);
        P.d v4 = d5.v();
        int i6 = v4.f6367p;
        if (i6 > 0) {
            Object[] objArr = v4.f6365n;
            do {
                p((y0.D) objArr[i5]);
                i5++;
            } while (i5 < i6);
        }
    }

    public final boolean r(MotionEvent motionEvent) {
        float x4 = motionEvent.getX();
        float y2 = motionEvent.getY();
        return 0.0f <= x4 && x4 <= ((float) getWidth()) && 0.0f <= y2 && y2 <= ((float) getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i5, Rect rect) {
        if (isFocused()) {
            return true;
        }
        int ordinal = ((androidx.compose.ui.focus.b) getFocusOwner()).f8451f.Q0().ordinal();
        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
            return super.requestFocus(i5, rect);
        }
        if (ordinal != 3) {
            throw new RuntimeException();
        }
        C0659b K4 = AbstractC0661d.K(i5);
        int i6 = K4 != null ? K4.f9198a : 7;
        Boolean d5 = ((androidx.compose.ui.focus.b) getFocusOwner()).d(i6, rect != null ? new C0700d(rect.left, rect.top, rect.right, rect.bottom) : null, new C0666i(i6, 1));
        if (d5 != null) {
            return d5.booleanValue();
        }
        return false;
    }

    public final boolean s(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f17697z0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public void setAccessibilityEventBatchIntervalMillis(long j5) {
        this.f17696z.f17329h = j5;
    }

    public final void setConfigurationChangeObserver(B3.c cVar) {
        this.f17644J = cVar;
    }

    public final void setContentCaptureManager$ui_release(b0.c cVar) {
        this.f17629A = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public void setCoroutineContext(InterfaceC1493i interfaceC1493i) {
        int i5;
        int i6;
        this.f17683s = interfaceC1493i;
        Z.n nVar = (Z.n) getRoot().I.f5733f;
        if (nVar instanceof C1465B) {
            ((C1465B) nVar).R0();
        }
        Z.n nVar2 = nVar.f7933n;
        if (!nVar2.f7945z) {
            e3.d.Y("visitSubtree called on an unattached node");
            throw null;
        }
        Z.n nVar3 = nVar2.f7938s;
        y0.D t4 = AbstractC1753f.t(nVar);
        int[] iArr = new int[16];
        P.d[] dVarArr = new P.d[16];
        int i7 = 0;
        while (t4 != null) {
            if (nVar3 == null) {
                nVar3 = (Z.n) t4.I.f5733f;
            }
            if ((nVar3.f7936q & 16) != 0) {
                while (nVar3 != null) {
                    if ((nVar3.f7935p & 16) != 0) {
                        AbstractC1760m abstractC1760m = nVar3;
                        ?? r9 = 0;
                        while (abstractC1760m != 0) {
                            if (abstractC1760m instanceof y0.j0) {
                                y0.j0 j0Var = (y0.j0) abstractC1760m;
                                if (j0Var instanceof C1465B) {
                                    ((C1465B) j0Var).R0();
                                }
                            } else if ((abstractC1760m.f7935p & 16) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                                Z.n nVar4 = abstractC1760m.f17180B;
                                int i8 = 0;
                                abstractC1760m = abstractC1760m;
                                r9 = r9;
                                while (nVar4 != null) {
                                    if ((nVar4.f7935p & 16) != 0) {
                                        i8++;
                                        r9 = r9;
                                        if (i8 == 1) {
                                            abstractC1760m = nVar4;
                                        } else {
                                            if (r9 == 0) {
                                                r9 = new P.d(new Z.n[16]);
                                            }
                                            if (abstractC1760m != 0) {
                                                r9.b(abstractC1760m);
                                                abstractC1760m = 0;
                                            }
                                            r9.b(nVar4);
                                        }
                                    }
                                    nVar4 = nVar4.f7938s;
                                    abstractC1760m = abstractC1760m;
                                    r9 = r9;
                                }
                                if (i8 == 1) {
                                }
                            }
                            abstractC1760m = AbstractC1753f.f(r9);
                        }
                    }
                    nVar3 = nVar3.f7938s;
                }
            }
            P.d v4 = t4.v();
            if (!v4.k()) {
                if (i7 >= iArr.length) {
                    iArr = Arrays.copyOf(iArr, iArr.length * 2);
                    C3.l.e(iArr, "copyOf(this, newSize)");
                    Object[] copyOf = Arrays.copyOf(dVarArr, dVarArr.length * 2);
                    C3.l.e(copyOf, "copyOf(this, newSize)");
                    dVarArr = (P.d[]) copyOf;
                }
                iArr[i7] = v4.f6367p - 1;
                dVarArr[i7] = v4;
                i7++;
            }
            if (i7 <= 0 || (i6 = iArr[i7 - 1]) < 0) {
                t4 = null;
            } else {
                if (i7 <= 0) {
                    throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()".toString());
                }
                P.d dVar = dVarArr[i5];
                C3.l.c(dVar);
                if (i6 > 0) {
                    iArr[i5] = iArr[i5] - 1;
                } else if (i6 == 0) {
                    dVarArr[i5] = null;
                    i7--;
                }
                t4 = (y0.D) dVar.f6365n[i6];
            }
            nVar3 = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j5) {
        this.f17663d0 = j5;
    }

    public final void setOnViewTreeOwnersAvailable(B3.c cVar) {
        C1828l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            cVar.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f17669j0 = cVar;
    }

    public void setShowLayoutBounds(boolean z4) {
        this.f17651O = z4;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final long t(long j5) {
        D();
        long b5 = g0.E.b(j5, this.f17661b0);
        return e3.d.r(C0699c.d(this.f17665f0) + C0699c.d(b5), C0699c.e(this.f17665f0) + C0699c.e(b5));
    }

    public final void u(boolean z4) {
        C1838q c1838q;
        y0.P p4 = this.f17656T;
        if (p4.f17075b.y() || ((P.d) p4.f17078e.f10393n).l()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z4) {
                try {
                    c1838q = this.f17641G0;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } else {
                c1838q = null;
            }
            if (p4.j(c1838q)) {
                requestLayout();
            }
            p4.a(false);
            Trace.endSection();
        }
    }

    public final void v(y0.D d5, long j5) {
        y0.P p4 = this.f17656T;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            p4.k(d5, j5);
            if (!p4.f17075b.y()) {
                p4.a(false);
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void w(y0.d0 d0Var, boolean z4) {
        ArrayList arrayList = this.f17636E;
        if (!z4) {
            if (this.f17640G) {
                return;
            }
            arrayList.remove(d0Var);
            ArrayList arrayList2 = this.f17638F;
            if (arrayList2 != null) {
                arrayList2.remove(d0Var);
                return;
            }
            return;
        }
        if (!this.f17640G) {
            arrayList.add(d0Var);
            return;
        }
        ArrayList arrayList3 = this.f17638F;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.f17638F = arrayList3;
        }
        arrayList3.add(d0Var);
    }

    public final void x() {
        if (this.f17648L) {
            X.x xVar = getSnapshotObserver().f17157a;
            synchronized (xVar.f7793f) {
                try {
                    P.d dVar = xVar.f7793f;
                    int i5 = dVar.f6367p;
                    int i6 = 0;
                    for (int i7 = 0; i7 < i5; i7++) {
                        X.w wVar = (X.w) dVar.f6365n[i7];
                        wVar.e();
                        if (!(wVar.f7781f.f11634e != 0)) {
                            i6++;
                        } else if (i6 > 0) {
                            Object[] objArr = dVar.f6365n;
                            objArr[i7 - i6] = objArr[i7];
                        }
                    }
                    int i8 = i5 - i6;
                    AbstractC1304l.O(i8, i5, null, dVar.f6365n);
                    dVar.f6367p = i8;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f17648L = false;
        }
        Z z4 = this.f17652P;
        if (z4 != null) {
            h(z4);
        }
        while (this.f17633C0.l()) {
            int i9 = this.f17633C0.f6367p;
            for (int i10 = 0; i10 < i9; i10++) {
                Object[] objArr2 = this.f17633C0.f6365n;
                B3.a aVar = (B3.a) objArr2[i10];
                objArr2[i10] = null;
                if (aVar != null) {
                    aVar.a();
                }
            }
            this.f17633C0.o(0, i9);
        }
    }

    public final C0700d y() {
        if (isFocused()) {
            e0.s g5 = AbstractC0661d.g(((androidx.compose.ui.focus.b) getFocusOwner()).f8451f);
            if (g5 != null) {
                return AbstractC0661d.j(g5);
            }
            return null;
        }
        View findFocus = findFocus();
        if (findFocus != null) {
            return AbstractC0661d.d(findFocus);
        }
        return null;
    }

    public final void z(y0.D d5) {
        C1791D c1791d = this.f17696z;
        c1791d.f17346y = true;
        if (c1791d.q()) {
            c1791d.s(d5);
        }
        b0.c cVar = this.f17629A;
        cVar.f8626u = true;
        if (cVar.e() && cVar.f8627v.add(d5)) {
            cVar.f8628w.p(o3.z.f13166a);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i5) {
        C3.l.c(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i5, layoutParams, true);
    }

    public C1818g getAccessibilityManager() {
        return this.f17630B;
    }

    public C1820h getClipboardManager() {
        return this.f17649M;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i5, int i6) {
        ViewGroup.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.width = i5;
        generateDefaultLayoutParams.height = i6;
        addViewInLayout(view, -1, generateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i5, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}
