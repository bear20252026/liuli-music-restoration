package androidx.compose.foundation.layout;

import T0.k;
import Z.o;
import v.L;

/* loaded from: classes.dex */
public abstract class a {
    public static L a(float f5, int i5) {
        if ((i5 & 1) != 0) {
            f5 = 0;
        }
        float f6 = 0;
        return new L(f5, f6, f5, f6);
    }

    public static final L b(float f5, float f6, float f7, float f8) {
        return new L(f5, f6, f7, f8);
    }

    public static L c(float f5, float f6, float f7, float f8, int i5) {
        if ((i5 & 1) != 0) {
            f5 = 0;
        }
        if ((i5 & 2) != 0) {
            f6 = 0;
        }
        if ((i5 & 4) != 0) {
            f7 = 0;
        }
        return new L(f5, f6, f7, f8);
    }

    public static o d(o oVar, float f5) {
        return oVar.i(new AspectRatioElement(f5, false));
    }

    public static final float e(L l5, k kVar) {
        return kVar == k.f7205n ? l5.c(kVar) : l5.b(kVar);
    }

    public static final float f(L l5, k kVar) {
        return kVar == k.f7205n ? l5.b(kVar) : l5.c(kVar);
    }

    public static final o g(o oVar, B3.c cVar) {
        return oVar.i(new OffsetPxElement(cVar));
    }

    public static final o h(o oVar, float f5, float f6) {
        return oVar.i(new OffsetElement(f5, f6));
    }

    public static final o i(o oVar, L l5) {
        return oVar.i(new PaddingValuesElement(l5));
    }

    public static final o j(o oVar, float f5) {
        return oVar.i(new PaddingElement(f5, f5, f5, f5));
    }

    public static final o k(o oVar, float f5, float f6) {
        return oVar.i(new PaddingElement(f5, f6, f5, f6));
    }

    public static o l(o oVar, float f5, float f6, int i5) {
        if ((i5 & 1) != 0) {
            f5 = 0;
        }
        if ((i5 & 2) != 0) {
            f6 = 0;
        }
        return k(oVar, f5, f6);
    }

    public static final o m(o oVar, float f5, float f6, float f7, float f8) {
        return oVar.i(new PaddingElement(f5, f6, f7, f8));
    }

    public static o n(o oVar, float f5, float f6, float f7, float f8, int i5) {
        if ((i5 & 1) != 0) {
            f5 = 0;
        }
        if ((i5 & 2) != 0) {
            f6 = 0;
        }
        if ((i5 & 4) != 0) {
            f7 = 0;
        }
        if ((i5 & 8) != 0) {
            f8 = 0;
        }
        return m(oVar, f5, f6, f7, f8);
    }

    public static final o o(o oVar) {
        return oVar.i(new IntrinsicWidthElement());
    }
}
