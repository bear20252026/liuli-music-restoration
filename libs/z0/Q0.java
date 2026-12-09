package z0;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import f0.C0698b;
import f0.C0699c;
import g0.C0726c;
import g0.C0741s;
import j0.C0839b;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class Q0 extends View implements y0.d0 {

    /* renamed from: C, reason: collision with root package name */
    public static final K.Z f17426C = new K.Z(4);

    /* renamed from: D, reason: collision with root package name */
    public static Method f17427D;

    /* renamed from: E, reason: collision with root package name */
    public static Field f17428E;

    /* renamed from: F, reason: collision with root package name */
    public static boolean f17429F;

    /* renamed from: G, reason: collision with root package name */
    public static boolean f17430G;

    /* renamed from: A, reason: collision with root package name */
    public final long f17431A;

    /* renamed from: B, reason: collision with root package name */
    public int f17432B;

    /* renamed from: n, reason: collision with root package name */
    public final C1842s f17433n;

    /* renamed from: o, reason: collision with root package name */
    public final C1831m0 f17434o;

    /* renamed from: p, reason: collision with root package name */
    public B3.e f17435p;

    /* renamed from: q, reason: collision with root package name */
    public B3.a f17436q;

    /* renamed from: r, reason: collision with root package name */
    public final C1851w0 f17437r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f17438s;

    /* renamed from: t, reason: collision with root package name */
    public Rect f17439t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f17440u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f17441v;

    /* renamed from: w, reason: collision with root package name */
    public final C0741s f17442w;

    /* renamed from: x, reason: collision with root package name */
    public final F1.L f17443x;

    /* renamed from: y, reason: collision with root package name */
    public long f17444y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f17445z;

    public Q0(C1842s c1842s, C1831m0 c1831m0, B3.e eVar, B3.a aVar) {
        super(c1842s.getContext());
        this.f17433n = c1842s;
        this.f17434o = c1831m0;
        this.f17435p = eVar;
        this.f17436q = aVar;
        this.f17437r = new C1851w0();
        this.f17442w = new C0741s();
        this.f17443x = new F1.L(C1813d0.f17510r);
        int i5 = g0.X.f9652c;
        this.f17444y = g0.X.f9651b;
        this.f17445z = true;
        setWillNotDraw(false);
        c1831m0.addView(this);
        this.f17431A = View.generateViewId();
    }

    private final g0.J getManualClipPath() {
        if (getClipToOutline()) {
            C1851w0 c1851w0 = this.f17437r;
            if (!(!c1851w0.f17711g)) {
                c1851w0.d();
                return c1851w0.f17709e;
            }
        }
        return null;
    }

    private final void setInvalidated(boolean z4) {
        if (z4 != this.f17440u) {
            this.f17440u = z4;
            this.f17433n.w(this, z4);
        }
    }

    @Override // y0.d0
    public final long a(long j5, boolean z4) {
        F1.L l5 = this.f17443x;
        if (!z4) {
            return g0.E.b(j5, l5.c(this));
        }
        float[] b5 = l5.b(this);
        if (b5 != null) {
            return g0.E.b(j5, b5);
        }
        return 9187343241974906880L;
    }

    @Override // y0.d0
    public final void b(long j5) {
        int i5 = (int) (j5 >> 32);
        int i6 = (int) (j5 & 4294967295L);
        if (i5 == getWidth() && i6 == getHeight()) {
            return;
        }
        setPivotX(g0.X.b(this.f17444y) * i5);
        setPivotY(g0.X.c(this.f17444y) * i6);
        setOutlineProvider(this.f17437r.b() != null ? f17426C : null);
        layout(getLeft(), getTop(), getLeft() + i5, getTop() + i6);
        m();
        this.f17443x.d();
    }

    @Override // y0.d0
    public final void c(float[] fArr) {
        g0.E.g(fArr, this.f17443x.c(this));
    }

    @Override // y0.d0
    public final void d(g0.r rVar, C0839b c0839b) {
        boolean z4 = getElevation() > 0.0f;
        this.f17441v = z4;
        if (z4) {
            rVar.s();
        }
        this.f17434o.a(rVar, this, getDrawingTime());
        if (this.f17441v) {
            rVar.p();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z4;
        C0741s c0741s = this.f17442w;
        C0726c c0726c = c0741s.f9680a;
        Canvas canvas2 = c0726c.f9656a;
        c0726c.f9656a = canvas;
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z4 = false;
        } else {
            c0726c.n();
            this.f17437r.a(c0726c);
            z4 = true;
        }
        B3.e eVar = this.f17435p;
        if (eVar != null) {
            eVar.invoke(c0726c, null);
        }
        if (z4) {
            c0726c.m();
        }
        c0741s.f9680a.f9656a = canvas2;
        setInvalidated(false);
    }

    @Override // y0.d0
    public final void e(float[] fArr) {
        float[] b5 = this.f17443x.b(this);
        if (b5 != null) {
            g0.E.g(fArr, b5);
        }
    }

    @Override // y0.d0
    public final void f() {
        setInvalidated(false);
        C1842s c1842s = this.f17433n;
        c1842s.f17648L = true;
        this.f17435p = null;
        this.f17436q = null;
        c1842s.E(this);
        this.f17434o.removeViewInLayout(this);
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // y0.d0
    public final void g(C0698b c0698b, boolean z4) {
        F1.L l5 = this.f17443x;
        if (!z4) {
            g0.E.c(l5.c(this), c0698b);
            return;
        }
        float[] b5 = l5.b(this);
        if (b5 != null) {
            g0.E.c(b5, c0698b);
            return;
        }
        c0698b.f9511a = 0.0f;
        c0698b.f9512b = 0.0f;
        c0698b.f9513c = 0.0f;
        c0698b.f9514d = 0.0f;
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final C1831m0 getContainer() {
        return this.f17434o;
    }

    public long getLayerId() {
        return this.f17431A;
    }

    public final C1842s getOwnerView() {
        return this.f17433n;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return P0.a(this.f17433n);
        }
        return -1L;
    }

    @Override // y0.d0
    public final void h(long j5) {
        int i5 = (int) (j5 >> 32);
        int left = getLeft();
        F1.L l5 = this.f17443x;
        if (i5 != left) {
            offsetLeftAndRight(i5 - getLeft());
            l5.d();
        }
        int i6 = (int) (j5 & 4294967295L);
        if (i6 != getTop()) {
            offsetTopAndBottom(i6 - getTop());
            l5.d();
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f17445z;
    }

    @Override // y0.d0
    public final void i() {
        if (!this.f17440u || f17430G) {
            return;
        }
        AbstractC1798K.z(this);
        setInvalidated(false);
    }

    @Override // android.view.View, y0.d0
    public final void invalidate() {
        if (this.f17440u) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.f17433n.invalidate();
    }

    @Override // y0.d0
    public final void j(g0.O o5) {
        B3.a aVar;
        int i5 = o5.f9612n | this.f17432B;
        if ((i5 & 4096) != 0) {
            long j5 = o5.f9605A;
            this.f17444y = j5;
            setPivotX(g0.X.b(j5) * getWidth());
            setPivotY(g0.X.c(this.f17444y) * getHeight());
        }
        if ((i5 & 1) != 0) {
            setScaleX(o5.f9613o);
        }
        if ((i5 & 2) != 0) {
            setScaleY(o5.f9614p);
        }
        if ((i5 & 4) != 0) {
            setAlpha(o5.f9615q);
        }
        if ((i5 & 8) != 0) {
            setTranslationX(o5.f9616r);
        }
        if ((i5 & 16) != 0) {
            setTranslationY(o5.f9617s);
        }
        if ((i5 & 32) != 0) {
            setElevation(o5.f9618t);
        }
        if ((i5 & 1024) != 0) {
            setRotation(o5.f9623y);
        }
        if ((i5 & 256) != 0) {
            setRotationX(o5.f9621w);
        }
        if ((i5 & 512) != 0) {
            setRotationY(o5.f9622x);
        }
        if ((i5 & 2048) != 0) {
            setCameraDistancePx(o5.f9624z);
        }
        boolean z4 = true;
        boolean z5 = getManualClipPath() != null;
        boolean z6 = o5.f9607C;
        d.F f5 = g0.L.f9599a;
        boolean z7 = z6 && o5.f9606B != f5;
        if ((i5 & 24576) != 0) {
            this.f17438s = z6 && o5.f9606B == f5;
            m();
            setClipToOutline(z7);
        }
        boolean c5 = this.f17437r.c(o5.I, o5.f9615q, z7, o5.f9618t, o5.f9609E);
        C1851w0 c1851w0 = this.f17437r;
        if (c1851w0.f17710f) {
            setOutlineProvider(c1851w0.b() != null ? f17426C : null);
        }
        boolean z8 = getManualClipPath() != null;
        if (z5 != z8 || (z8 && c5)) {
            invalidate();
        }
        if (!this.f17441v && getElevation() > 0.0f && (aVar = this.f17436q) != null) {
            aVar.a();
        }
        if ((i5 & 7963) != 0) {
            this.f17443x.d();
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 28) {
            int i7 = i5 & 64;
            S0 s02 = S0.f17450a;
            if (i7 != 0) {
                s02.a(this, g0.L.G(o5.f9619u));
            }
            if ((i5 & 128) != 0) {
                s02.b(this, g0.L.G(o5.f9620v));
            }
        }
        if (i6 >= 31 && (131072 & i5) != 0) {
            T0.f17451a.a(this, o5.H);
        }
        if ((i5 & 32768) != 0) {
            int i8 = o5.f9608D;
            if (g0.L.q(i8, 1)) {
                setLayerType(2, null);
            } else if (g0.L.q(i8, 2)) {
                setLayerType(0, null);
                z4 = false;
            } else {
                setLayerType(0, null);
            }
            this.f17445z = z4;
        }
        this.f17432B = o5.f9612n;
    }

    @Override // y0.d0
    public final boolean k(long j5) {
        g0.I i5;
        float d5 = C0699c.d(j5);
        float e5 = C0699c.e(j5);
        if (this.f17438s) {
            return 0.0f <= d5 && d5 < ((float) getWidth()) && 0.0f <= e5 && e5 < ((float) getHeight());
        }
        if (!getClipToOutline()) {
            return true;
        }
        C1851w0 c1851w0 = this.f17437r;
        if (c1851w0.f17717m && (i5 = c1851w0.f17707c) != null) {
            return AbstractC1798K.s(i5, C0699c.d(j5), C0699c.e(j5), null, null);
        }
        return true;
    }

    @Override // y0.d0
    public final void l(B3.e eVar, B3.a aVar) {
        this.f17434o.addView(this);
        this.f17438s = false;
        this.f17441v = false;
        int i5 = g0.X.f9652c;
        this.f17444y = g0.X.f9651b;
        this.f17435p = eVar;
        this.f17436q = aVar;
    }

    public final void m() {
        Rect rect;
        if (this.f17438s) {
            Rect rect2 = this.f17439t;
            if (rect2 == null) {
                this.f17439t = new Rect(0, 0, getWidth(), getHeight());
            } else {
                C3.l.c(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.f17439t;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    @Override // android.view.View
    public final void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
    }

    public final void setCameraDistancePx(float f5) {
        setCameraDistance(f5 * getResources().getDisplayMetrics().densityDpi);
    }
}
