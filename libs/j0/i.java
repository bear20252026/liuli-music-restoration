package j0;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import f0.C0699c;
import g0.AbstractC0727d;
import g0.C0726c;
import g0.C0741s;
import g0.C0743u;
import g0.L;
import g0.M;
import g0.r;
import i0.C0809b;
import k0.AbstractC0875a;

/* loaded from: classes.dex */
public final class i implements InterfaceC0841d {

    /* renamed from: B, reason: collision with root package name */
    public static final h f10299B = new Canvas();

    /* renamed from: A, reason: collision with root package name */
    public M f10300A;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0875a f10301b;

    /* renamed from: c, reason: collision with root package name */
    public final C0741s f10302c;

    /* renamed from: d, reason: collision with root package name */
    public final o f10303d;

    /* renamed from: e, reason: collision with root package name */
    public final Resources f10304e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f10305f;

    /* renamed from: g, reason: collision with root package name */
    public int f10306g;

    /* renamed from: h, reason: collision with root package name */
    public int f10307h;

    /* renamed from: i, reason: collision with root package name */
    public long f10308i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10309j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f10310k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f10311l;

    /* renamed from: m, reason: collision with root package name */
    public final int f10312m;

    /* renamed from: n, reason: collision with root package name */
    public int f10313n;

    /* renamed from: o, reason: collision with root package name */
    public float f10314o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f10315p;

    /* renamed from: q, reason: collision with root package name */
    public float f10316q;

    /* renamed from: r, reason: collision with root package name */
    public float f10317r;

    /* renamed from: s, reason: collision with root package name */
    public float f10318s;

    /* renamed from: t, reason: collision with root package name */
    public float f10319t;

    /* renamed from: u, reason: collision with root package name */
    public float f10320u;

    /* renamed from: v, reason: collision with root package name */
    public long f10321v;

    /* renamed from: w, reason: collision with root package name */
    public long f10322w;

    /* renamed from: x, reason: collision with root package name */
    public float f10323x;

    /* renamed from: y, reason: collision with root package name */
    public float f10324y;

    /* renamed from: z, reason: collision with root package name */
    public float f10325z;

    public i(AbstractC0875a abstractC0875a) {
        C0741s c0741s = new C0741s();
        C0809b c0809b = new C0809b();
        this.f10301b = abstractC0875a;
        this.f10302c = c0741s;
        o oVar = new o(abstractC0875a, c0741s, c0809b);
        this.f10303d = oVar;
        this.f10304e = abstractC0875a.getResources();
        this.f10305f = new Rect();
        abstractC0875a.addView(oVar);
        oVar.setClipBounds(null);
        this.f10308i = 0L;
        View.generateViewId();
        this.f10312m = 3;
        this.f10313n = 0;
        this.f10314o = 1.0f;
        this.f10316q = 1.0f;
        this.f10317r = 1.0f;
        long j5 = C0743u.f9682b;
        this.f10321v = j5;
        this.f10322w = j5;
    }

    @Override // j0.InterfaceC0841d
    public final int A() {
        return this.f10313n;
    }

    @Override // j0.InterfaceC0841d
    public final float B() {
        return this.f10323x;
    }

    @Override // j0.InterfaceC0841d
    public final void C(int i5) {
        this.f10313n = i5;
        if (e4.l.z(i5, 1) || (!L.p(this.f10312m, 3))) {
            d(1);
        } else {
            d(this.f10313n);
        }
    }

