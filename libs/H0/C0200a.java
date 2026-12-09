package H0;

import C.C0093p0;
import G.C0188q;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import e4.AbstractC0691c;
import f0.C0700d;
import g0.AbstractC0727d;
import g0.AbstractC0739p;
import g0.Q;
import i0.AbstractC0812e;
import java.util.List;

/* renamed from: H0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0200a {

    /* renamed from: a, reason: collision with root package name */
    public final P0.d f2855a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2856b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2857c;

    /* renamed from: d, reason: collision with root package name */
    public final I0.z f2858d;

    /* renamed from: e, reason: collision with root package name */
    public final CharSequence f2859e;

    /* renamed from: f, reason: collision with root package name */
    public final List f2860f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0126 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x022c  */
    /* JADX WARN: Type inference failed for: r0v38, types: [android.text.Spannable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0200a(P0.d r25, int r26, boolean r27, long r28) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0200a.<init>(P0.d, int, boolean, long):void");
    }

    public final I0.z a(int i5, int i6, TextUtils.TruncateAt truncateAt, int i7, int i8, int i9, int i10, int i11) {
        v vVar;
        float d5 = d();
        P0.d dVar = this.f2855a;
        P0.f fVar = dVar.f6388t;
        P0.a aVar = P0.b.f6379a;
        x xVar = dVar.f6383o.f2852c;
        return new I0.z(this.f2859e, d5, fVar, i5, truncateAt, dVar.f6393y, (xVar == null || (vVar = xVar.f2937b) == null) ? false : vVar.f2933a, i7, i9, i10, i11, i8, i6, dVar.f6390v);
    }

    public final float b() {
        return this.f2858d.a();
    }

    public final long c(C0700d c0700d, int i5, C0188q c0188q) {
        J0.f dVar;
        int i6;
        char c5;
        int[] iArr;
        RectF E4 = g0.L.E(c0700d);
        int i7 = (!(i5 == 0) && i5 == 1) ? 1 : 0;
        C0093p0 c0093p0 = new C0093p0(1, c0188q);
        int i8 = Build.VERSION.SDK_INT;
        I0.z zVar = this.f2858d;
        if (i8 >= 34) {
            zVar.getClass();
            iArr = I0.b.f3035a.a(zVar, E4, i7, c0093p0);
            c5 = 1;
        } else {
            p c6 = zVar.c();
            Layout layout = zVar.f3087f;
            if (i7 == 1) {
                dVar = new E.v(layout.getText(), 15, zVar.j());
            } else {
                CharSequence text = layout.getText();
                dVar = i8 >= 29 ? new J0.d(text, zVar.f3082a) : new J0.e(text);
            }
            J0.f fVar = dVar;
            int lineForVertical = layout.getLineForVertical((int) E4.top);
            if (E4.top <= zVar.e(lineForVertical) || (lineForVertical = lineForVertical + 1) < zVar.f3088g) {
                int i9 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) E4.bottom);
                if (lineForVertical2 != 0 || E4.bottom >= zVar.g(0)) {
                    int d5 = I0.u.d(zVar, layout, c6, i9, E4, fVar, c0093p0, true);
                    while (true) {
                        i6 = i9;
                        if (d5 != -1 || i6 >= lineForVertical2) {
                            break;
                        }
                        i9 = i6 + 1;
                        d5 = I0.u.d(zVar, layout, c6, i9, E4, fVar, c0093p0, true);
                    }
                    if (d5 != -1) {
                        int i10 = i6;
                        int i11 = d5;
                        int d6 = I0.u.d(zVar, layout, c6, lineForVertical2, E4, fVar, c0093p0, false);
                        int i12 = lineForVertical2;
                        while (d6 == -1) {
                            int i13 = i10;
                            if (i13 >= i12) {
                                break;
                            }
                            int i14 = i12 - 1;
                            d6 = I0.u.d(zVar, layout, c6, i14, E4, fVar, c0093p0, false);
                            i10 = i13;
                            i12 = i14;
                        }
                        if (d6 == -1) {
                            iArr = null;
                            c5 = 1;
                        } else {
                            c5 = 1;
                            iArr = new int[]{fVar.b(i11 + 1), fVar.e(d6 - 1)};
                        }
                    }
                }
            }
            c5 = 1;
            iArr = null;
        }
        return iArr == null ? I.f2846b : J2.a.w(iArr[0], iArr[c5]);
    }

    public final float d() {
        return T0.a.h(this.f2857c);
    }

    public final void e(g0.r rVar) {
        Canvas a5 = AbstractC0727d.a(rVar);
        I0.z zVar = this.f2858d;
        if (zVar.f3085d) {
            a5.save();
            a5.clipRect(0.0f, 0.0f, d(), b());
        }
        if (a5.getClipBounds(zVar.f3097p)) {
            int i5 = zVar.f3089h;
            if (i5 != 0) {
                a5.translate(0.0f, i5);
            }
            I0.y yVar = I0.A.f3032a;
            yVar.f3081a = a5;
            zVar.f3087f.draw(yVar);
            if (i5 != 0) {
                a5.translate(0.0f, (-1) * i5);
            }
        }
        if (zVar.f3085d) {
            a5.restore();
        }
    }

    public final void f(g0.r rVar, long j5, Q q5, S0.j jVar, AbstractC0812e abstractC0812e, int i5) {
        P0.d dVar = this.f2855a;
        P0.f fVar = dVar.f6388t;
        int i6 = fVar.f6399c;
        fVar.d(j5);
        fVar.f(q5);
        fVar.g(jVar);
        fVar.e(abstractC0812e);
        fVar.b(i5);
        e(rVar);
        dVar.f6388t.b(i6);
    }

    public final void g(g0.r rVar, AbstractC0739p abstractC0739p, float f5, Q q5, S0.j jVar, AbstractC0812e abstractC0812e, int i5) {
        P0.d dVar = this.f2855a;
        P0.f fVar = dVar.f6388t;
        int i6 = fVar.f6399c;
        fVar.c(abstractC0739p, AbstractC0691c.i(d(), b()), f5);
        fVar.f(q5);
        fVar.g(jVar);
        fVar.e(abstractC0812e);
        fVar.b(i5);
        e(rVar);
        dVar.f6388t.b(i6);
    }
}
