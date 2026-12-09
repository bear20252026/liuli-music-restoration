package C;

import G.InterfaceC0184m;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import a.AbstractC0474a;
import v.AbstractC1557c;

/* renamed from: C.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0070e {

    /* renamed from: a, reason: collision with root package name */
    public static final float f855a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f856b;

    static {
        float f5 = 25;
        f855a = f5;
        f856b = (f5 * 2.0f) / 2.4142137f;
    }

    public static final void a(InterfaceC0184m interfaceC0184m, Z.o oVar, long j5, C0372q c0372q, int i5) {
        int i6;
        int i7;
        c0372q.Z(1776202187);
        if ((i5 & 6) == 0) {
            i6 = ((i5 & 8) == 0 ? c0372q.g(interfaceC0184m) : c0372q.i(interfaceC0184m) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(oVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            c0372q.U();
            if ((i5 & 1) == 0 || c0372q.B()) {
                i7 = i6 & (-897);
                j5 = 9205357640488583168L;
            } else {
                c0372q.S();
                i7 = i6 & (-897);
            }
            c0372q.r();
            int i8 = i7 & 14;
            boolean z4 = i8 == 4 || ((i7 & 8) != 0 && c0372q.i(interfaceC0184m));
            Object N4 = c0372q.N();
            if (z4 || N4 == C0364m.f5651a) {
                N4 = new B2.b0(1, interfaceC0184m);
                c0372q.h0(N4);
            }
            AbstractC0474a.b(interfaceC0184m, Z.b.f7909o, V.f.b(-1653527038, new L.H(2, j5, F0.j.a(oVar, false, (B3.c) N4)), c0372q), c0372q, i8 | 432);
        }
        long j6 = j5;
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new L.D(interfaceC0184m, oVar, j6, i5);
        }
    }

    public static final void b(Z.o oVar, C0372q c0372q, int i5, int i6) {
        int i7;
        c0372q.Z(694251107);
        int i8 = i6 & 1;
        if (i8 != 0) {
            i7 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i7 = (c0372q.g(oVar) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i7 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            if (i8 != 0) {
                oVar = Z.l.f7932b;
            }
            AbstractC1557c.b(c0372q, Z.a.b(androidx.compose.foundation.layout.d.l(oVar, f856b, f855a), C0068d.f851p));
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0062a(oVar, i5, i6);
        }
    }
}
