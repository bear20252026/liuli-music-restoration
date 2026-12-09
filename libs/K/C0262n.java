package K;

import N.C0364m;
import N.C0372q;
import N.C0374r0;
import com.liuli.music.R;

/* renamed from: K.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0262n {

    /* renamed from: a, reason: collision with root package name */
    public static final C0262n f4062a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final float f4063b;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, K.n] */
    static {
        float f5 = M.j.f5142a;
        float f6 = M.j.f5144c;
        f4063b = 640;
    }

    public final void a(Z.o oVar, float f5, float f6, g0.S s5, long j5, C0372q c0372q, int i5, int i6) {
        long j6;
        long j7;
        Z.o oVar2;
        float f7;
        float f8;
        g0.S s6;
        int i7;
        Z.o oVar3;
        float f9;
        float f10;
        g0.S s7;
        long j8;
        int i8;
        c0372q.Z(-1364277227);
        int i9 = i5 | 438;
        if ((i5 & 3072) == 0) {
            i9 = i5 | 1462;
        }
        if ((i5 & 24576) == 0) {
            if ((i6 & 16) == 0) {
                j6 = j5;
                if (c0372q.f(j6)) {
                    i8 = 16384;
                    i9 |= i8;
                }
            } else {
                j6 = j5;
            }
            i8 = 8192;
            i9 |= i8;
        } else {
            j6 = j5;
        }
        if ((i9 & 9363) == 9362 && c0372q.D()) {
            c0372q.S();
            f9 = f5;
            f10 = f6;
            s7 = s5;
            j8 = j6;
            oVar3 = oVar;
        } else {
            c0372q.U();
            if ((i5 & 1) == 0 || c0372q.B()) {
                Z.l lVar = Z.l.f7932b;
                float f11 = M.j.f5143b;
                float f12 = M.j.f5142a;
                B.d dVar = ((C0225a1) c0372q.l(AbstractC0228b1.f3872a)).f3865e;
                int i10 = i9 & (-7169);
                if ((i6 & 16) != 0) {
                    j7 = AbstractC0293z.c(19, c0372q);
                    oVar2 = lVar;
                    f7 = f11;
                    f8 = f12;
                    s6 = dVar;
                    i7 = i9 & (-64513);
                } else {
                    j7 = j6;
                    oVar2 = lVar;
                    f7 = f11;
                    f8 = f12;
                    s6 = dVar;
                    i7 = i10;
                }
            } else {
                c0372q.S();
                i7 = i9 & (-7169);
                if ((i6 & 16) != 0) {
                    i7 = i9 & (-64513);
                }
                oVar2 = oVar;
                f7 = f5;
                f8 = f6;
                s6 = s5;
                j7 = j6;
            }
            c0372q.r();
            String b5 = L.u.b(R.string.m3c_bottom_sheet_drag_handle_description, c0372q);
            Z.o l5 = androidx.compose.foundation.layout.a.l(oVar2, 0.0f, AbstractC0237e1.f3912a, 1);
            boolean g5 = c0372q.g(b5);
            Object N4 = c0372q.N();
            if (g5 || N4 == C0364m.f5651a) {
                N4 = new F0.k(b5, 2);
                c0372q.h0(N4);
            }
            H1.a(F0.j.a(l5, false, (B3.c) N4), s6, j7, 0L, 0.0f, V.f.b(-1039573072, new C0256l(f7, f8), c0372q), c0372q, 12582912 | ((i7 >> 6) & 896), 120);
            oVar3 = oVar2;
            f9 = f7;
            f10 = f8;
            s7 = s6;
            j8 = j7;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0259m(this, oVar3, f9, f10, s7, j8, i5, i6);
        }
    }
}
