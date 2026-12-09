package z0;

import java.text.BreakIterator;

/* renamed from: z0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1810c extends AbstractC1808b {

    /* renamed from: e, reason: collision with root package name */
    public static C1810c f17493e;

    /* renamed from: f, reason: collision with root package name */
    public static C1810c f17494f;

    /* renamed from: g, reason: collision with root package name */
    public static C1810c f17495g;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17496c;

    /* renamed from: d, reason: collision with root package name */
    public Object f17497d;

    public /* synthetic */ C1810c(int i5) {
        this.f17496c = i5;
    }

    @Override // z0.AbstractC1808b
    public final int[] a(int i5) {
        int i6;
        switch (this.f17496c) {
            case 0:
                int length = c().length();
                if (length <= 0 || i5 >= length) {
                    return null;
                }
                if (i5 < 0) {
                    i5 = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f17497d;
                    if (breakIterator == null) {
                        C3.l.j("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i5)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f17497d;
                        if (breakIterator2 == null) {
                            C3.l.j("impl");
                            throw null;
                        }
                        int following = breakIterator2.following(i5);
                        if (following == -1) {
                            return null;
                        }
                        return b(i5, following);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f17497d;
                    if (breakIterator3 == null) {
                        C3.l.j("impl");
                        throw null;
                    }
                    i5 = breakIterator3.following(i5);
                } while (i5 != -1);
                return null;
            case 1:
                if (c().length() <= 0 || i5 >= c().length()) {
                    return null;
                }
                if (i5 < 0) {
                    i5 = 0;
                }
                while (!h(i5) && (!h(i5) || (i5 != 0 && h(i5 - 1)))) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f17497d;
                    if (breakIterator4 == null) {
                        C3.l.j("impl");
                        throw null;
                    }
                    i5 = breakIterator4.following(i5);
                    if (i5 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f17497d;
                if (breakIterator5 == null) {
                    C3.l.j("impl");
                    throw null;
                }
                int following2 = breakIterator5.following(i5);
                if (following2 == -1 || !g(following2)) {
                    return null;
                }
                return b(i5, following2);
            default:
                if (c().length() <= 0 || i5 >= c().length()) {
                    return null;
                }
                S0.h hVar = S0.h.f7072o;
                if (i5 < 0) {
                    H0.G g5 = (H0.G) this.f17497d;
                    if (g5 == null) {
                        C3.l.j("layoutResult");
                        throw null;
                    }
                    i6 = g5.e(0);
                } else {
                    H0.G g6 = (H0.G) this.f17497d;
                    if (g6 == null) {
                        C3.l.j("layoutResult");
                        throw null;
                    }
                    int e5 = g6.e(i5);
                    i6 = e(e5, hVar) == i5 ? e5 : e5 + 1;
                }
                H0.G g7 = (H0.G) this.f17497d;
                if (g7 == null) {
                    C3.l.j("layoutResult");
                    throw null;
                }
                if (i6 >= g7.f2837b.f2901f) {
                    return null;
                }
                return b(e(i6, hVar), e(i6, S0.h.f7071n) + 1);
        }
    }

    @Override // z0.AbstractC1808b
    public final int[] d(int i5) {
        int i6;
        switch (this.f17496c) {
            case 0:
                int length = c().length();
                if (length <= 0 || i5 <= 0) {
                    return null;
                }
                if (i5 > length) {
                    i5 = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f17497d;
                    if (breakIterator == null) {
                        C3.l.j("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i5)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f17497d;
                        if (breakIterator2 == null) {
                            C3.l.j("impl");
                            throw null;
                        }
                        int preceding = breakIterator2.preceding(i5);
                        if (preceding == -1) {
                            return null;
                        }
                        return b(preceding, i5);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f17497d;
                    if (breakIterator3 == null) {
                        C3.l.j("impl");
                        throw null;
                    }
                    i5 = breakIterator3.preceding(i5);
                } while (i5 != -1);
                return null;
            case 1:
                int length2 = c().length();
                if (length2 <= 0 || i5 <= 0) {
                    return null;
                }
                if (i5 > length2) {
                    i5 = length2;
                }
                while (i5 > 0 && !h(i5 - 1) && !g(i5)) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f17497d;
                    if (breakIterator4 == null) {
                        C3.l.j("impl");
                        throw null;
                    }
                    i5 = breakIterator4.preceding(i5);
                    if (i5 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f17497d;
                if (breakIterator5 == null) {
                    C3.l.j("impl");
                    throw null;
                }
                int preceding2 = breakIterator5.preceding(i5);
                if (preceding2 == -1 || !h(preceding2)) {
                    return null;
                }
                if (preceding2 == 0 || !h(preceding2 - 1)) {
                    return b(preceding2, i5);
                }
                return null;
            default:
                if (c().length() <= 0 || i5 <= 0) {
                    return null;
                }
                int length3 = c().length();
                S0.h hVar = S0.h.f7071n;
                if (i5 > length3) {
                    H0.G g5 = (H0.G) this.f17497d;
                    if (g5 == null) {
                        C3.l.j("layoutResult");
                        throw null;
                    }
                    i6 = g5.e(c().length());
                } else {
                    H0.G g6 = (H0.G) this.f17497d;
                    if (g6 == null) {
                        C3.l.j("layoutResult");
                        throw null;
                    }
                    int e5 = g6.e(i5);
                    i6 = e(e5, hVar) + 1 == i5 ? e5 : e5 - 1;
                }
                if (i6 < 0) {
                    return null;
                }
                return b(e(i6, S0.h.f7072o), e(i6, hVar) + 1);
        }
    }

    public int e(int i5, S0.h hVar) {
        H0.G g5 = (H0.G) this.f17497d;
        if (g5 == null) {
            C3.l.j("layoutResult");
            throw null;
        }
        int h5 = g5.h(i5);
        H0.G g6 = (H0.G) this.f17497d;
        if (g6 == null) {
            C3.l.j("layoutResult");
            throw null;
        }
        if (hVar != g6.i(h5)) {
            H0.G g7 = (H0.G) this.f17497d;
            if (g7 != null) {
                return g7.h(i5);
            }
            C3.l.j("layoutResult");
            throw null;
        }
        if (((H0.G) this.f17497d) != null) {
            return r6.d(i5, false) - 1;
        }
        C3.l.j("layoutResult");
        throw null;
    }

    public void f(String str) {
        switch (this.f17496c) {
            case 0:
                this.f17486a = str;
                BreakIterator breakIterator = (BreakIterator) this.f17497d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    C3.l.j("impl");
                    throw null;
                }
            default:
                this.f17486a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.f17497d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    C3.l.j("impl");
                    throw null;
                }
        }
    }

    public boolean g(int i5) {
        return i5 > 0 && h(i5 + (-1)) && (i5 == c().length() || !h(i5));
    }

    public boolean h(int i5) {
        if (i5 < 0 || i5 >= c().length()) {
            return false;
        }
        return Character.isLetterOrDigit(c().codePointAt(i5));
    }
}
