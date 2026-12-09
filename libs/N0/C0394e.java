package N0;

import H0.G;
import H0.I;
import a.AbstractC0474a;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import f0.C0699c;
import f0.C0700d;
import g0.L;
import z0.AbstractC1798K;
import z0.C1842s;

/* renamed from: N0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0394e {

    /* renamed from: a, reason: collision with root package name */
    public final s0.u f5851a;

    /* renamed from: b, reason: collision with root package name */
    public final B2.C f5852b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f5854d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f5855e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5856f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f5857g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f5858h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f5859i;

    /* renamed from: j, reason: collision with root package name */
    public y f5860j;

    /* renamed from: k, reason: collision with root package name */
    public G f5861k;

    /* renamed from: l, reason: collision with root package name */
    public s f5862l;

    /* renamed from: n, reason: collision with root package name */
    public C0700d f5864n;

    /* renamed from: o, reason: collision with root package name */
    public C0700d f5865o;

    /* renamed from: c, reason: collision with root package name */
    public final Object f5853c = new Object();

    /* renamed from: m, reason: collision with root package name */
    public B3.c f5863m = C0393d.f5845q;

    /* renamed from: p, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f5866p = new CursorAnchorInfo.Builder();

    /* renamed from: q, reason: collision with root package name */
    public final float[] f5867q = g0.E.a();

    /* renamed from: r, reason: collision with root package name */
    public final Matrix f5868r = new Matrix();

    public C0394e(s0.u uVar, B2.C c5) {
        this.f5851a = uVar;
        this.f5852b = c5;
    }

    public final void a() {
        B2.C c5;
        S0.h hVar;
        CursorAnchorInfo.Builder builder;
        B2.C c6 = this.f5852b;
        if (((InputMethodManager) ((o3.g) c6.f451p).getValue()).isActive((View) c6.f450o)) {
            B3.c cVar = this.f5863m;
            float[] fArr = this.f5867q;
            cVar.invoke(new g0.E(fArr));
            C1842s c1842s = (C1842s) this.f5851a;
            c1842s.D();
            g0.E.g(fArr, c1842s.f17661b0);
            float d5 = C0699c.d(c1842s.f17665f0);
            float e5 = C0699c.e(c1842s.f17665f0);
            float[] fArr2 = c1842s.f17660a0;
            g0.E.d(fArr2);
            g0.E.h(d5, e5, 0.0f, fArr2);
            AbstractC1798K.v(fArr, fArr2);
            Matrix matrix = this.f5868r;
            L.z(matrix, fArr);
            y yVar = this.f5860j;
            C3.l.c(yVar);
            s sVar = this.f5862l;
            C3.l.c(sVar);
            G g5 = this.f5861k;
            C3.l.c(g5);
            C0700d c0700d = this.f5864n;
            C3.l.c(c0700d);
            C0700d c0700d2 = this.f5865o;
            C3.l.c(c0700d2);
            boolean z4 = this.f5856f;
            boolean z5 = this.f5857g;
            boolean z6 = this.f5858h;
            boolean z7 = this.f5859i;
            CursorAnchorInfo.Builder builder2 = this.f5866p;
            builder2.reset();
            builder2.setMatrix(matrix);
            long j5 = yVar.f5907b;
            int e6 = I.e(j5);
            builder2.setSelectionRange(e6, I.d(j5));
            S0.h hVar2 = S0.h.f7072o;
            if (!z4 || e6 < 0) {
                c5 = c6;
                hVar = hVar2;
                builder = builder2;
            } else {
                int b5 = sVar.b(e6);
                C0700d c7 = g5.c(b5);
                float p4 = m4.d.p(c7.f9517a, 0.0f, (int) (g5.f2838c >> 32));
                boolean q5 = AbstractC0474a.q(c0700d, p4, c7.f9518b);
                boolean q6 = AbstractC0474a.q(c0700d, p4, c7.f9520d);
                boolean z8 = g5.a(b5) == hVar2;
                int i5 = (q5 || q6) ? 1 : 0;
                if (!q5 || !q6) {
                    i5 |= 2;
                }
                int i6 = z8 ? i5 | 4 : i5;
                float f5 = c7.f9518b;
                float f6 = c7.f9520d;
                hVar = hVar2;
                c5 = c6;
                builder = builder2;
                builder2.setInsertionMarkerLocation(p4, f5, f6, f6, i6);
            }
            if (z5) {
                I i7 = yVar.f5908c;
                int e7 = i7 != null ? I.e(i7.f2848a) : -1;
                int d6 = i7 != null ? I.d(i7.f2848a) : -1;
                if (e7 >= 0 && e7 < d6) {
                    builder.setComposingText(e7, yVar.f5906a.f2873a.subSequence(e7, d6));
                    int b6 = sVar.b(e7);
                    int b7 = sVar.b(d6);
                    float[] fArr3 = new float[(b7 - b6) * 4];
                    g5.f2837b.a(J2.a.w(b6, b7), fArr3);
                    while (e7 < d6) {
                        int b8 = sVar.b(e7);
                        int i8 = (b8 - b6) * 4;
                        float f7 = fArr3[i8];
                        float f8 = fArr3[i8 + 1];
                        int i9 = d6;
                        float f9 = fArr3[i8 + 2];
                        float f10 = fArr3[i8 + 3];
                        int i10 = b6;
                        int i11 = (c0700d.f9519c <= f7 || f9 <= c0700d.f9517a || c0700d.f9520d <= f8 || f10 <= c0700d.f9518b) ? 0 : 1;
                        if (!AbstractC0474a.q(c0700d, f7, f8) || !AbstractC0474a.q(c0700d, f9, f10)) {
                            i11 |= 2;
                        }
                        if (g5.a(b8) == hVar) {
                            i11 |= 4;
                        }
                        builder.addCharacterBounds(e7, f7, f8, f9, f10, i11);
                        e7++;
                        d6 = i9;
                        b6 = i10;
                        fArr3 = fArr3;
                    }
                }
            }
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 33 && z6) {
                AbstractC0391b.a(builder, c0700d2);
            }
            if (i12 >= 34 && z7) {
                AbstractC0392c.a(builder, g5, c0700d);
            }
            CursorAnchorInfo build = builder.build();
            B2.C c8 = c5;
            ((InputMethodManager) ((o3.g) c8.f451p).getValue()).updateCursorAnchorInfo((View) c8.f450o, build);
            this.f5855e = false;
        }
    }
}
