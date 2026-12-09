package androidx.compose.foundation.layout;

import C.C0093p0;
import C3.l;
import Z.e;
import Z.f;
import Z.g;
import Z.o;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a */
    public static final FillElement f8353a = new FillElement(1.0f, 2);

    /* renamed from: b */
    public static final FillElement f8354b = new FillElement(1.0f, 1);

    /* renamed from: c */
    public static final FillElement f8355c = new FillElement(1.0f, 3);

    /* renamed from: d */
    public static final WrapContentElement f8356d;

    /* renamed from: e */
    public static final WrapContentElement f8357e;

    /* renamed from: f */
    public static final WrapContentElement f8358f;

    /* renamed from: g */
    public static final WrapContentElement f8359g;

    /* renamed from: h */
    public static final WrapContentElement f8360h;

    /* renamed from: i */
    public static final WrapContentElement f8361i;

    static {
        e eVar = Z.b.f7905A;
        f8356d = new WrapContentElement(2, false, new C0093p0(13, eVar), eVar);
        e eVar2 = Z.b.f7920z;
        f8357e = new WrapContentElement(2, false, new C0093p0(13, eVar2), eVar2);
        f fVar = Z.b.f7918x;
        f8358f = new WrapContentElement(1, false, new C0093p0(11, fVar), fVar);
        f fVar2 = Z.b.f7917w;
        f8359g = new WrapContentElement(1, false, new C0093p0(11, fVar2), fVar2);
        g gVar = Z.b.f7912r;
        f8360h = new WrapContentElement(3, false, new C0093p0(12, gVar), gVar);
        g gVar2 = Z.b.f7908n;
        f8361i = new WrapContentElement(3, false, new C0093p0(12, gVar2), gVar2);
    }

    public static final o a(o oVar, float f5, float f6) {
        return oVar.i(new UnspecifiedConstraintsElement(f5, f6));
    }

    public static o b(o oVar) {
        return oVar.i(f8354b);
    }

    public static o c(o oVar) {
        return oVar.i(f8355c);
    }

    public static final o d(o oVar, float f5) {
        return oVar.i(f5 == 1.0f ? f8353a : new FillElement(f5, 2));
    }

    public static /* synthetic */ o e(o oVar) {
        return d(oVar, 1.0f);
    }

    public static final o f(o oVar, float f5) {
        return oVar.i(new SizeElement(0.0f, f5, 0.0f, f5, 5));
    }

    public static final o g(o oVar, float f5, float f6) {
        return oVar.i(new SizeElement(0.0f, f5, 0.0f, f6, 5));
    }

    public static /* synthetic */ o h(o oVar, float f5, float f6, int i5) {
        if ((i5 & 1) != 0) {
            f5 = Float.NaN;
        }
        if ((i5 & 2) != 0) {
            f6 = Float.NaN;
        }
        return g(oVar, f5, f6);
    }

    public static final o i(o oVar, float f5, float f6) {
        return oVar.i(new SizeElement(f5, f6, f5, f6, false));
    }

    public static o j(o oVar, float f5, float f6, float f7, float f8, int i5) {
        return oVar.i(new SizeElement(f5, (i5 & 2) != 0 ? Float.NaN : f6, (i5 & 4) != 0 ? Float.NaN : f7, (i5 & 8) != 0 ? Float.NaN : f8, false));
    }

    public static final o k(o oVar, float f5) {
        return oVar.i(new SizeElement(f5, f5, f5, f5, true));
    }

    public static final o l(o oVar, float f5, float f6) {
        return oVar.i(new SizeElement(f5, f6, f5, f6, true));
    }

    public static final o m(o oVar, float f5, float f6, float f7, float f8) {
        return oVar.i(new SizeElement(f5, f6, f7, f8, true));
    }

    public static final o n(o oVar, float f5) {
        return oVar.i(new SizeElement(f5, 0.0f, f5, 0.0f, 10));
    }

    public static o o(o oVar, float f5) {
        return oVar.i(new SizeElement(Float.NaN, 0.0f, f5, 0.0f, 10));
    }

    public static o p(o oVar) {
        f fVar = Z.b.f7918x;
        return oVar.i(l.a(fVar, fVar) ? f8358f : l.a(fVar, Z.b.f7917w) ? f8359g : new WrapContentElement(1, false, new C0093p0(11, fVar), fVar));
    }

    public static o q(o oVar) {
        g gVar = Z.b.f7912r;
        return oVar.i(gVar.equals(gVar) ? f8360h : gVar.equals(Z.b.f7908n) ? f8361i : new WrapContentElement(3, false, new C0093p0(12, gVar), gVar));
    }

    public static o r(o oVar) {
        e eVar = Z.b.f7905A;
        return oVar.i(l.a(eVar, eVar) ? f8356d : l.a(eVar, Z.b.f7920z) ? f8357e : new WrapContentElement(2, false, new C0093p0(13, eVar), eVar));
    }
}
