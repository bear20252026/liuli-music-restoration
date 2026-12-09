package N0;

import H0.G;
import android.view.inputmethod.CursorAnchorInfo;
import f0.C0700d;

/* renamed from: N0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0392c {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, G g5, C0700d c0700d) {
        if (!c0700d.f()) {
            int c5 = g5.f2837b.c(c0700d.f9518b);
            float f5 = c0700d.f9520d;
            H0.n nVar = g5.f2837b;
            int c6 = nVar.c(f5);
            if (c5 <= c6) {
                while (true) {
                    builder.addVisibleLineBounds(g5.f(c5), nVar.d(c5), g5.g(c5), nVar.b(c5));
                    if (c5 == c6) {
                        break;
                    }
                    c5++;
                }
            }
        }
        return builder;
    }
}
