package z0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import g0.C0726c;
import g0.C0741s;
import j0.AbstractC0843f;
import s.C1399D;

/* loaded from: classes.dex */
public final class C0 implements InterfaceC1825j0 {

    /* renamed from: a, reason: collision with root package name */
    public final RenderNode f17312a = AbstractC0843f.y();

    @Override // z0.InterfaceC1825j0
    public final void A(float f5) {
        this.f17312a.setPivotY(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void B(float f5) {
        this.f17312a.setElevation(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final int C() {
        int right;
        right = this.f17312a.getRight();
        return right;
    }

    @Override // z0.InterfaceC1825j0
    public final boolean D() {
        boolean clipToOutline;
        clipToOutline = this.f17312a.getClipToOutline();
        return clipToOutline;
    }

    @Override // z0.InterfaceC1825j0
    public final void E(int i5) {
        this.f17312a.offsetTopAndBottom(i5);
    }

    @Override // z0.InterfaceC1825j0
    public final void F(boolean z4) {
        this.f17312a.setClipToOutline(z4);
    }

    @Override // z0.InterfaceC1825j0
    public final void G(int i5) {
        RenderNode renderNode = this.f17312a;
        if (g0.L.q(i5, 1)) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (g0.L.q(i5, 2)) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // z0.InterfaceC1825j0
    public final void H(Outline outline) {
        this.f17312a.setOutline(outline);
    }

    @Override // z0.InterfaceC1825j0
    public final void I(int i5) {
        this.f17312a.setSpotShadowColor(i5);
    }

    @Override // z0.InterfaceC1825j0
    public final boolean J() {
        boolean hasOverlappingRendering;
        hasOverlappingRendering = this.f17312a.setHasOverlappingRendering(true);
        return hasOverlappingRendering;
    }

    @Override // z0.InterfaceC1825j0
    public final void K(Matrix matrix) {
        this.f17312a.getMatrix(matrix);
    }

    @Override // z0.InterfaceC1825j0
    public final float L() {
        float elevation;
        elevation = this.f17312a.getElevation();
        return elevation;
    }

    @Override // z0.InterfaceC1825j0
    public final float a() {
        float alpha;
        alpha = this.f17312a.getAlpha();
        return alpha;
    }

    @Override // z0.InterfaceC1825j0
    public final void b(float f5) {
        this.f17312a.setRotationY(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void c(float f5) {
        this.f17312a.setAlpha(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final int d() {
        int height;
        height = this.f17312a.getHeight();
        return height;
    }

    @Override // z0.InterfaceC1825j0
    public final void e(float f5) {
        this.f17312a.setRotationZ(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void f(float f5) {
        this.f17312a.setTranslationY(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void g(float f5) {
        this.f17312a.setScaleX(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void h() {
        this.f17312a.discardDisplayList();
    }

    @Override // z0.InterfaceC1825j0
    public final void i(float f5) {
        this.f17312a.setTranslationX(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void j(float f5) {
        this.f17312a.setScaleY(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void k(g0.M m2) {
        if (Build.VERSION.SDK_INT >= 31) {
            D0.f17348a.a(this.f17312a, m2);
        }
    }

    @Override // z0.InterfaceC1825j0
    public final int l() {
        int width;
        width = this.f17312a.getWidth();
        return width;
    }

    @Override // z0.InterfaceC1825j0
    public final void m(float f5) {
        this.f17312a.setCameraDistance(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final boolean n() {
        boolean hasDisplayList;
        hasDisplayList = this.f17312a.hasDisplayList();
        return hasDisplayList;
    }

    @Override // z0.InterfaceC1825j0
    public final void o(float f5) {
        this.f17312a.setRotationX(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void p(int i5) {
        this.f17312a.offsetLeftAndRight(i5);
    }

    @Override // z0.InterfaceC1825j0
    public final int q() {
        int bottom;
        bottom = this.f17312a.getBottom();
        return bottom;
    }

    @Override // z0.InterfaceC1825j0
    public final void r(C0741s c0741s, g0.J j5, C1399D c1399d) {
        RecordingCanvas beginRecording;
        beginRecording = this.f17312a.beginRecording();
        C0726c c0726c = c0741s.f9680a;
        Canvas canvas = c0726c.f9656a;
        c0726c.f9656a = beginRecording;
        if (j5 != null) {
            c0726c.n();
            c0726c.h(j5, 1);
        }
        c1399d.invoke(c0726c);
        if (j5 != null) {
            c0726c.m();
        }
        c0741s.f9680a.f9656a = canvas;
        this.f17312a.endRecording();
    }

    @Override // z0.InterfaceC1825j0
    public final boolean s() {
        boolean clipToBounds;
        clipToBounds = this.f17312a.getClipToBounds();
        return clipToBounds;
    }

    @Override // z0.InterfaceC1825j0
    public final void t(Canvas canvas) {
        canvas.drawRenderNode(this.f17312a);
    }

    @Override // z0.InterfaceC1825j0
    public final int u() {
        int top;
        top = this.f17312a.getTop();
        return top;
    }

    @Override // z0.InterfaceC1825j0
    public final int v() {
        int left;
        left = this.f17312a.getLeft();
        return left;
    }

    @Override // z0.InterfaceC1825j0
    public final void w(float f5) {
        this.f17312a.setPivotX(f5);
    }

    @Override // z0.InterfaceC1825j0
    public final void x(boolean z4) {
        this.f17312a.setClipToBounds(z4);
    }

    @Override // z0.InterfaceC1825j0
    public final boolean y(int i5, int i6, int i7, int i8) {
        boolean position;
        position = this.f17312a.setPosition(i5, i6, i7, i8);
        return position;
    }

    @Override // z0.InterfaceC1825j0
    public final void z(int i5) {
        this.f17312a.setAmbientShadowColor(i5);
    }
}
