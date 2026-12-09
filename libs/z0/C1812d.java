package z0;

/* renamed from: z0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1812d extends AbstractC1808b {

    /* renamed from: e, reason: collision with root package name */
    public static C1812d f17505e;

    /* renamed from: c, reason: collision with root package name */
    public H0.G f17506c;

    /* renamed from: d, reason: collision with root package name */
    public F0.m f17507d;

    @Override // z0.AbstractC1808b
    public final int[] a(int i5) {
        int i6;
        if (c().length() <= 0 || i5 >= c().length()) {
            return null;
        }
        try {
            F0.m mVar = this.f17507d;
            if (mVar == null) {
                C3.l.j("node");
                throw null;
            }
            int round = Math.round(mVar.e().c());
            if (i5 <= 0) {
                i5 = 0;
            }
            H0.G g5 = this.f17506c;
            if (g5 == null) {
                C3.l.j("layoutResult");
                throw null;
            }
            int e5 = g5.e(i5);
            H0.G g6 = this.f17506c;
            if (g6 == null) {
                C3.l.j("layoutResult");
                throw null;
            }
            float d5 = g6.f2837b.d(e5) + round;
            H0.G g7 = this.f17506c;
            if (g7 == null) {
                C3.l.j("layoutResult");
                throw null;
            }
            if (d5 < g7.f2837b.d(r0.f2901f - 1)) {
                H0.G g8 = this.f17506c;
                if (g8 == null) {
                    C3.l.j("layoutResult");
                    throw null;
                }
                i6 = g8.f2837b.c(d5);
            } else {
                H0.G g9 = this.f17506c;
                if (g9 == null) {
                    C3.l.j("layoutResult");
                    throw null;
                }
                i6 = g9.f2837b.f2901f;
            }
            return b(i5, e(i6 - 1, S0.h.f7071n) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // z0.AbstractC1808b
    public final int[] d(int i5) {
        int i6;
        if (c().length() <= 0 || i5 <= 0) {
            return null;
        }
        try {
            F0.m mVar = this.f17507d;
            if (mVar == null) {
                C3.l.j("node");
                throw null;
            }
            int round = Math.round(mVar.e().c());
            int length = c().length();
            if (length <= i5) {
                i5 = length;
            }
            H0.G g5 = this.f17506c;
            if (g5 == null) {
                C3.l.j("layoutResult");
                throw null;
            }
            int e5 = g5.e(i5);
            H0.G g6 = this.f17506c;
            if (g6 == null) {
                C3.l.j("layoutResult");
                throw null;
            }
            float d5 = g6.f2837b.d(e5) - round;
            if (d5 > 0.0f) {
                H0.G g7 = this.f17506c;
                if (g7 == null) {
                    C3.l.j("layoutResult");
                    throw null;
                }
                i6 = g7.f2837b.c(d5);
            } else {
                i6 = 0;
            }
            if (i5 == c().length() && i6 < e5) {
                i6++;
            }
            return b(e(i6, S0.h.f7072o), i5);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int e(int i5, S0.h hVar) {
        H0.G g5 = this.f17506c;
        if (g5 == null) {
            C3.l.j("layoutResult");
            throw null;
        }
        int h5 = g5.h(i5);
        H0.G g6 = this.f17506c;
        if (g6 == null) {
            C3.l.j("layoutResult");
            throw null;
        }
        if (hVar != g6.i(h5)) {
            H0.G g7 = this.f17506c;
            if (g7 != null) {
                return g7.h(i5);
            }
            C3.l.j("layoutResult");
            throw null;
        }
        if (this.f17506c != null) {
            return r6.d(i5, false) - 1;
        }
        C3.l.j("layoutResult");
        throw null;
    }
}
