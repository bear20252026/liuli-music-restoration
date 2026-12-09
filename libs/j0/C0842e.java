package j0;

import B2.C;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import android.view.View;
import f0.C0699c;
import g0.AbstractC0727d;
import g0.C0726c;
import g0.C0741s;
import g0.C0743u;
import g0.L;
import g0.M;
import g0.r;
import i0.C0809b;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: j0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0842e implements InterfaceC0841d {

    /* renamed from: B, reason: collision with root package name */
    public static final AtomicBoolean f10248B = new AtomicBoolean(true);

    /* renamed from: A, reason: collision with root package name */
    public M f10249A;

    /* renamed from: b, reason: collision with root package name */
    public final C0741s f10250b;

    /* renamed from: c, reason: collision with root package name */
    public final C0809b f10251c;

    /* renamed from: d, reason: collision with root package name */
    public final RenderNode f10252d;

    /* renamed from: e, reason: collision with root package name */
    public long f10253e;

    /* renamed from: f, reason: collision with root package name */
    public Matrix f10254f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f10255g;

    /* renamed from: h, reason: collision with root package name */
    public long f10256h;

    /* renamed from: i, reason: collision with root package name */
    public int f10257i;

    /* renamed from: j, reason: collision with root package name */
    public final int f10258j;

    /* renamed from: k, reason: collision with root package name */
    public float f10259k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f10260l;

    /* renamed from: m, reason: collision with root package name */
    public float f10261m;

    /* renamed from: n, reason: collision with root package name */
    public float f10262n;

    /* renamed from: o, reason: collision with root package name */
    public float f10263o;

    /* renamed from: p, reason: collision with root package name */
    public float f10264p;

    /* renamed from: q, reason: collision with root package name */
    public float f10265q;

    /* renamed from: r, reason: collision with root package name */
    public long f10266r;

    /* renamed from: s, reason: collision with root package name */
    public long f10267s;

    /* renamed from: t, reason: collision with root package name */
    public float f10268t;

    /* renamed from: u, reason: collision with root package name */
    public float f10269u;

    /* renamed from: v, reason: collision with root package name */
    public float f10270v;

    /* renamed from: w, reason: collision with root package name */
    public float f10271w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f10272x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f10273y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f10274z;

    public C0842e(View view, C0741s c0741s, C0809b c0809b) {
        this.f10250b = c0741s;
        this.f10251c = c0809b;
        RenderNode create = RenderNode.create("Compose", view);
        this.f10252d = create;
        this.f10253e = 0L;
        this.f10256h = 0L;
        if (f10248B.getAndSet(false)) {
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
                m mVar = m.f10329a;
                mVar.c(create, mVar.a(create));
                mVar.d(create, mVar.b(create));
            }
            l.f10328a.a(create);
            create.setLayerType(0);
            create.setHasOverlappingRendering(create.hasOverlappingRendering());
        }
        create.setClipToBounds(false);
        l(0);
        this.f10257i = 0;
        this.f10258j = 3;
        this.f10259k = 1.0f;
        this.f10261m = 1.0f;
        this.f10262n = 1.0f;
        int i5 = C0743u.f9688h;
        this.f10266r = L.v();
        this.f10267s = L.v();
        this.f10271w = 8.0f;
    }

    @Override // j0.InterfaceC0841d
    public final int A() {
        return this.f10257i;
    }

    @Override // j0.InterfaceC0841d
    public final float B() {
        return this.f10268t;
    }

    @Override // j0.InterfaceC0841d
    public final void C(int i5) {
        this.f10257i = i5;
        if (e4.l.z(i5, 1) || !L.p(this.f10258j, 3)) {
            l(1);
        } else {
            l(this.f10257i);
        }
    }

    @Override // j0.InterfaceC0841d
    public final void D(long j5) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f10267s = j5;
            m.f10329a.d(this.f10252d, L.G(j5));
        }
    }

    @Override // j0.InterfaceC0841d
    public final Matrix E() {
        Matrix matrix = this.f10254f;
        if (matrix == null) {
            matrix = new Matrix();
            this.f10254f = matrix;
        }
        this.f10252d.getMatrix(matrix);
        return matrix;
    }

    @Override // j0.InterfaceC0841d
    public final void F(int i5, int i6, long j5) {
        this.f10252d.setLeftTopRightBottom(i5, i6, T0.j.c(j5) + i5, T0.j.b(j5) + i6);
        if (T0.j.a(this.f10253e, j5)) {
            return;
        }
        if (this.f10260l) {
            this.f10252d.setPivotX(T0.j.c(j5) / 2.0f);
            this.f10252d.setPivotY(T0.j.b(j5) / 2.0f);
        }
        this.f10253e = j5;
    }

    @Override // j0.InterfaceC0841d
    public final float G() {
        return this.f10269u;
    }

    @Override // j0.InterfaceC0841d
    public final float H() {
        return this.f10265q;
    }

    @Override // j0.InterfaceC0841d
    public final float I() {
        return this.f10262n;
    }

    @Override // j0.InterfaceC0841d
    public final float J() {
        return this.f10270v;
    }

    @Override // j0.InterfaceC0841d
    public final int K() {
        return this.f10258j;
    }

    @Override // j0.InterfaceC0841d
    public final void L(r rVar) {
        DisplayListCanvas a5 = AbstractC0727d.a(rVar);
        C3.l.d(a5, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        a5.drawRenderNode(this.f10252d);
    }

    @Override // j0.InterfaceC0841d
    public final void M(long j5) {
        if (e3.d.Q(j5)) {
            this.f10260l = true;
            this.f10252d.setPivotX(T0.j.c(this.f10253e) / 2.0f);
            this.f10252d.setPivotY(T0.j.b(this.f10253e) / 2.0f);
        } else {
            this.f10260l = false;
            this.f10252d.setPivotX(C0699c.d(j5));
            this.f10252d.setPivotY(C0699c.e(j5));
        }
    }

    @Override // j0.InterfaceC0841d
    public final long N() {
        return this.f10266r;
    }

    @Override // j0.InterfaceC0841d
    public final float a() {
        return this.f10259k;
    }

    @Override // j0.InterfaceC0841d
    public final void b(float f5) {
        this.f10269u = f5;
        this.f10252d.setRotationY(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void c(float f5) {
        this.f10259k = f5;
        this.f10252d.setAlpha(f5);
    }

    public final void d() {
        boolean z4 = this.f10272x;
        boolean z5 = false;
        boolean z6 = z4 && !this.f10255g;
        if (z4 && this.f10255g) {
            z5 = true;
        }
        if (z6 != this.f10273y) {
            this.f10273y = z6;
            this.f10252d.setClipToBounds(z6);
        }
        if (z5 != this.f10274z) {
            this.f10274z = z5;
            this.f10252d.setClipToOutline(z5);
        }
    }

    @Override // j0.InterfaceC0841d
    public final void e(float f5) {
        this.f10270v = f5;
        this.f10252d.setRotation(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void f(float f5) {
        this.f10264p = f5;
        this.f10252d.setTranslationY(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void g(float f5) {
        this.f10261m = f5;
        this.f10252d.setScaleX(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void h() {
        l.f10328a.a(this.f10252d);
    }

    @Override // j0.InterfaceC0841d
    public final void i(float f5) {
        this.f10263o = f5;
        this.f10252d.setTranslationX(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void j(float f5) {
        this.f10262n = f5;
        this.f10252d.setScaleY(f5);
    }

    @Override // j0.InterfaceC0841d
    public final void k(M m2) {
        this.f10249A = m2;
    }

    public final void l(int i5) {
        RenderNode renderNode = this.f10252d;
        if (e4.l.z(i5, 1)) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(true);
        } else if (e4.l.z(i5, 2)) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // j0.InterfaceC0841d
    public final void m(float f5) {
        this.f10271w = f5;
        this.f10252d.setCameraDistance(-f5);
    }

    @Override // j0.InterfaceC0841d
    public final boolean n() {
        return this.f10252d.isValid();
    }

    @Override // j0.InterfaceC0841d
    public final void o(float f5) {
        this.f10268t = f5;
        this.f10252d.setRotationX(f5);
    }

    @Override // j0.InterfaceC0841d
    public final float p() {
        return this.f10261m;
    }

    @Override // j0.InterfaceC0841d
    public final void q(float f5) {
        this.f10265q = f5;
        this.f10252d.setElevation(f5);
    }

    @Override // j0.InterfaceC0841d
    public final float r() {
        return this.f10264p;
    }

    @Override // j0.InterfaceC0841d
    public final M s() {
        return this.f10249A;
    }

    @Override // j0.InterfaceC0841d
    public final long t() {
        return this.f10267s;
    }

    @Override // j0.InterfaceC0841d
    public final void u(long j5) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f10266r = j5;
            m.f10329a.c(this.f10252d, L.G(j5));
        }
    }

    @Override // j0.InterfaceC0841d
    public final void v(Outline outline, long j5) {
        this.f10256h = j5;
        this.f10252d.setOutline(outline);
        this.f10255g = outline != null;
        d();
    }

    @Override // j0.InterfaceC0841d
    public final float w() {
        return this.f10271w;
    }

    @Override // j0.InterfaceC0841d
    public final void x(T0.b bVar, T0.k kVar, C0839b c0839b, B3.c cVar) {
        Canvas start = this.f10252d.start(Math.max(T0.j.c(this.f10253e), T0.j.c(this.f10256h)), Math.max(T0.j.b(this.f10253e), T0.j.b(this.f10256h)));
        try {
            C0741s c0741s = this.f10250b;
            Canvas w4 = c0741s.a().w();
            c0741s.a().x(start);
            C0726c a5 = c0741s.a();
            C0809b c0809b = this.f10251c;
            long U4 = q0.c.U(this.f10253e);
            T0.b M4 = c0809b.H().M();
            T0.k O4 = c0809b.H().O();
            r I = c0809b.H().I();
            long P4 = c0809b.H().P();
            C0839b N4 = c0809b.H().N();
            C H = c0809b.H();
            H.X(bVar);
            H.Z(kVar);
            H.W(a5);
            H.b0(U4);
            H.Y(c0839b);
            a5.n();
            try {
                cVar.invoke(c0809b);
                a5.m();
                C H2 = c0809b.H();
                H2.X(M4);
                H2.Z(O4);
                H2.W(I);
                H2.b0(P4);
                H2.Y(N4);
                c0741s.a().x(w4);
            } catch (Throwable th) {
                a5.m();
                C H4 = c0809b.H();
                H4.X(M4);
                H4.Z(O4);
                H4.W(I);
                H4.b0(P4);
                H4.Y(N4);
                throw th;
            }
        } finally {
            this.f10252d.end(start);
        }
    }

    @Override // j0.InterfaceC0841d
    public final float y() {
        return this.f10263o;
    }

    @Override // j0.InterfaceC0841d
    public final void z(boolean z4) {
        this.f10272x = z4;
        d();
    }
}
