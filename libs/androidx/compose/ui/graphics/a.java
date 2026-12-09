package androidx.compose.ui.graphics;

import B3.c;
import Z.o;
import g0.B;
import g0.L;
import g0.S;
import g0.X;

/* loaded from: classes.dex */
public abstract class a {
    public static final o a(o oVar, c cVar) {
        return oVar.i(new BlockGraphicsLayerElement(cVar));
    }

    public static o b(o oVar, float f5, float f6, float f7, S s5, boolean z4, int i5) {
        float f8 = (i5 & 4) != 0 ? 1.0f : f5;
        float f9 = (i5 & 32) != 0 ? 0.0f : f6;
        float f10 = (i5 & 256) != 0 ? 0.0f : f7;
        long j5 = X.f9651b;
        S s6 = (i5 & 2048) != 0 ? L.f9599a : s5;
        boolean z5 = (i5 & 4096) != 0 ? false : z4;
        long j6 = B.f9583a;
        return oVar.i(new GraphicsLayerElement(1.0f, 1.0f, f8, 0.0f, 0.0f, f9, 0.0f, 0.0f, f10, 8.0f, j5, s6, z5, null, j6, j6, 0));
    }
}
