package j0;

import B2.C;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import f0.C0699c;
import g0.AbstractC0727d;
import g0.C0726c;
import g0.C0741s;
import g0.C0743u;
import g0.L;
import g0.M;
import g0.r;
import h1.N;
import i0.C0809b;

/* renamed from: j0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0844g implements InterfaceC0841d {

    /* renamed from: b, reason: collision with root package name */
    public final C0741s f10275b;

    /* renamed from: c, reason: collision with root package name */
    public final C0809b f10276c;

    /* renamed from: d, reason: collision with root package name */
    public final RenderNode f10277d;

    /* renamed from: e, reason: collision with root package name */
    public long f10278e;

    /* renamed from: f, reason: collision with root package name */
    public Matrix f10279f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f10280g;

    /* renamed from: h, reason: collision with root package name */
    public float f10281h;

    /* renamed from: i, reason: collision with root package name */
    public final int f10282i;

    /* renamed from: j, reason: collision with root package name */
    public float f10283j;

    /* renamed from: k, reason: collision with root package name */
    public float f10284k;

    /* renamed from: l, reason: collision with root package name */
    public float f10285l;

    /* renamed from: m, reason: collision with root package name */
    public float f10286m;

    /* renamed from: n, reason: collision with root package name */
    public float f10287n;

    /* renamed from: o, reason: collision with root package name */
    public long f10288o;

    /* renamed from: p, reason: collision with root package name */
    public long f10289p;

    /* renamed from: q, reason: collision with root package name */
    public float f10290q;

    /* renamed from: r, reason: collision with root package name */
    public float f10291r;

    /* renamed from: s, reason: collision with root package name */
    public float f10292s;

    /* renamed from: t, reason: collision with root package name */
    public float f10293t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f10294u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f10295v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f10296w;

    /* renamed from: x, reason: collision with root package name */
    public M f10297x;

    /* renamed from: y, reason: collision with root package name */
    public int f10298y;

    public C0844g() {
        C0741s c0741s = new C0741s();
        C0809b c0809b = new C0809b();
        this.f10275b = c0741s;
        this.f10276c = c0809b;
        RenderNode b5 = N.b();
        this.f10277d = b5;
        this.f10278e = 0L;
        b5.setClipToBounds(false);
        l(b5, 0);
        this.f10281h = 1.0f;
        this.f10282i = 3;
        this.f10283j = 1.0f;
        this.f10284k = 1.0f;
        long j5 = C0743u.f9682b;
        this.f10288o = j5;
        this.f10289p = j5;
        this.f10293t = 8.0f;
        this.f10298y = 0;
    }

    public static void l(RenderNode renderNode, int i5) {
        if (e4.l.z(i5, 1)) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (e4.l.z(i5, 2)) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // j0.InterfaceC0841d
    public final int A() {
        return this.f10298y;
    }

    @Override // j0.InterfaceC0841d
    public final float B() {
        return this.f10290q;
    }

    @Override // j0.InterfaceC0841d
    public final void C(int i5) {
        this.f10298y = i5;
        if (e4.l.z(i5, 1) || (!L.p(this.f10282i, 3)) || this.f10297x != null) {
            l(this.f10277d, 1);
        } else {
            l(this.f10277d, this.f10298y);
        }
    }

    @Override // j0.InterfaceC0841d
    public final void D(long j5) {
        this.f10289p = j5;
        this.f10277d.setSpotShadowColor(L.G(j5));
    }

    @Override // j0.InterfaceC0841d
    public final Matrix E() {
        Matrix matrix = this.f10279f;
        if (matrix == null) {
            matrix = new Matrix();
            this.f10279f = matrix;
        }
        this.f10277d.getMatrix(matrix);
        return matrix;
    }

    @Override // j0.InterfaceC0841d
    public final void F(int i5, int i6, long j5) {
        this.f10277d.setPosition(i5, i6, ((int) (j5 >> 32)) + i5, ((int) (4294967295L & j5)) + i6);
        this.f10278e = q0.c.U(j5);
    }

    @Override // j0.InterfaceC0841d
    public final float G() {
        return this.f10291r;
    }

    @Override // j0.InterfaceC0841d
    public final float H() {
        return this.f10287n;
    }

    @Override // j0.InterfaceC0841d
    public final float I() {
        return this.f10284k;
    }

    @Override // j0.InterfaceC0841d
    public final float J() {
        return this.f10292s;
    }

    @Override // j0.InterfaceC0841d
    public final int K() {
        return this.f10282i;
    }

    @Override // j0.InterfaceC0841d
    public final void L(r rVar) {
        AbstractC0727d.a(rVar).drawRenderNode(this.f10277d);
    }

    @Override // j0.InterfaceC0841d
    public final void M(long j5) {
        if (e3.d.Q(j5)) {
            this.f10277d.resetPivot();
        } else {
            this.f10277d.setPivotX(C0699c.d(j5));
            this.f10277d.setPivotY(C0699c.e(j5));
        }
    }

    @Override // j0.InterfaceC0841d
    public final long N() {
        return this.f10288o;
    }

    @Override // j0.InterfaceC0841d
    public final float a() {
        return this.f10281h;
    }

    @Override // j0.InterfaceC0841d
    public final void b(float f5) {
        this.f10291r = f5;
        this.f10277d.setRotationY(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void c(float f5) {
        this.f10281h = f5;
        this.f10277d.setAlpha(f5);
    }

    public final void d() {
        boolean z4 = this.f10294u;
        boolean z5 = false;
        boolean z6 = z4 && !this.f10280g;
        if (z4 && this.f10280g) {
            z5 = true;
        }
        if (z6 != this.f10295v) {
            this.f10295v = z6;
            this.f10277d.setClipToBounds(z6);
        }
        if (z5 != this.f10296w) {
            this.f10296w = z5;
            this.f10277d.setClipToOutline(z5);
        }
    }

    @Override // j0.InterfaceC0841d
    public final void e(float f5) {
        this.f10292s = f5;
        this.f10277d.setRotationZ(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void f(float f5) {
        this.f10286m = f5;
        this.f10277d.setTranslationY(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void g(float f5) {
        this.f10283j = f5;
        this.f10277d.setScaleX(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void h() {
        this.f10277d.discardDisplayList();
    }

    @Override // j0.InterfaceC0841d
    public final void i(float f5) {
        this.f10285l = f5;
        this.f10277d.setTranslationX(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void j(float f5) {
        this.f10284k = f5;
        this.f10277d.setScaleY(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void k(M m2) {
        this.f10297x = m2;
        if (Build.VERSION.SDK_INT >= 31) {
            n.f10330a.a(this.f10277d, m2);
        }
    }

    @Override // j0.InterfaceC0841d
    public final void m(float f5) {
        this.f10293t = f5;
        this.f10277d.setCameraDistance(f5);
    }

    @Override // j0.InterfaceC0841d
    public final boolean n() {
        boolean hasDisplayList;
        hasDisplayList = this.f10277d.hasDisplayList();
        return hasDisplayList;
    }

    @Override // j0.InterfaceC0841d
    public final void o(float f5) {
        this.f10290q = f5;
        this.f10277d.setRotationX(f5);
    }

    @Override // j0.InterfaceC0841d
    public final float p() {
        return this.f10283j;
    }

    @Override // j0.InterfaceC0841d
    public final void q(float f5) {
        this.f10287n = f5;
        this.f10277d.setElevation(f5);
    }

    @Override // j0.InterfaceC0841d
    public final float r() {
        return this.f10286m;
    }

    @Override // j0.InterfaceC0841d
    public final M s() {
        return this.f10297x;
    }

    @Override // j0.InterfaceC0841d
    public final long t() {
        return this.f10289p;
    }

    @Override // j0.InterfaceC0841d
    public final void u(long j5) {
        this.f10288o = j5;
        this.f10277d.setAmbientShadowColor(L.G(j5));
    }

    @Override // j0.InterfaceC0841d
    public final void v(Outline outline, long j5) {
        this.f10277d.setOutline(outline);
        this.f10280g = outline != null;
        d();
    }

    @Override // j0.InterfaceC0841d
    public final float w() {
        return this.f10293t;
    }

    @Override // j0.InterfaceC0841d
    public final void x(T0.b bVar, T0.k kVar, C0839b c0839b, B3.c cVar) {
        RecordingCanvas beginRecording;
        C0809b c0809b = this.f10276c;
        beginRecording = this.f10277d.beginRecording();
        try {
            C0741s c0741s = this.f10275b;
            C0726c c0726c = c0741s.f9680a;
            Canvas canvas = c0726c.f9656a;
            c0726c.f9656a = beginRecording;
            C c5 = c0809b.f9974o;
            c5.X(bVar);
            c5.Z(kVar);
            c5.f451p = c0839b;
            c5.b0(this.f10278e);
            c5.W(c0726c);
            cVar.invoke(c0809b);
            c0741s.f9680a.f9656a = canvas;
        } finally {
            this.f10277d.endRecording();
        }
    }

    @Override // j0.InterfaceC0841d
    public final float y() {
        return this.f10285l;
    }

    @Override // j0.InterfaceC0841d
    public final void z(boolean z4) {
        this.f10294u = z4;
        d();
    }
}
