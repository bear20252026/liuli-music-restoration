package r;

import B2.C0055t;
import C.AbstractC0073f0;
import C.K;
import C2.z;
import H0.J;
import K.C0250j;
import K.v1;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import W0.y;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import f1.AbstractC0703a;
import g0.C0743u;
import g0.L;
import o.C1211y;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1556b;
import v.C1561g;
import v.C1575v;
import v.C1576w;
import v.P;
import v.Q;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final y f14042a;

    /* renamed from: b, reason: collision with root package name */
    public static final C1368b f14043b;

    static {
        f14042a = new y((14 & 1) == 0, true, true, 1, true, true);
        long j5 = C0743u.f9683c;
        long j6 = C0743u.f9682b;
        f14043b = new C1368b(j5, j6, j6, C0743u.c(0.38f, j6), C0743u.c(0.38f, j6));
    }

    public static final void a(C1368b c1368b, Z.o oVar, V.a aVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-921259293);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(c1368b) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(oVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(aVar) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            Z.o Q4 = e4.l.Q(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.b(android.support.v4.media.session.b.C(oVar, AbstractC1376j.f14028d, B.e.b(AbstractC1376j.f14029e), 0L, 0L, 28), c1368b.f14006a, L.f9599a)), 0.0f, AbstractC1376j.f14033i, 1), e4.l.L(c0372q));
            int i7 = (i6 << 3) & 7168;
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, Q4);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(C1756i.f17174e, c0372q, a5);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            aVar.c(C1576w.f15717a, c0372q, Integer.valueOf(((i7 >> 6) & 112) | 6));
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new K(c1368b, oVar, aVar, i5, 6);
        }
    }

    public static final void b(String str, boolean z4, C1368b c1368b, Z.o oVar, B3.f fVar, B3.a aVar, C0372q c0372q, int i5) {
        int i6;
        boolean z5;
        c0372q.Z(791018367);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(str) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.h(z4) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.g(c1368b) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.g(oVar) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0372q.i(fVar) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= c0372q.i(aVar) ? 131072 : 65536;
        }
        if ((74899 & i6) == 74898 && c0372q.D()) {
            c0372q.S();
        } else {
            Z.f fVar2 = AbstractC1376j.f14030f;
            C1556b c1556b = AbstractC1564j.f15674a;
            float f5 = AbstractC1376j.f14032h;
            C1561g g5 = AbstractC1564j.g(f5);
            boolean z6 = ((i6 & 112) == 32) | ((458752 & i6) == 131072);
            Object N4 = c0372q.N();
            if (z6 || N4 == C0364m.f5651a) {
                N4 = new A.a(aVar, z4);
                c0372q.h0(N4);
            }
            Z.o d5 = androidx.compose.foundation.layout.d.d(androidx.compose.foundation.a.g(oVar, z4, str, (B3.a) N4, 4), 1.0f);
            float f6 = AbstractC1376j.f14025a;
            float f7 = AbstractC1376j.f14026b;
            float f8 = AbstractC1376j.f14027c;
            Z.o l5 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.m(d5, f6, f8, f7, f8), f5, 0.0f, 2);
            Q a5 = P.a(g5, fVar2, c0372q, 54);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, l5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            boolean z7 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z7) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C1755h c1755h = C1756i.f17174e;
            C0346d.Y(c1755h, c0372q, a5);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n5);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d6);
            if (fVar == null) {
                c0372q.X(554568909);
                z5 = false;
            } else {
                c0372q.X(554568910);
                Z.l lVar = Z.l.f7932b;
                float f9 = AbstractC1376j.f14034j;
                Z.o j5 = androidx.compose.foundation.layout.d.j(lVar, f9, 0.0f, f9, f9, 2);
                InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, false);
                int i8 = c0372q.f5679P;
                InterfaceC0365m0 n6 = c0372q.n();
                Z.o d7 = Z.a.d(c0372q, j5);
                if (!z7) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(c1761n);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(c1755h, c0372q, e5);
                C0346d.Y(c1755h2, c0372q, n6);
                if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                    AbstractC0703a.l(i8, c0372q, i8, c1755h3);
                }
                C0346d.Y(c1755h4, c0372q, d7);
                z5 = false;
                fVar.c(new C0743u(z4 ? c1368b.f14008c : c1368b.f14010e), c0372q, 0);
                c0372q.q(true);
            }
            c0372q.q(z5);
            J j6 = new J(z4 ? c1368b.f14007b : c1368b.f14009d, AbstractC1376j.f14035k, AbstractC1376j.f14036l, AbstractC1376j.f14038n, AbstractC1376j.f14031g, AbstractC1376j.f14037m, 16613240);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC0073f0.a(str, new LayoutWeightElement(m4.d.n(1.0f, Float.MAX_VALUE), true), j6, null, 0, false, 1, 0, null, c0372q, (i6 & 14) | 1572864, 440);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new v1(str, z4, c1368b, oVar, fVar, aVar, i5);
        }
    }

    public static final void c(C1374h c1374h, B3.a aVar, Z.o oVar, C0055t c0055t, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(712057293);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(c1374h) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(aVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.g(oVar) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.i(c0055t) ? 2048 : 1024;
        }
        if ((i6 & 1171) == 1170 && c0372q.D()) {
            c0372q.S();
        } else {
            Context context = (Context) c0372q.l(AndroidCompositionLocals_androidKt.f8490b);
            boolean g5 = c0372q.g((Configuration) c0372q.l(AndroidCompositionLocals_androidKt.f8489a)) | c0372q.g(context);
            Object N4 = c0372q.N();
            if (g5 || N4 == C0364m.f5651a) {
                C1368b c1368b = f14043b;
                long j5 = c1368b.f14006a;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.Widget.PopupMenu, new int[]{R.attr.colorBackground});
                int G4 = L.G(j5);
                int color = obtainStyledAttributes.getColor(0, G4);
                obtainStyledAttributes.recycle();
                if (color != G4) {
                    j5 = L.c(color);
                }
                long j6 = j5;
                TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(R.style.TextAppearance.Widget.PopupMenu.Large, new int[]{R.attr.textColorPrimary});
                ColorStateList colorStateList = obtainStyledAttributes2.getColorStateList(0);
                obtainStyledAttributes2.recycle();
                long j7 = c1368b.f14007b;
                int G5 = L.G(j7);
                Integer valueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, G5)) : null;
                if (valueOf != null && valueOf.intValue() != G5) {
                    j7 = L.c(valueOf.intValue());
                }
                long j8 = j7;
                long j9 = c1368b.f14009d;
                int G6 = L.G(j9);
                Integer valueOf2 = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, G6)) : null;
                if (valueOf2 != null && valueOf2.intValue() != G6) {
                    j9 = L.c(valueOf2.intValue());
                }
                long j10 = j9;
                N4 = new C1368b(j6, j8, j8, j10, j10);
                c0372q.h0(N4);
            }
            d(c1374h, aVar, oVar, (C1368b) N4, c0055t, c0372q, (i6 & 1022) | ((i6 << 3) & 57344));
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0250j(c1374h, aVar, oVar, c0055t, i5);
        }
    }

    public static final void d(C1374h c1374h, B3.a aVar, Z.o oVar, C1368b c1368b, C0055t c0055t, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(1447189339);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(c1374h) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(aVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.g(oVar) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.g(c1368b) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0372q.i(c0055t) ? 16384 : 8192;
        }
        if ((i6 & 9363) == 9362 && c0372q.D()) {
            c0372q.S();
        } else {
            W0.k.a(c1374h, aVar, f14042a, V.f.b(795909757, new z(c1368b, oVar, c0055t, 2), c0372q), c0372q, (i6 & 14) | 3456 | (i6 & 112), 0);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1211y(c1374h, aVar, oVar, c1368b, c0055t, i5);
        }
    }
}
