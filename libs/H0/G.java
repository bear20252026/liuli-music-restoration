package H0;

import android.graphics.RectF;
import android.text.Layout;
import f0.C0699c;
import f0.C0700d;
import f1.AbstractC0703a;
import g0.C0732i;
import java.text.BreakIterator;
import java.util.ArrayList;
import p3.AbstractC1306n;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public final F f2836a;

    /* renamed from: b, reason: collision with root package name */
    public final n f2837b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2838c;

    /* renamed from: d, reason: collision with root package name */
    public final float f2839d;

    /* renamed from: e, reason: collision with root package name */
    public final float f2840e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f2841f;

    public G(F f5, n nVar, long j5) {
        this.f2836a = f5;
        this.f2837b = nVar;
        this.f2838c = j5;
        ArrayList arrayList = nVar.f2903h;
        float f6 = 0.0f;
        this.f2839d = arrayList.isEmpty() ? 0.0f : ((q) arrayList.get(0)).f2911a.f2858d.d(0);
        ArrayList arrayList2 = nVar.f2903h;
        if (!arrayList2.isEmpty()) {
            q qVar = (q) AbstractC1306n.t0(arrayList2);
            f6 = qVar.f2911a.f2858d.d(r3.f3088g - 1) + qVar.f2916f;
        }
        this.f2840e = f6;
        this.f2841f = nVar.f2902g;
    }

    public final S0.h a(int i5) {
        n nVar = this.f2837b;
        nVar.j(i5);
        int length = ((C0205f) nVar.f2896a.f2907o).f2873a.length();
        ArrayList arrayList = nVar.f2903h;
        q qVar = (q) arrayList.get(i5 == length ? AbstractC1307o.V(arrayList) : q0.c.s(i5, arrayList));
        return qVar.f2911a.f2858d.f3087f.isRtlCharAt(qVar.b(i5)) ? S0.h.f7072o : S0.h.f7071n;
    }

    public final C0700d b(int i5) {
        float i6;
        float i7;
        float h5;
        float h6;
        n nVar = this.f2837b;
        nVar.i(i5);
        ArrayList arrayList = nVar.f2903h;
        q qVar = (q) arrayList.get(q0.c.s(i5, arrayList));
        C0200a c0200a = qVar.f2911a;
        int b5 = qVar.b(i5);
        CharSequence charSequence = c0200a.f2859e;
        if (b5 < 0 || b5 >= charSequence.length()) {
            StringBuilder j5 = AbstractC0703a.j("offset(", b5, ") is out of bounds [0,");
            j5.append(charSequence.length());
            j5.append(')');
            throw new IllegalArgumentException(j5.toString().toString());
        }
        I0.z zVar = c0200a.f2858d;
        Layout layout = zVar.f3087f;
        int lineForOffset = layout.getLineForOffset(b5);
        float g5 = zVar.g(lineForOffset);
        float e5 = zVar.e(lineForOffset);
        boolean z4 = layout.getParagraphDirection(lineForOffset) == 1;
        boolean isRtlCharAt = layout.isRtlCharAt(b5);
        if (!z4 || isRtlCharAt) {
            if (z4 && isRtlCharAt) {
                h5 = zVar.i(b5, false);
                h6 = zVar.i(b5 + 1, true);
            } else if (isRtlCharAt) {
                h5 = zVar.h(b5, false);
                h6 = zVar.h(b5 + 1, true);
            } else {
                i6 = zVar.i(b5, false);
                i7 = zVar.i(b5 + 1, true);
            }
            float f5 = h5;
            i6 = h6;
            i7 = f5;
        } else {
            i6 = zVar.h(b5, false);
            i7 = zVar.h(b5 + 1, true);
        }
        RectF rectF = new RectF(i6, g5, i7, e5);
        float f6 = rectF.left;
        float f7 = rectF.top;
        float f8 = rectF.right;
        float f9 = rectF.bottom;
        long r5 = e3.d.r(0.0f, qVar.f2916f);
        return new C0700d(C0699c.d(r5) + f6, C0699c.e(r5) + f7, C0699c.d(r5) + f8, C0699c.e(r5) + f9);
    }

    public final C0700d c(int i5) {
        n nVar = this.f2837b;
        nVar.j(i5);
        int length = ((C0205f) nVar.f2896a.f2907o).f2873a.length();
        ArrayList arrayList = nVar.f2903h;
        q qVar = (q) arrayList.get(i5 == length ? AbstractC1307o.V(arrayList) : q0.c.s(i5, arrayList));
        C0200a c0200a = qVar.f2911a;
        int b5 = qVar.b(i5);
        CharSequence charSequence = c0200a.f2859e;
        if (b5 < 0 || b5 > charSequence.length()) {
            StringBuilder j5 = AbstractC0703a.j("offset(", b5, ") is out of bounds [0,");
            j5.append(charSequence.length());
            j5.append(']');
            throw new IllegalArgumentException(j5.toString().toString());
        }
        I0.z zVar = c0200a.f2858d;
        float h5 = zVar.h(b5, false);
        int lineForOffset = zVar.f3087f.getLineForOffset(b5);
        float g5 = zVar.g(lineForOffset);
        float e5 = zVar.e(lineForOffset);
        long r5 = e3.d.r(0.0f, qVar.f2916f);
        return new C0700d(C0699c.d(r5) + h5, C0699c.e(r5) + g5, C0699c.d(r5) + h5, C0699c.e(r5) + e5);
    }

    public final int d(int i5, boolean z4) {
        int f5;
        n nVar = this.f2837b;
        nVar.k(i5);
        ArrayList arrayList = nVar.f2903h;
        q qVar = (q) arrayList.get(q0.c.t(i5, arrayList));
        C0200a c0200a = qVar.f2911a;
        int i6 = i5 - qVar.f2914d;
        I0.z zVar = c0200a.f2858d;
        if (z4) {
            Layout layout = zVar.f3087f;
            if (layout.getEllipsisStart(i6) == 0) {
                p c5 = zVar.c();
                Layout layout2 = (Layout) c5.f2907o;
                f5 = c5.l(layout2.getLineEnd(i6), layout2.getLineStart(i6));
            } else {
                f5 = layout.getEllipsisStart(i6) + layout.getLineStart(i6);
            }
        } else {
            f5 = zVar.f(i6);
        }
        return f5 + qVar.f2912b;
    }

    public final int e(int i5) {
        n nVar = this.f2837b;
        int length = ((C0205f) nVar.f2896a.f2907o).f2873a.length();
        ArrayList arrayList = nVar.f2903h;
        q qVar = (q) arrayList.get(i5 >= length ? AbstractC1307o.V(arrayList) : i5 < 0 ? 0 : q0.c.s(i5, arrayList));
        return qVar.f2911a.f2858d.f3087f.getLineForOffset(qVar.b(i5)) + qVar.f2914d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g5 = (G) obj;
        return C3.l.a(this.f2836a, g5.f2836a) && C3.l.a(this.f2837b, g5.f2837b) && T0.j.a(this.f2838c, g5.f2838c) && this.f2839d == g5.f2839d && this.f2840e == g5.f2840e && C3.l.a(this.f2841f, g5.f2841f);
    }

    public final float f(int i5) {
        n nVar = this.f2837b;
        nVar.k(i5);
        ArrayList arrayList = nVar.f2903h;
        q qVar = (q) arrayList.get(q0.c.t(i5, arrayList));
        C0200a c0200a = qVar.f2911a;
        int i6 = i5 - qVar.f2914d;
        I0.z zVar = c0200a.f2858d;
        return zVar.f3087f.getLineLeft(i6) + (i6 == zVar.f3088g + (-1) ? zVar.f3091j : 0.0f);
    }

    public final float g(int i5) {
        n nVar = this.f2837b;
        nVar.k(i5);
        ArrayList arrayList = nVar.f2903h;
        q qVar = (q) arrayList.get(q0.c.t(i5, arrayList));
        C0200a c0200a = qVar.f2911a;
        int i6 = i5 - qVar.f2914d;
        I0.z zVar = c0200a.f2858d;
        return zVar.f3087f.getLineRight(i6) + (i6 == zVar.f3088g + (-1) ? zVar.f3092k : 0.0f);
    }

    public final int h(int i5) {
        n nVar = this.f2837b;
        nVar.k(i5);
        ArrayList arrayList = nVar.f2903h;
        q qVar = (q) arrayList.get(q0.c.t(i5, arrayList));
        C0200a c0200a = qVar.f2911a;
        return c0200a.f2858d.f3087f.getLineStart(i5 - qVar.f2914d) + qVar.f2912b;
    }

    public final int hashCode() {
        return this.f2841f.hashCode() + AbstractC0703a.a(this.f2840e, AbstractC0703a.a(this.f2839d, AbstractC0703a.b((this.f2837b.hashCode() + (this.f2836a.hashCode() * 31)) * 31, 31, this.f2838c), 31), 31);
    }

    public final S0.h i(int i5) {
        n nVar = this.f2837b;
        nVar.j(i5);
        int length = ((C0205f) nVar.f2896a.f2907o).f2873a.length();
        ArrayList arrayList = nVar.f2903h;
        q qVar = (q) arrayList.get(i5 == length ? AbstractC1307o.V(arrayList) : q0.c.s(i5, arrayList));
        C0200a c0200a = qVar.f2911a;
        int b5 = qVar.b(i5);
        I0.z zVar = c0200a.f2858d;
        return zVar.f3087f.getParagraphDirection(zVar.f3087f.getLineForOffset(b5)) == 1 ? S0.h.f7071n : S0.h.f7072o;
    }

    public final C0732i j(int i5, int i6) {
        n nVar = this.f2837b;
        p pVar = nVar.f2896a;
        if (i5 >= 0 && i5 <= i6 && i6 <= ((C0205f) pVar.f2907o).f2873a.length()) {
            if (i5 == i6) {
                return g0.L.h();
            }
            C0732i h5 = g0.L.h();
            q0.c.v(nVar.f2903h, J2.a.w(i5, i6), new D.c(h5, i5, i6, 4));
            return h5;
        }
        throw new IllegalArgumentException(("Start(" + i5 + ") or End(" + i6 + ") is out of range [0.." + ((C0205f) pVar.f2907o).f2873a.length() + "), or start > end!").toString());
    }

    public final long k(int i5) {
        int preceding;
        int i6;
        int following;
        n nVar = this.f2837b;
        nVar.j(i5);
        int length = ((C0205f) nVar.f2896a.f2907o).f2873a.length();
        ArrayList arrayList = nVar.f2903h;
        q qVar = (q) arrayList.get(i5 == length ? AbstractC1307o.V(arrayList) : q0.c.s(i5, arrayList));
        C0200a c0200a = qVar.f2911a;
        int b5 = qVar.b(i5);
        J0.g j5 = c0200a.f2858d.j();
        j5.b(b5);
        BreakIterator breakIterator = (BreakIterator) j5.f3356r;
        if (j5.j(breakIterator.preceding(b5))) {
            j5.b(b5);
            preceding = b5;
            while (preceding != -1 && (!j5.j(preceding) || j5.h(preceding))) {
                j5.b(preceding);
                preceding = breakIterator.preceding(preceding);
            }
        } else {
            j5.b(b5);
            preceding = j5.i(b5) ? (!breakIterator.isBoundary(b5) || j5.g(b5)) ? breakIterator.preceding(b5) : b5 : j5.g(b5) ? breakIterator.preceding(b5) : -1;
        }
        if (preceding == -1) {
            preceding = b5;
        }
        j5.b(b5);
        if (j5.h(breakIterator.following(b5))) {
            j5.b(b5);
            i6 = b5;
            while (i6 != -1 && (j5.j(i6) || !j5.h(i6))) {
                j5.b(i6);
                i6 = breakIterator.following(i6);
            }
        } else {
            j5.b(b5);
            if (j5.g(b5)) {
                following = (!breakIterator.isBoundary(b5) || j5.i(b5)) ? breakIterator.following(b5) : b5;
            } else if (j5.i(b5)) {
                following = breakIterator.following(b5);
            } else {
                i6 = -1;
            }
            i6 = following;
        }
        if (i6 != -1) {
            b5 = i6;
        }
        return qVar.a(J2.a.w(preceding, b5), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f2836a + ", multiParagraph=" + this.f2837b + ", size=" + ((Object) T0.j.d(this.f2838c)) + ", firstBaseline=" + this.f2839d + ", lastBaseline=" + this.f2840e + ", placeholderRects=" + this.f2841f + ')';
    }
}
