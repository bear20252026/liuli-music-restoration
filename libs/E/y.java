package E;

import H0.G;
import H0.I;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import f0.C0700d;
import g0.L;
import k3.C0920j;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final B3.c f1843a;

    /* renamed from: b, reason: collision with root package name */
    public final v f1844b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1846d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1847e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1848f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f1849g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f1850h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f1851i;

    /* renamed from: j, reason: collision with root package name */
    public N0.y f1852j;

    /* renamed from: k, reason: collision with root package name */
    public G f1853k;

    /* renamed from: l, reason: collision with root package name */
    public N0.s f1854l;

    /* renamed from: m, reason: collision with root package name */
    public C0700d f1855m;

    /* renamed from: n, reason: collision with root package name */
    public C0700d f1856n;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1845c = new Object();

    /* renamed from: o, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f1857o = new CursorAnchorInfo.Builder();

    /* renamed from: p, reason: collision with root package name */
    public final float[] f1858p = g0.E.a();

    /* renamed from: q, reason: collision with root package name */
    public final Matrix f1859q = new Matrix();

    public y(C0920j c0920j, v vVar) {
        this.f1843a = c0920j;
        this.f1844b = vVar;
    }

    public final void a() {
        v vVar;
        S0.h hVar;
        CursorAnchorInfo.Builder builder;
        v vVar2 = this.f1844b;
        if (!vVar2.t().isActive((View) vVar2.f1834o) || this.f1852j == null || this.f1854l == null || this.f1853k == null || this.f1855m == null || this.f1856n == null) {
            return;
        }
        float[] fArr = this.f1858p;
        g0.E.d(fArr);
        this.f1843a.invoke(new g0.E(fArr));
        C0700d c0700d = this.f1856n;
        C3.l.c(c0700d);
        float f5 = -c0700d.f9517a;
        C0700d c0700d2 = this.f1856n;
        C3.l.c(c0700d2);
        g0.E.h(f5, -c0700d2.f9518b, 0.0f, fArr);
        Matrix matrix = this.f1859q;
        L.z(matrix, fArr);
        N0.y yVar = this.f1852j;
        C3.l.c(yVar);
        N0.s sVar = this.f1854l;
        C3.l.c(sVar);
        G g5 = this.f1853k;
        C3.l.c(g5);
        C0700d c0700d3 = this.f1855m;
        C3.l.c(c0700d3);
        C0700d c0700d4 = this.f1856n;
        C3.l.c(c0700d4);
        boolean z4 = this.f1848f;
        boolean z5 = this.f1849g;
        boolean z6 = this.f1850h;
        boolean z7 = this.f1851i;
        CursorAnchorInfo.Builder builder2 = this.f1857o;
        builder2.reset();
        builder2.setMatrix(matrix);
        long j5 = yVar.f5907b;
        int e5 = I.e(j5);
        builder2.setSelectionRange(e5, I.d(j5));
        S0.h hVar2 = S0.h.f7072o;
        if (!z4 || e5 < 0) {
            vVar = vVar2;
            hVar = hVar2;
            builder = builder2;
        } else {
            int b5 = sVar.b(e5);
            C0700d c5 = g5.c(b5);
            float p4 = m4.d.p(c5.f9517a, 0.0f, (int) (g5.f2838c >> 32));
            boolean J4 = E3.a.J(c0700d3, p4, c5.f9518b);
            boolean J5 = E3.a.J(c0700d3, p4, c5.f9520d);
            boolean z8 = g5.a(b5) == hVar2;
            int i5 = (J4 || J5) ? 1 : 0;
            if (!J4 || !J5) {
                i5 |= 2;
            }
            int i6 = z8 ? i5 | 4 : i5;
            float f6 = c5.f9518b;
            float f7 = c5.f9520d;
            hVar = hVar2;
            vVar = vVar2;
            builder = builder2;
            builder2.setInsertionMarkerLocation(p4, f6, f7, f7, i6);
        }
        if (z5) {
            I i7 = yVar.f5908c;
            int e6 = i7 != null ? I.e(i7.f2848a) : -1;
            int d5 = i7 != null ? I.d(i7.f2848a) : -1;
            if (e6 >= 0 && e6 < d5) {
                builder.setComposingText(e6, yVar.f5906a.f2873a.subSequence(e6, d5));
                int b6 = sVar.b(e6);
                int b7 = sVar.b(d5);
                float[] fArr2 = new float[(b7 - b6) * 4];
                g5.f2837b.a(J2.a.w(b6, b7), fArr2);
                while (e6 < d5) {
                    int b8 = sVar.b(e6);
                    int i8 = (b8 - b6) * 4;
                    float f8 = fArr2[i8];
                    float f9 = fArr2[i8 + 1];
                    int i9 = b6;
                    float f10 = fArr2[i8 + 2];
                    float f11 = fArr2[i8 + 3];
                    int i10 = d5;
                    int i11 = (c0700d3.f9519c <= f8 || f10 <= c0700d3.f9517a || c0700d3.f9520d <= f9 || f11 <= c0700d3.f9518b) ? 0 : 1;
                    if (!E3.a.J(c0700d3, f8, f9) || !E3.a.J(c0700d3, f10, f11)) {
                        i11 |= 2;
                    }
                    if (g5.a(b8) == hVar) {
                        i11 |= 4;
                    }
                    builder.addCharacterBounds(e6, f8, f9, f10, f11, i11);
                    e6++;
                    b6 = i9;
                    d5 = i10;
                }
            }
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 33 && z6) {
            j.a(builder, c0700d4);
        }
        if (i12 >= 34 && z7) {
            l.a(builder, g5, c0700d3);
        }
        vVar.t().updateCursorAnchorInfo((View) vVar.f1834o, builder.build());
        this.f1847e = false;
    }
}
