package q;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;
import f0.C0699c;
import f0.C0702f;
import g0.AbstractC0727d;
import g0.C0726c;
import h1.C0792h;
import i0.C0809b;
import j0.AbstractC0843f;
import j0.C0839b;
import z0.AbstractC1798K;

/* renamed from: q.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1320D extends AbstractC1798K implements d0.f {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f13664f = 1;

    /* renamed from: g, reason: collision with root package name */
    public final C1344m f13665g;

    /* renamed from: h, reason: collision with root package name */
    public final C1321E f13666h;

    /* renamed from: i, reason: collision with root package name */
    public Object f13667i;

    public C1320D(C1344m c1344m, C1321E c1321e) {
        this.f13665g = c1344m;
        this.f13666h = c1321e;
    }

    public static boolean A(float f5, EdgeEffect edgeEffect, Canvas canvas) {
        if (f5 == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int save = canvas.save();
        canvas.rotate(f5);
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    public static boolean B(float f5, long j5, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        canvas.rotate(f5);
        canvas.translate(C0699c.d(j5), C0699c.e(j5));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    public RenderNode C() {
        RenderNode renderNode = (RenderNode) this.f13667i;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode e5 = AbstractC0843f.e();
        this.f13667i = e5;
        return e5;
    }

    @Override // d0.f
    public final void g(y0.F f5) {
        RecordingCanvas beginRecording;
        float f6;
        boolean z4;
        float f7;
        float f8;
        switch (this.f13664f) {
            case 0:
                long d5 = f5.f16988n.d();
                C1344m c1344m = this.f13665g;
                c1344m.l(d5);
                C0809b c0809b = f5.f16988n;
                if (C0702f.e(c0809b.d())) {
                    f5.b();
                    return;
                }
                f5.b();
                c1344m.f13826p.getValue();
                Canvas a5 = AbstractC0727d.a(c0809b.f9974o.I());
                C1321E c1321e = this.f13666h;
                boolean f9 = C1321E.f(c1321e.f13675f);
                s0 s0Var = (s0) this.f13667i;
                boolean B4 = f9 ? B(270.0f, e3.d.r(-C0702f.b(f5.f16988n.d()), f5.B(s0Var.f13892b.b(f5.getLayoutDirection()))), c1321e.c(), a5) : false;
                if (C1321E.f(c1321e.f13673d)) {
                    B4 = B(0.0f, e3.d.r(0.0f, f5.B(s0Var.f13892b.d())), c1321e.e(), a5) || B4;
                }
                if (C1321E.f(c1321e.f13676g)) {
                    B4 = B(90.0f, e3.d.r(0.0f, f5.B(s0Var.f13892b.c(f5.getLayoutDirection())) + (-((float) E3.a.g0(C0702f.d(f5.f16988n.d()))))), c1321e.d(), a5) || B4;
                }
                if (C1321E.f(c1321e.f13674e)) {
                    EdgeEffect b5 = c1321e.b();
                    float B5 = f5.B(s0Var.f13892b.a());
                    C0809b c0809b2 = f5.f16988n;
                    B4 = B(180.0f, e3.d.r(-C0702f.d(c0809b2.d()), (-C0702f.b(c0809b2.d())) + B5), b5, a5) || B4;
                }
                if (B4) {
                    c1344m.g();
                    return;
                }
                return;
            default:
                long d6 = f5.f16988n.d();
                C1344m c1344m2 = this.f13665g;
                c1344m2.l(d6);
                C0809b c0809b3 = f5.f16988n;
                if (C0702f.e(c0809b3.d())) {
                    f5.b();
                    return;
                }
                c1344m2.f13826p.getValue();
                float B6 = f5.B(AbstractC1356z.f13929a);
                Canvas a6 = AbstractC0727d.a(c0809b3.f9974o.I());
                C1321E c1321e2 = this.f13666h;
                boolean z5 = C1321E.f(c1321e2.f13673d) || C1321E.g(c1321e2.f13677h) || C1321E.f(c1321e2.f13674e) || C1321E.g(c1321e2.f13678i);
                boolean z6 = C1321E.f(c1321e2.f13675f) || C1321E.g(c1321e2.f13679j) || C1321E.f(c1321e2.f13676g) || C1321E.g(c1321e2.f13680k);
                if (z5 && z6) {
                    C().setPosition(0, 0, a6.getWidth(), a6.getHeight());
                } else if (z5) {
                    C().setPosition(0, 0, (E3.a.g0(B6) * 2) + a6.getWidth(), a6.getHeight());
                } else {
                    if (!z6) {
                        f5.b();
                        return;
                    }
                    C().setPosition(0, 0, a6.getWidth(), (E3.a.g0(B6) * 2) + a6.getHeight());
                }
                beginRecording = C().beginRecording();
                if (C1321E.g(c1321e2.f13679j)) {
                    EdgeEffect edgeEffect = c1321e2.f13679j;
                    if (edgeEffect == null) {
                        edgeEffect = c1321e2.a();
                        c1321e2.f13679j = edgeEffect;
                    }
                    A(90.0f, edgeEffect, beginRecording);
                    edgeEffect.finish();
                }
                boolean f10 = C1321E.f(c1321e2.f13675f);
                C1345n c1345n = C1345n.f13842a;
                if (f10) {
                    EdgeEffect c5 = c1321e2.c();
                    z4 = A(270.0f, c5, beginRecording);
                    if (C1321E.g(c1321e2.f13675f)) {
                        float e5 = C0699c.e(c1344m2.d());
                        EdgeEffect edgeEffect2 = c1321e2.f13679j;
                        if (edgeEffect2 == null) {
                            edgeEffect2 = c1321e2.a();
                            c1321e2.f13679j = edgeEffect2;
                        }
                        int i5 = Build.VERSION.SDK_INT;
                        if (i5 >= 31) {
                            f8 = c1345n.b(c5);
                            f6 = B6;
                        } else {
                            f6 = B6;
                            f8 = 0.0f;
                        }
                        float f11 = 1 - e5;
                        if (i5 >= 31) {
                            c1345n.c(edgeEffect2, f8, f11);
                        } else {
                            edgeEffect2.onPull(f8, f11);
                        }
                    } else {
                        f6 = B6;
                    }
                } else {
                    f6 = B6;
                    z4 = false;
                }
                if (C1321E.g(c1321e2.f13677h)) {
                    EdgeEffect edgeEffect3 = c1321e2.f13677h;
                    if (edgeEffect3 == null) {
                        edgeEffect3 = c1321e2.a();
                        c1321e2.f13677h = edgeEffect3;
                    }
                    A(180.0f, edgeEffect3, beginRecording);
                    edgeEffect3.finish();
                }
                if (C1321E.f(c1321e2.f13673d)) {
                    EdgeEffect e6 = c1321e2.e();
                    boolean z7 = A(0.0f, e6, beginRecording) || z4;
                    if (C1321E.g(c1321e2.f13673d)) {
                        float d7 = C0699c.d(c1344m2.d());
                        EdgeEffect edgeEffect4 = c1321e2.f13677h;
                        if (edgeEffect4 == null) {
                            edgeEffect4 = c1321e2.a();
                            c1321e2.f13677h = edgeEffect4;
                        }
                        int i6 = Build.VERSION.SDK_INT;
                        float b6 = i6 >= 31 ? c1345n.b(e6) : 0.0f;
                        if (i6 >= 31) {
                            c1345n.c(edgeEffect4, b6, d7);
                        } else {
                            edgeEffect4.onPull(b6, d7);
                        }
                    }
                    z4 = z7;
                }
                if (C1321E.g(c1321e2.f13680k)) {
                    EdgeEffect edgeEffect5 = c1321e2.f13680k;
                    if (edgeEffect5 == null) {
                        edgeEffect5 = c1321e2.a();
                        c1321e2.f13680k = edgeEffect5;
                    }
                    A(270.0f, edgeEffect5, beginRecording);
                    edgeEffect5.finish();
                }
                if (C1321E.f(c1321e2.f13676g)) {
                    EdgeEffect d8 = c1321e2.d();
                    boolean z8 = A(90.0f, d8, beginRecording) || z4;
                    if (C1321E.g(c1321e2.f13676g)) {
                        float e7 = C0699c.e(c1344m2.d());
                        EdgeEffect edgeEffect6 = c1321e2.f13680k;
                        if (edgeEffect6 == null) {
                            edgeEffect6 = c1321e2.a();
                            c1321e2.f13680k = edgeEffect6;
                        }
                        int i7 = Build.VERSION.SDK_INT;
                        float b7 = i7 >= 31 ? c1345n.b(d8) : 0.0f;
                        if (i7 >= 31) {
                            c1345n.c(edgeEffect6, b7, e7);
                        } else {
                            edgeEffect6.onPull(b7, e7);
                        }
                    }
                    z4 = z8;
                }
                if (C1321E.g(c1321e2.f13678i)) {
                    EdgeEffect edgeEffect7 = c1321e2.f13678i;
                    if (edgeEffect7 == null) {
                        edgeEffect7 = c1321e2.a();
                        c1321e2.f13678i = edgeEffect7;
                    }
                    f7 = 0.0f;
                    A(0.0f, edgeEffect7, beginRecording);
                    edgeEffect7.finish();
                } else {
                    f7 = 0.0f;
                }
                if (C1321E.f(c1321e2.f13674e)) {
                    EdgeEffect b8 = c1321e2.b();
                    boolean z9 = A(180.0f, b8, beginRecording) || z4;
                    if (C1321E.g(c1321e2.f13674e)) {
                        float d9 = C0699c.d(c1344m2.d());
                        EdgeEffect edgeEffect8 = c1321e2.f13678i;
                        if (edgeEffect8 == null) {
                            edgeEffect8 = c1321e2.a();
                            c1321e2.f13678i = edgeEffect8;
                        }
                        int i8 = Build.VERSION.SDK_INT;
                        float b9 = i8 >= 31 ? c1345n.b(b8) : f7;
                        float f12 = 1 - d9;
                        if (i8 >= 31) {
                            c1345n.c(edgeEffect8, b9, f12);
                        } else {
                            edgeEffect8.onPull(b9, f12);
                        }
                    }
                    z4 = z9;
                }
                if (z4) {
                    c1344m2.g();
                }
                float f13 = z6 ? f7 : f6;
                if (!z5) {
                    f7 = f6;
                }
                T0.k layoutDirection = f5.getLayoutDirection();
                C0726c c0726c = new C0726c();
                c0726c.f9656a = beginRecording;
                long d10 = c0809b3.d();
                T0.b M4 = f5.f16988n.f9974o.M();
                C0809b c0809b4 = f5.f16988n;
                T0.k O4 = c0809b4.f9974o.O();
                g0.r I = c0809b4.f9974o.I();
                long P4 = c0809b4.f9974o.P();
                B2.C c6 = c0809b4.f9974o;
                C0839b c0839b = (C0839b) c6.f451p;
                c6.X(f5);
                c6.Z(layoutDirection);
                c6.W(c0726c);
                c6.b0(d10);
                c6.f451p = null;
                c0726c.n();
                try {
                    ((C0792h) f5.f16988n.f9974o.f450o).y(f13, f7);
                    try {
                        f5.b();
                        float f14 = -f13;
                        float f15 = -f7;
                        ((C0792h) f5.f16988n.f9974o.f450o).y(f14, f15);
                        c0726c.m();
                        B2.C c7 = c0809b4.f9974o;
                        c7.X(M4);
                        c7.Z(O4);
                        c7.W(I);
                        c7.b0(P4);
                        c7.f451p = c0839b;
                        C().endRecording();
                        int save = a6.save();
                        a6.translate(f14, f15);
                        a6.drawRenderNode(C());
                        a6.restoreToCount(save);
                        return;
                    } catch (Throwable th) {
                        ((C0792h) f5.f16988n.f9974o.f450o).y(-f13, -f7);
                        throw th;
                    }
                } catch (Throwable th2) {
                    c0726c.m();
                    B2.C c8 = c0809b4.f9974o;
                    c8.X(M4);
                    c8.Z(O4);
                    c8.W(I);
                    c8.b0(P4);
                    c8.f451p = c0839b;
                    throw th2;
                }
        }
    }

    public C1320D(C1344m c1344m, C1321E c1321e, s0 s0Var) {
        this.f13665g = c1344m;
        this.f13666h = c1321e;
        this.f13667i = s0Var;
    }
}
