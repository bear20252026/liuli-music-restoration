package z0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import g0.C0726c;
import g0.C0741s;
import s.C1399D;

/* loaded from: classes.dex */
public final class A0 implements InterfaceC1825j0 {

    /* renamed from: g, reason: collision with root package name */
    public static boolean f17301g = true;

    /* renamed from: a, reason: collision with root package name */
    public final RenderNode f17302a;

    /* renamed from: b, reason: collision with root package name */
    public int f17303b;

    /* renamed from: c, reason: collision with root package name */
    public int f17304c;

    /* renamed from: d, reason: collision with root package name */
    public int f17305d;

    /* renamed from: e, reason: collision with root package name */
    public int f17306e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f17307f;

    public A0(C1842s c1842s) {
        RenderNode create = RenderNode.create("Compose", c1842s);
        this.f17302a = create;
        if (f17301g) {
            create.setScaleX(create.getScaleX());
            create.setScaleY(create.getScaleY());
            create.setTranslationX(create.getTranslationX());
            create.setTranslationY(create.getTranslationY());
            create.setElevation(create.getElevation());
            create.setRotation(create.getRotation());
            create.setRotationX(create.getRotationX());
            create.setRotationY(create.getRotationY());
            create.setCameraDistance(create.getCameraDistance());
            create.setPivotX(create.getPivotX());
            create.setPivotY(create.getPivotY());
            create.setClipToOutline(create.getClipToOutline());
            create.setClipToBounds(false);
            create.setAlpha(create.getAlpha());
            create.isValid();
            create.setLeftTopRightBottom(0, 0, 0, 0);
            create.offsetLeftAndRight(0);
            create.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                G0 g02 = G0.f17366a;
                g02.c(create, g02.a(create));
                g02.d(create, g02.b(create));
            }
            F0.f17364a.a(create);
            create.setLayerType(0);
            create.setHasOverlappingRendering(create.hasOverlappingRendering());
            f17301g = false;
        }
    }

    @Override // z0.InterfaceC1825j0
    public final void A(float f5) {
        this.f17302a.setPivotY(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void B(float f5) {
        this.f17302a.setElevation(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final int C() {
        return this.f17305d;
    }

    @Override // z0.InterfaceC1825j0
    public final boolean D() {
        return this.f17302a.getClipToOutline();
    }

    @Override // z0.InterfaceC1825j0
    public final void E(int i5) {
        this.f17304c += i5;
        this.f17306e += i5;
        this.f17302a.offsetTopAndBottom(i5);
    }

    @Override // z0.InterfaceC1825j0
    public final void F(boolean z4) {
        this.f17302a.setClipToOutline(z4);
    }

    @Override // z0.InterfaceC1825j0
    public final void G(int i5) {
        if (g0.L.q(i5, 1)) {
            this.f17302a.setLayerType(2);
            this.f17302a.setHasOverlappingRendering(true);
        } else if (g0.L.q(i5, 2)) {
            this.f17302a.setLayerType(0);
            this.f17302a.setHasOverlappingRendering(false);
        } else {
            this.f17302a.setLayerType(0);
            this.f17302a.setHasOverlappingRendering(true);
        }
    }

    @Override // z0.InterfaceC1825j0
    public final void H(Outline outline) {
        this.f17302a.setOutline(outline);
    }

    @Override // z0.InterfaceC1825j0
    public final void I(int i5) {
        if (Build.VERSION.SDK_INT >= 28) {
            G0.f17366a.d(this.f17302a, i5);
        }
    }

    @Override // z0.InterfaceC1825j0
    public final boolean J() {
        return this.f17302a.setHasOverlappingRendering(true);
    }

    @Override // z0.InterfaceC1825j0
    public final void K(Matrix matrix) {
        this.f17302a.getMatrix(matrix);
    }

    @Override // z0.InterfaceC1825j0
    public final float L() {
        return this.f17302a.getElevation();
    }

    @Override // z0.InterfaceC1825j0
    public final float a() {
        return this.f17302a.getAlpha();
    }

    @Override // z0.InterfaceC1825j0
    public final void b(float f5) {
        this.f17302a.setRotationY(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void c(float f5) {
        this.f17302a.setAlpha(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final int d() {
        return this.f17306e - this.f17304c;
    }

    @Override // z0.InterfaceC1825j0
    public final void e(float f5) {
        this.f17302a.setRotation(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void f(float f5) {
        this.f17302a.setTranslationY(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void g(float f5) {
        this.f17302a.setScaleX(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void h() {
        F0.f17364a.a(this.f17302a);
    }

    @Override // z0.InterfaceC1825j0
    public final void i(float f5) {
        this.f17302a.setTranslationX(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void j(float f5) {
        this.f17302a.setScaleY(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void k(g0.M m2) {
    }

    @Override // z0.InterfaceC1825j0
    public final int l() {
        return this.f17305d - this.f17303b;
    }

    @Override // z0.InterfaceC1825j0
    public final void m(float f5) {
        this.f17302a.setCameraDistance(-f5);
    }

    @Override // z0.InterfaceC1825j0
    public final boolean n() {
        return this.f17302a.isValid();
    }

    @Override // z0.InterfaceC1825j0
    public final void o(float f5) {
        this.f17302a.setRotationX(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void p(int i5) {
        this.f17303b += i5;
        this.f17305d += i5;
        this.f17302a.offsetLeftAndRight(i5);
    }

    @Override // z0.InterfaceC1825j0
    public final int q() {
        return this.f17306e;
    }

    @Override // z0.InterfaceC1825j0
    public final void r(C0741s c0741s, g0.J j5, C1399D c1399d) {
        DisplayListCanvas start = this.f17302a.start(l(), d());
        Canvas w4 = c0741s.a().w();
        c0741s.a().x((Canvas) start);
        C0726c a5 = c0741s.a();
        if (j5 != null) {
            a5.n();
            a5.h(j5, 1);
        }
        c1399d.invoke(a5);
        if (j5 != null) {
            a5.m();
        }
        c0741s.a().x(w4);
        this.f17302a.end(start);
    }

    @Override // z0.InterfaceC1825j0
    public final boolean s() {
        return this.f17307f;
    }

    @Override // z0.InterfaceC1825j0
    public final void t(Canvas canvas) {
        ((DisplayListCanvas) canvas).drawRenderNode(this.f17302a);
    }

    @Override // z0.InterfaceC1825j0
    public final int u() {
        return this.f17304c;
    }

    @Override // z0.InterfaceC1825j0
    public final int v() {
        return this.f17303b;
    }

    @Override // z0.InterfaceC1825j0
    public final void w(float f5) {
        this.f17302a.setPivotX(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void x(boolean z4) {
        this.f17307f = z4;
        this.f17302a.setClipToBounds(z4);
    }

    @Override // z0.InterfaceC1825j0
    public final boolean y(int i5, int i6, int i7, int i8) {
        this.f17303b = i5;
        this.f17304c = i6;
        this.f17305d = i7;
        this.f17306e = i8;
        return this.f17302a.setLeftTopRightBottom(i5, i6, i7, i8);
    }

    @Override // z0.InterfaceC1825j0
    public final void z(int i5) {
        if (Build.VERSION.SDK_INT >= 28) {
            G0.f17366a.c(this.f17302a, i5);
        }
    }
}