    @Override // j0.InterfaceC0841d
    public final void D(long j5) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f10322w = j5;
            this.f10303d.setOutlineSpotShadowColor(L.G(j5));
        }
    }

    @Override // j0.InterfaceC0841d
    public final Matrix E() {
        return this.f10303d.getMatrix();
    }

    @Override // j0.InterfaceC0841d
    public final void F(int i5, int i6, long j5) {
        boolean a5 = T0.j.a(this.f10308i, j5);
        o oVar = this.f10303d;
        if (a5) {
            int i7 = this.f10306g;
            if (i7 != i5) {
                oVar.offsetLeftAndRight(i5 - i7);
            }
            int i8 = this.f10307h;
            if (i8 != i6) {
                oVar.offsetTopAndBottom(i6 - i8);
            }
        } else {
            if (l()) {
                this.f10309j = true;
            }
            int i9 = (int) (j5 >> 32);
            int i10 = (int) (4294967295L & j5);
            oVar.layout(i5, i6, i5 + i9, i6 + i10);
            this.f10308i = j5;
            if (this.f10315p) {
                oVar.setPivotX(i9 / 2.0f);
                oVar.setPivotY(i10 / 2.0f);
            }
        }
        this.f10306g = i5;
        this.f10307h = i6;
    }

    @Override // j0.InterfaceC0841d
    public final float G() {
        return this.f10324y;
    }

    @Override // j0.InterfaceC0841d
    public final float H() {
        return this.f10320u;
    }

    @Override // j0.InterfaceC0841d
    public final float I() {
        return this.f10317r;
    }

    @Override // j0.InterfaceC0841d
    public final float J() {
        return this.f10325z;
    }

    @Override // j0.InterfaceC0841d
    public final int K() {
        return this.f10312m;
    }

    @Override // j0.InterfaceC0841d
    public final void L(r rVar) {
        Rect rect;
        boolean z4 = this.f10309j;
        o oVar = this.f10303d;
        if (z4) {
            if (!l() || this.f10310k) {
                rect = null;
            } else {
                rect = this.f10305f;
                rect.left = 0;
                rect.top = 0;
                rect.right = oVar.getWidth();
                rect.bottom = oVar.getHeight();
            }
            oVar.setClipBounds(rect);
        }
        if (AbstractC0727d.a(rVar).isHardwareAccelerated()) {
            this.f10301b.a(rVar, oVar, oVar.getDrawingTime());
        }
    }

    @Override // j0.InterfaceC0841d
    public final void M(long j5) {
        boolean Q4 = e3.d.Q(j5);
        o oVar = this.f10303d;
        if (!Q4) {
            this.f10315p = false;
            oVar.setPivotX(C0699c.d(j5));
            oVar.setPivotY(C0699c.e(j5));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                oVar.resetPivot();
                return;
            }
            this.f10315p = true;
            oVar.setPivotX(((int) (this.f10308i >> 32)) / 2.0f);
            oVar.setPivotY(((int) (this.f10308i & 4294967295L)) / 2.0f);
        }
    }

    @Override // j0.InterfaceC0841d
    public final long N() {
        return this.f10321v;
    }

    @Override // j0.InterfaceC0841d
    public final float a() {
        return this.f10314o;
    }

    @Override // j0.InterfaceC0841d
    public final void b(float f5) {
        this.f10324y = f5;
        this.f10303d.setRotationY(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void c(float f5) {
        this.f10314o = f5;
        this.f10303d.setAlpha(f5);
    }

    public final void d(int i5) {
        boolean z4 = true;
        boolean z5 = e4.l.z(i5, 1);
        o oVar = this.f10303d;
        if (z5) {
            oVar.setLayerType(2, null);
        } else if (e4.l.z(i5, 2)) {
            oVar.setLayerType(0, null);
            z4 = false;
        } else {
            oVar.setLayerType(0, null);
        }
        oVar.setCanUseCompositingLayer$ui_graphics_release(z4);
    }

    @Override // j0.InterfaceC0841d
    public final void e(float f5) {
        this.f10325z = f5;
        this.f10303d.setRotation(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void f(float f5) {
        this.f10319t = f5;
        this.f10303d.setTranslationY(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void g(float f5) {
        this.f10316q = f5;
        this.f10303d.setScaleX(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void h() {
        this.f10301b.removeViewInLayout(this.f10303d);
    }

    @Override // j0.InterfaceC0841d
    public final void i(float f5) {
        this.f10318s = f5;
        this.f10303d.setTranslationX(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void j(float f5) {
        this.f10317r = f5;
        this.f10303d.setScaleY(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void k(M m2) {
        this.f10300A = m2;
        if (Build.VERSION.SDK_INT >= 31) {
            this.f10303d.setRenderEffect(m2 != null ? m2.a() : null);
        }
    }

    public final boolean l() {
        return this.f10311l || this.f10303d.getClipToOutline();
    }

    @Override // j0.InterfaceC0841d
    public final void m(float f5) {
        this.f10303d.setCameraDistance(f5 * this.f10304e.getDisplayMetrics().densityDpi);
    }

    @Override // j0.InterfaceC0841d
    public final void o(float f5) {
        this.f10323x = f5;
        this.f10303d.setRotationX(f5);
    }

    @Override // j0.InterfaceC0841d
    public final float p() {
        return this.f10316q;
    }

    @Override // j0.InterfaceC0841d
    public final void q(float f5) {
        this.f10320u = f5;
        this.f10303d.setElevation(f5);
    }

    @Override // j0.InterfaceC0841d
    public final float r() {
        return this.f10319t;
    }

    @Override // j0.InterfaceC0841d
    public final M s() {
        return this.f10300A;
    }

    @Override // j0.InterfaceC0841d
    public final long t() {
        return this.f10322w;
    }

    @Override // j0.InterfaceC0841d
    public final void u(long j5) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f10321v = j5;
            this.f10303d.setOutlineAmbientShadowColor(L.G(j5));
        }
    }

    @Override // j0.InterfaceC0841d
    public final void v(Outline outline, long j5) {
        o oVar = this.f10303d;
        oVar.f10336r = outline;
        oVar.invalidateOutline();
        if (l() && outline != null) {
            oVar.setClipToOutline(true);
            if (this.f10311l) {
                this.f10311l = false;
                this.f10309j = true;
            }
        }
        this.f10310k = outline != null;
    }

    @Override // j0.InterfaceC0841d
    public final float w() {
        return this.f10303d.getCameraDistance() / this.f10304e.getDisplayMetrics().densityDpi;
    }

    @Override // j0.InterfaceC0841d
    public final void x(T0.b bVar, T0.k kVar, C0839b c0839b, B3.c cVar) {
        o oVar = this.f10303d;
        ViewParent parent = oVar.getParent();
        AbstractC0875a abstractC0875a = this.f10301b;
        if (parent == null) {
            abstractC0875a.addView(oVar);
        }
        oVar.f10338t = bVar;
        oVar.f10339u = kVar;
        oVar.f10340v = cVar;
        oVar.f10341w = c0839b;
        if (oVar.isAttachedToWindow()) {
            oVar.setVisibility(4);
            oVar.setVisibility(0);
            try {
                C0741s c0741s = this.f10302c;
                h hVar = f10299B;
                C0726c c0726c = c0741s.f9680a;
                Canvas canvas = c0726c.f9656a;
                c0726c.f9656a = hVar;
                abstractC0875a.a(c0726c, oVar, oVar.getDrawingTime());
                c0741s.f9680a.f9656a = canvas;
            } catch (Throwable unused) {
            }
        }
    }

    @Override // j0.InterfaceC0841d
    public final float y() {
        return this.f10318s;
    }

    @Override // j0.InterfaceC0841d
    public final void z(boolean z4) {
        boolean z5 = false;
        this.f10311l = z4 && !this.f10310k;
        this.f10309j = true;
        if (z4 && this.f10310k) {
            z5 = true;
        }
        this.f10303d.setClipToOutline(z5);
    }
}
