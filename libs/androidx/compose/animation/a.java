package androidx.compose.animation;

import B3.c;
import B3.f;
import C.I0;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0341a0;
import N.V;
import W1.d;
import Z.l;
import Z.o;
import o.C1171J;
import o.C1172K;
import o.C1189c;
import o.C1193g;
import o.C1194h;
import o.C1206t;
import o.EnumC1162A;
import p.v0;
import p.z0;

/* loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Code restructure failed: missing block: B:192:0x04be, code lost:
    
        if (r12 == r10) goto L241;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(p.v0 r36, B3.c r37, Z.o r38, o.C1171J r39, o.C1172K r40, B3.e r41, V.a r42, N.C0372q r43, int r44) {
        /*
            Method dump skipped, instructions count: 1476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.a.a(p.v0, B3.c, Z.o, o.J, o.K, B3.e, V.a, N.q, int):void");
    }

    public static final void b(boolean z4, o oVar, C1171J c1171j, C1172K c1172k, String str, V.a aVar, C0372q c0372q, int i5) {
        int i6;
        o oVar2;
        String str2;
        c0372q.Z(2088733774);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.h(z4) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        int i7 = i6 | 48;
        if ((i5 & 384) == 0) {
            i7 |= c0372q.g(c1171j) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= c0372q.g(c1172k) ? 2048 : 1024;
        }
        int i8 = i7 | 24576;
        if ((196608 & i5) == 0) {
            i8 |= c0372q.i(aVar) ? 131072 : 65536;
        }
        if ((74899 & i8) == 74898 && c0372q.D()) {
            c0372q.S();
            oVar2 = oVar;
            str2 = str;
        } else {
            l lVar = l.f7932b;
            int i9 = i8 << 3;
            d(z0.c(Boolean.valueOf(z4), "AnimatedVisibility", c0372q, (i8 & 14) | ((i8 >> 9) & 112)), C1189c.f12890q, lVar, c1171j, c1172k, aVar, c0372q, (i9 & 57344) | (i9 & 896) | 48 | (i9 & 7168) | (i8 & 458752));
            oVar2 = lVar;
            str2 = "AnimatedVisibility";
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1206t(z4, oVar2, c1171j, c1172k, str2, aVar, i5, 0);
        }
    }

    public static final void c(boolean z4, o oVar, C1171J c1171j, C1172K c1172k, String str, V.a aVar, C0372q c0372q, int i5) {
        int i6;
        o oVar2;
        String str2;
        c0372q.Z(1766503102);
        if ((i5 & 48) == 0) {
            i6 = (c0372q.h(z4) ? 32 : 16) | i5;
        } else {
            i6 = i5;
        }
        int i7 = i6 | 384;
        if ((i5 & 3072) == 0) {
            i7 |= c0372q.g(c1171j) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= c0372q.g(c1172k) ? 16384 : 8192;
        }
        int i8 = i7 | 196608;
        if ((1572864 & i5) == 0) {
            i8 |= c0372q.i(aVar) ? 1048576 : 524288;
        }
        if ((599185 & i8) == 599184 && c0372q.D()) {
            c0372q.S();
            oVar2 = oVar;
            str2 = str;
        } else {
            l lVar = l.f7932b;
            int i9 = i8 >> 3;
            d(z0.c(Boolean.valueOf(z4), "AnimatedVisibility", c0372q, (i9 & 14) | ((i8 >> 12) & 112)), C1189c.f12891r, lVar, c1171j, c1172k, aVar, c0372q, (i8 & 57344) | (i8 & 896) | 48 | (i8 & 7168) | (i9 & 458752));
            oVar2 = lVar;
            str2 = "AnimatedVisibility";
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1206t(z4, oVar2, c1171j, c1172k, str2, aVar, i5, 1);
        }
    }

    public static final void d(v0 v0Var, c cVar, o oVar, C1171J c1171j, C1172K c1172k, V.a aVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(429978603);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(v0Var) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(cVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.g(oVar) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.g(c1171j) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0372q.g(c1172k) ? 16384 : 8192;
        }
        if ((i5 & 196608) == 0) {
            i6 |= c0372q.i(aVar) ? 131072 : 65536;
        }
        if ((74899 & i6) == 74898 && c0372q.D()) {
            c0372q.S();
        } else {
            int i7 = i6 & 112;
            int i8 = i6 & 14;
            boolean z4 = (i7 == 32) | (i8 == 4);
            Object N4 = c0372q.N();
            if (z4 || N4 == C0364m.f5651a) {
                N4 = new I0(cVar, 4, v0Var);
                c0372q.h0(N4);
            }
            a(v0Var, cVar, androidx.compose.ui.layout.a.b(oVar, (f) N4), c1171j, c1172k, C1194h.f12927q, aVar, c0372q, i8 | 196608 | i7 | (i6 & 7168) | (57344 & i6) | ((i6 << 6) & 29360128));
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1193g(v0Var, cVar, oVar, c1171j, c1172k, aVar, i5);
        }
    }

    public static final EnumC1162A e(v0 v0Var, c cVar, Object obj, C0372q c0372q) {
        c0372q.T(v0Var, -902048200, null, 0);
        boolean g5 = v0Var.g();
        EnumC1162A enumC1162A = EnumC1162A.f12801n;
        EnumC1162A enumC1162A2 = EnumC1162A.f12803p;
        EnumC1162A enumC1162A3 = EnumC1162A.f12802o;
        d dVar = v0Var.f13531a;
        if (g5) {
            c0372q.X(2101296683);
            c0372q.q(false);
            if (((Boolean) cVar.invoke(obj)).booleanValue()) {
                enumC1162A = enumC1162A3;
            } else if (((Boolean) cVar.invoke(dVar.a())).booleanValue()) {
                enumC1162A = enumC1162A2;
            }
        } else {
            c0372q.X(2101530516);
            Object N4 = c0372q.N();
            if (N4 == C0364m.f5651a) {
                N4 = C0346d.Q(Boolean.FALSE, V.f5595s);
                c0372q.h0(N4);
            }
            InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) N4;
            if (((Boolean) cVar.invoke(dVar.a())).booleanValue()) {
                interfaceC0341a0.setValue(Boolean.TRUE);
            }
            if (((Boolean) cVar.invoke(obj)).booleanValue()) {
                enumC1162A = enumC1162A3;
            } else if (((Boolean) interfaceC0341a0.getValue()).booleanValue()) {
                enumC1162A = enumC1162A2;
            }
            c0372q.q(false);
        }
        c0372q.q(false);
        return enumC1162A;
    }
}
