package P0;

import H0.C0208i;
import H0.J;
import H0.n;
import H0.q;
import H0.v;
import H0.x;
import android.text.TextPaint;
import g0.AbstractC0739p;
import g0.Q;
import g0.r;
import i0.AbstractC0812e;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final l f6410a = new l(false);

    public static final boolean a(J j5) {
        v vVar;
        x xVar = j5.f2852c;
        C0208i c0208i = (xVar == null || (vVar = xVar.f2937b) == null) ? null : new C0208i(vVar.f2934b);
        boolean z4 = false;
        if (c0208i != null && c0208i.f2886a == 1) {
            z4 = true;
        }
        return !z4;
    }

    public static final void b(n nVar, r rVar, AbstractC0739p abstractC0739p, float f5, Q q5, S0.j jVar, AbstractC0812e abstractC0812e, int i5) {
        ArrayList arrayList = nVar.f2903h;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            q qVar = (q) arrayList.get(i6);
            qVar.f2911a.g(rVar, abstractC0739p, f5, q5, jVar, abstractC0812e, i5);
            rVar.j(0.0f, qVar.f2911a.b());
        }
    }

    public static final void c(TextPaint textPaint, float f5) {
        if (Float.isNaN(f5)) {
            return;
        }
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 > 1.0f) {
            f5 = 1.0f;
        }
        textPaint.setAlpha(Math.round(f5 * 255));
    }
}
