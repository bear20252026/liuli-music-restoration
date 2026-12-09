/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】下载任务列表
 * 【判断依据】界面文案 "下载任务" "完成 · " "失败"
 * 【原始类名】e3.f
 */
package e3;

import B1.s;
import B2.C;
import C.C0086m;
import C3.l;
import G.C0182k;
import K.C0250j;
import K.O1;
import K3.v;
import M0.k;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.U0;
import Z.o;
import a.AbstractC0474a;
import androidx.compose.foundation.layout.FillElement;
import androidx.lifecycle.O;
import com.liuli.music.data.DlState;
import com.liuli.music.data.DownloadTask;
import d.F;
import e1.AvatarComponents;
import e4.PlaylistImportScreen;
import e4.y;
import f0.C0699c;
import f0.C0700d;
import f0.C0702f;
import f1.AbstractC0703a;
import g0.C0743u;
import i0.InterfaceC0811d;
import i3.ServiceLocator;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.RoundingMode;
import java.net.ProtocolException;
import java.net.Socket;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.logging.Logger;
import k3.MainScreen;
import k3.UiActionDispatcher;
import k3.C0935y;
import k3.w0;
import k3.x0;
import l3.C0964f;
import l3.C0969k;
import l3.C0970l;
import m3.K;
import n2.C1146a;
import n2.InterfaceC1149d;
import n3.AppTheme;
import n3.C1159d;
import o.AbstractC1186Z;
import p.AbstractC1244d;
import p.AbstractC1250g;
import p.C1251g0;
import p.C1272x;
import p.L0;
import p3.AbstractC1307o;
import r0.InterfaceC1378a;
import r4.A;
import r4.B;
import r4.C1387c;
import r4.C1388d;
import r4.G;
import r4.H;
import r4.J;
import r4.w;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1556b;
import v.C1558d;
import v.C1575v;
import v.L;
import v.P;
import v.Q;
import v.S;
import v.Y;
import v.a0;
import v3.C1592b;
import w0.InterfaceC1616J;
import x.C1687H;
import x.C1706g;
import y.C1736a;
import y.C1739d;
import y.C1740e;
import y.m;
import y.p;
import y.z;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;
import z0.AbstractC1819g0;

/* loaded from: classes.dex */
public abstract class f {
    public static final C1387c C(Socket socket) {
        Logger logger = w.f14187a;
        G g5 = new G(socket);
        OutputStream outputStream = socket.getOutputStream();
        l.e(outputStream, "getOutputStream(...)");
        return new C1387c(g5, 0, new C1387c(outputStream, 1, g5));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, r4.J] */
    public static final C1388d D(InputStream inputStream) {
        Logger logger = w.f14187a;
        l.f(inputStream, "<this>");
        return new C1388d(inputStream, (J) new Object());
    }

    public static final C1388d E(Socket socket) {
        Logger logger = w.f14187a;
        G g5 = new G(socket);
        InputStream inputStream = socket.getInputStream();
        l.e(inputStream, "getInputStream(...)");
        return new C1388d(g5, new C1388d(inputStream, g5));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005a A[LOOP:0: B:14:0x0054->B:16:0x005a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void F(n2.InterfaceC1149d r13, n2.l r14, x1.e r15) {
        /*
            long r0 = r14.f12745a
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 0
            if (r4 != 0) goto Le
            r4 = r5
            goto L27
        Le:
            int r4 = r13.h(r0)
            r6 = -1
            if (r4 != r6) goto L19
            int r4 = r13.w()
        L19:
            if (r4 <= 0) goto L27
            int r6 = r4 + (-1)
            long r6 = r13.m(r6)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 != 0) goto L27
            int r4 = r4 + (-1)
        L27:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L52
            int r2 = r13.w()
            if (r4 >= r2) goto L52
            java.util.List r7 = r13.t(r0)
            long r2 = r13.m(r4)
            boolean r6 = r7.isEmpty()
            if (r6 != 0) goto L52
            long r8 = r14.f12745a
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 >= 0) goto L52
            n2.a r12 = new n2.a
            long r10 = r2 - r8
            r6 = r12
            r6.<init>(r7, r8, r10)
            r15.b(r12)
            r2 = 1
            goto L53
        L52:
            r2 = r5
        L53:
            r3 = r4
        L54:
            int r6 = r13.w()
            if (r3 >= r6) goto L60
            w(r13, r3, r15)
            int r3 = r3 + 1
            goto L54
        L60:
            boolean r14 = r14.f12746b
            if (r14 == 0) goto L89
            if (r2 == 0) goto L68
            int r4 = r4 + (-1)
        L68:
            if (r5 >= r4) goto L70
            w(r13, r5, r15)
            int r5 = r5 + 1
            goto L68
        L70:
            if (r2 == 0) goto L89
            n2.a r14 = new n2.a
            java.util.List r7 = r13.t(r0)
            long r8 = r13.m(r4)
            long r2 = r13.m(r4)
            long r10 = r0 - r2
            r6 = r14
            r6.<init>(r7, r8, r10)
            r15.b(r14)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e3.f.F(n2.d, n2.l, x1.e):void");
    }

    public static final double G(long j5) {
        return ((j5 >>> 11) * 2048) + (j5 & 2047);
    }

    public static final void a(o oVar, B3.c cVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-932836462);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(oVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(cVar) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            AbstractC1557c.b(c0372q, androidx.compose.ui.draw.a.a(oVar, cVar));
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0086m(oVar, cVar, i5, 8);
        }
    }

    public static final void b(int i5, C0372q c0372q) {
        c0372q.Z(1492957824);
        if (i5 == 0 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            w0 w0Var = (w0) c0372q.l(x0.f10956a);
            Object w4 = C0346d.w(ServiceLocator.c().getTasks(), c0372q);
            Object w5 = C0346d.w(ServiceLocator.f().getData(), c0372q);
            Z.l lVar = Z.l.f7932b;
            FillElement fillElement = androidx.compose.foundation.layout.d.f8355c;
            WeakHashMap weakHashMap = Y.f15622v;
            o a5 = a0.a(fillElement, C1556b.e(c0372q).f15628f);
            C1575v a6 = AbstractC1573t.a(AbstractC1564j.f15676c, Z.b.f7920z, c0372q, 0);
            int i6 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            o d5 = Z.a.d(c0372q, a5);
            InterfaceC1757j.f17178l.getClass();
            B3.a aVar = C1756i.f17171b;
            boolean z4 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C1755h c1755h = C1756i.f17174e;
            C0346d.Y(c1755h, c0372q, a6);
            C1755h c1755h2 = C1756i.f17173d;
            C0346d.Y(c1755h2, c0372q, n5);
            C1755h c1755h3 = C1756i.f17175f;
            if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q, i6, c1755h3);
            }
            C1755h c1755h4 = C1756i.f17172c;
            C0346d.Y(c1755h4, c0372q, d5);
            float f5 = 4;
            o k5 = androidx.compose.foundation.layout.a.k(lVar, f5, f5);
            Q a7 = P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            o d6 = Z.a.d(c0372q, k5);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h, c0372q, a7);
            C0346d.Y(c1755h2, c0372q, n6);
            if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h3);
            }
            C0346d.Y(c1755h4, c0372q, d6);
            c0372q.X(-68978628);
            boolean i8 = c0372q.i(w0Var);
            Object N4 = c0372q.N();
            Object obj = C0364m.f5651a;
            if (i8 || N4 == obj) {
                N4 = new UiActionDispatcher(9, w0Var);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            K.P.c((B3.a) N4, null, false, null, null, V.f.b(656844457, new C0935y(c1159d, 14), c0372q), c0372q, 196608, 30);
            O1.b("下载任务", S.a(1.0f), c1159d.f12771d, E3.a.V(20), null, k.f5264u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 199686, 0, 131024);
            c0372q.X(-68970647);
            Object N5 = c0372q.N();
            if (N5 == obj) {
                N5 = new K2.e(19);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            K.P.c((B3.a) N5, null, false, null, null, V.f.b(1952019730, new C0935y(c1159d, 15), c0372q), c0372q, 196614, 30);
            c0372q.q(true);
            float f6 = 16;
            L c5 = androidx.compose.foundation.layout.a.c(f6, 0.0f, f6, ((T0.e) c0372q.l(MainScreen.f10702a)).f7195n + 24, 2);
            c0372q.X(-1471218586);
            boolean i9 = c0372q.i(w0Var) | c0372q.g(c1159d) | c0372q.g(w5) | c0372q.g(w4);
            Object N6 = c0372q.N();
            if (i9 || N6 == obj) {
                Object bVar = new com.liuli.music.data.source.b(w0Var, c1159d, w5, w4, 2);
                c0372q.h0(bVar);
                N6 = bVar;
            }
            c0372q.q(false);
            g.f(null, null, c5, false, null, null, null, false, (B3.c) N6, c0372q, 0, 251);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0970l(i5, 12);
        }
    }

    public static final void c(float f5, int i5, int i6, int i7, B3.c cVar, C0372q c0372q, V.a aVar, Z.f fVar, o oVar, InterfaceC1378a interfaceC1378a, t.g gVar, t.l lVar, L l5, C1739d c1739d, m mVar, boolean z4, boolean z5) {
        int i8;
        Z.f fVar2;
        InterfaceC1378a interfaceC1378a2;
        t.l lVar2;
        B3.c cVar2;
        int i9;
        int i10;
        boolean z6;
        boolean z7;
        o oVar2;
        t.g gVar2;
        int i11;
        t.l lVar3;
        B3.c cVar3;
        boolean z8;
        Z.f fVar3;
        InterfaceC1378a interfaceC1378a3;
        boolean z9;
        t.g gVar3;
        int i12;
        o oVar3;
        c0372q.Z(1870896258);
        if ((i6 & 6) == 0) {
            i8 = (c0372q.g(c1739d) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i13 = i8 | 48;
        if ((i6 & 384) == 0) {
            i13 |= c0372q.g(l5) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i13 |= c0372q.g(mVar) ? 2048 : 1024;
        }
        int i14 = i13 | 24576;
        if ((i6 & 196608) == 0) {
            i14 |= c0372q.d(f5) ? 131072 : 65536;
        }
        int i15 = 1572864 | i14;
        if ((12582912 & i6) == 0) {
            i15 = 5767168 | i14;
        }
        int i16 = 905969664 | i15;
        int i17 = i7 | 6;
        if ((i7 & 48) == 0) {
            i17 = i7 | 22;
        }
        int i18 = i17 | 384;
        if ((i7 & 3072) == 0) {
            i18 |= c0372q.i(aVar) ? 2048 : 1024;
        }
        if ((306783379 & i16) == 306783378 && (i18 & 1171) == 1170 && c0372q.D()) {
            c0372q.S();
            i12 = i5;
            cVar3 = cVar;
            fVar3 = fVar;
            oVar3 = oVar;
            interfaceC1378a3 = interfaceC1378a;
            gVar3 = gVar;
            lVar3 = lVar;
            z9 = z4;
            z8 = z5;
        } else {
            c0372q.U();
            if ((i6 & 1) == 0 || c0372q.B()) {
                Z.l lVar4 = Z.l.f7932b;
                fVar2 = Z.b.f7918x;
                int i19 = (i16 & 14) | 196608;
                Object zVar = new z();
                C1272x a5 = AbstractC1186Z.a(c0372q);
                Map map = L0.f13250a;
                C1251g0 q5 = AbstractC1244d.q(0.0f, 400.0f, Float.valueOf(1), 1);
                Object obj = (T0.b) c0372q.l(AbstractC1819g0.f17535f);
                T0.k kVar = (T0.k) c0372q.l(AbstractC1819g0.f17541l);
                boolean g5 = ((((i19 & 14) ^ 6) > 4 && c0372q.g(c1739d)) || (i19 & 6) == 4) | c0372q.g(a5) | c0372q.g(q5) | c0372q.g(zVar) | c0372q.g(obj) | c0372q.g(kVar);
                Object N4 = c0372q.N();
                Object obj2 = C0364m.f5651a;
                if (g5 || N4 == obj2) {
                    C c5 = new C(c1739d, new p(c1739d, kVar, 0.5f), zVar, 19);
                    float f6 = t.k.f14786a;
                    Object gVar4 = new t.g(c5, a5, q5);
                    c0372q.h0(gVar4);
                    N4 = gVar4;
                }
                t.g gVar5 = (t.g) N4;
                int i20 = (-29360129) & i16;
                int i21 = (i16 & 14) | 432;
                boolean z10 = (((i21 & 14) ^ 6) > 4 && c0372q.g(c1739d)) || (i21 & 6) == 4;
                Object N5 = c0372q.N();
                if (z10 || N5 == obj2) {
                    N5 = new C1736a(c1739d);
                    c0372q.h0(N5);
                }
                interfaceC1378a2 = (C1736a) N5;
                lVar2 = t.l.f14787a;
                cVar2 = null;
                i9 = i20;
                i10 = i18 & (-113);
                z6 = false;
                z7 = true;
                oVar2 = lVar4;
                gVar2 = gVar5;
                i11 = 0;
            } else {
                c0372q.S();
                cVar2 = cVar;
                fVar2 = fVar;
                oVar2 = oVar;
                gVar2 = gVar;
                lVar2 = lVar;
                z7 = z4;
                z6 = z5;
                i9 = i16 & (-29360129);
                i10 = i18 & (-113);
                i11 = i5;
                interfaceC1378a2 = interfaceC1378a;
            }
            c0372q.r();
            int i22 = i9 << 9;
            int i23 = i10 << 6;
            d.t(f5, i11, ((i9 >> 3) & 14) | 24576 | ((i9 << 3) & 112) | (i9 & 896) | ((i9 >> 18) & 7168) | ((i9 >> 6) & 3670016) | (i22 & 29360128) | (i22 & 234881024) | ((i9 << 18) & 1879048192), ((i10 << 3) & 112) | 384 | ((i9 >> 9) & 7168) | (57344 & i23) | (i23 & 458752), cVar2, c0372q, aVar, fVar2, oVar2, interfaceC1378a2, gVar2, lVar2, l5, c1739d, mVar, z6, z7);
            lVar3 = lVar2;
            cVar3 = cVar2;
            z8 = z6;
            fVar3 = fVar2;
            interfaceC1378a3 = interfaceC1378a2;
            z9 = z7;
            gVar3 = gVar2;
            i12 = i11;
            oVar3 = oVar2;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1740e(c1739d, oVar3, l5, mVar, i12, f5, fVar3, gVar3, z9, z8, cVar3, interfaceC1378a3, lVar3, aVar, i6, i7);
        }
    }

    public static final void d(I3.c cVar, o oVar, C1687H c1687h, B3.e eVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(2002163445);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(cVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(oVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.g(c1687h) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.i(eVar) ? 2048 : 1024;
        }
        if ((i6 & 1171) == 1170 && c0372q.D()) {
            c0372q.S();
        } else {
            PlaylistImportScreen.h(V.f.b(-1488997347, new androidx.compose.foundation.lazy.layout.b(c1687h, oVar, eVar, C0346d.U(cVar, c0372q)), c0372q), c0372q, 6);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0250j(cVar, oVar, c1687h, eVar, i5, 4);
        }
    }

    public static final void e(final boolean z4, final long j5, o oVar, C0372q c0372q, int i5) {
        int i6;
        o oVar2;
        c0372q.Z(-960240986);
        if ((i5 & 6) == 0) {
            i6 = i5 | (c0372q.h(z4) ? 4 : 2);
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.f(j5) ? 32 : 16;
        }
        int i7 = i6 | 384;
        if ((i7 & 147) == 146 && c0372q.D()) {
            c0372q.S();
            oVar2 = oVar;
        } else {
            Z.l lVar = Z.l.f7932b;
            p.J p4 = AbstractC1244d.p("bars", c0372q, 0);
            final p.G g5 = AbstractC1244d.g(p4, 0.3f, 1.0f, AbstractC1244d.o(AbstractC1244d.r(420, 0, null, 6), 2, 0L, 4), "a", c0372q, 29112, 0);
            final p.G g6 = AbstractC1244d.g(p4, 1.0f, 0.35f, AbstractC1244d.o(AbstractC1244d.r(520, 0, null, 6), 2, 0L, 4), "b", c0372q, 29112, 0);
            final p.G g7 = AbstractC1244d.g(p4, 0.5f, 0.9f, AbstractC1244d.o(AbstractC1244d.r(360, 0, null, 6), 2, 0L, 4), "c", c0372q, 29112, 0);
            o k5 = androidx.compose.foundation.layout.d.k(lVar, 16);
            c0372q.X(855001460);
            boolean g8 = ((i7 & 14) == 4) | c0372q.g(g5) | c0372q.g(g6) | c0372q.g(g7) | ((i7 & 112) == 32);
            Object N4 = c0372q.N();
            if (g8 || N4 == C0364m.f5651a) {
                Object obj = new B3.c() { // from class: l3.z0
                    @Override // B3.c
                    public final Object invoke(Object obj2) {
                        InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj2;
                        C3.l.f(interfaceC0811d, "$this$Canvas");
                        List W4 = z4 ? AbstractC1307o.W(Float.valueOf(((Number) g5.getValue()).floatValue()), Float.valueOf(((Number) g6.getValue()).floatValue()), Float.valueOf(((Number) g7.getValue()).floatValue())) : AbstractC1307o.W(Float.valueOf(0.3f), Float.valueOf(0.5f), Float.valueOf(0.3f));
                        float d5 = C0702f.d(interfaceC0811d.d()) / 5;
                        int i8 = 0;
                        for (Object obj3 : W4) {
                            int i9 = i8 + 1;
                            if (i8 < 0) {
                                AbstractC1307o.b0();
                                throw null;
                            }
                            float b5 = C0702f.b(interfaceC0811d.d()) * ((Number) obj3).floatValue();
                            float f5 = d5 / 2;
                            InterfaceC0811d.C0(interfaceC0811d, j5, e3.d.r(i8 * 2 * d5, C0702f.b(interfaceC0811d.d()) - b5), PlaylistImportScreen.i(d5, b5), AvatarComponents.b(f5, f5), 240);
                            i8 = i9;
                        }
                        return o3.z.f13166a;
                    }
                };
                c0372q.h0(obj);
                N4 = obj;
            }
            c0372q.q(false);
            a(k5, (B3.c) N4, c0372q, 0);
            oVar2 = lVar;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0969k(z4, j5, oVar2, i5);
        }
    }

    public static final C0700d f(long j5, long j6) {
        return new C0700d(C0699c.d(j5), C0699c.e(j5), C0702f.d(j6) + C0699c.d(j5), C0702f.b(j6) + C0699c.e(j5));
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(final com.liuli.music.data.Song r53, Z.o r54, final java.lang.Integer r55, boolean r56, boolean r57, boolean r58, boolean r59, B3.a r60, final B3.a r61, N.C0372q r62, final int r63, final int r64) {
        /*
            Method dump skipped, instructions count: 1396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e3.f.g(com.liuli.music.data.Song, Z.o, java.lang.Integer, boolean, boolean, boolean, boolean, B3.a, B3.a, N.q, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x011c, code lost:
    
        if (C3.l.a(r25.N(), java.lang.Integer.valueOf(r14)) == false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(final int r24, N.C0372q r25, final int r26) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e3.f.h(int, N.q, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public static final void i(final DownloadTask downloadTask, C0372q c0372q, int i5) {
        int i6;
        C1755h c1755h;
        C1761n c1761n;
        C1755h c1755h2;
        int i7;
        long d5;
        String concat;
        C1159d c1159d;
        ?? r12;
        c0372q.Z(-267269201);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(downloadTask) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d2 = (C1159d) c0372q.l(AppTheme.f12781b);
            U0 b5 = AbstractC1250g.b(downloadTask.getProgress(), null, "p", c0372q, 3072, 22);
            Z.l lVar = Z.l.f7932b;
            float f5 = 6;
            o a5 = androidx.compose.animation.b.a(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.d.d(lVar, 1.0f), 0.0f, f5, 1));
            C1558d c1558d = AbstractC1564j.f15676c;
            Z.e eVar = Z.b.f7920z;
            C1575v a6 = AbstractC1573t.a(c1558d, eVar, c0372q, 0);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            o d6 = Z.a.d(c0372q, a5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n2 = C1756i.f17171b;
            boolean z4 = c0372q.f5680a instanceof InterfaceC0348e;
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n2);
            } else {
                c0372q.k0();
            }
            C1755h c1755h3 = C1756i.f17174e;
            C0346d.Y(c1755h3, c0372q, a6);
            C1755h c1755h4 = C1756i.f17173d;
            C0346d.Y(c1755h4, c0372q, n5);
            C1755h c1755h5 = C1756i.f17175f;
            if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h5);
            }
            C1755h c1755h6 = C1756i.f17172c;
            C0346d.Y(c1755h6, c0372q, d6);
            Z.f fVar = Z.b.f7918x;
            C1556b c1556b = AbstractC1564j.f15674a;
            Q a7 = P.a(c1556b, fVar, c0372q, 48);
            int i9 = c0372q.f5679P;
            InterfaceC0365m0 n6 = c0372q.n();
            o d7 = Z.a.d(c0372q, lVar);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n2);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h3, c0372q, a7);
            C0346d.Y(c1755h4, c0372q, n6);
            if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i9))) {
                AbstractC0703a.l(i9, c0372q, i9, c1755h5);
            }
            C0346d.Y(c1755h6, c0372q, d7);
            d.y(downloadTask.getSong(), 44, null, null, 0, c0372q, 48, 28);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, 12));
            o a8 = S.a(1.0f);
            C1575v a9 = AbstractC1573t.a(c1558d, eVar, c0372q, 0);
            int i10 = c0372q.f5679P;
            InterfaceC0365m0 n7 = c0372q.n();
            o d8 = Z.a.d(c0372q, a8);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n2);
            } else {
                c0372q.k0();
            }
            C0346d.Y(c1755h3, c0372q, a9);
            C0346d.Y(c1755h4, c0372q, n7);
            if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i10))) {
                c1755h = c1755h5;
                AbstractC0703a.l(i10, c0372q, i10, c1755h);
            } else {
                c1755h = c1755h5;
            }
            C0346d.Y(c1755h6, c0372q, d8);
            C1755h c1755h7 = c1755h;
            O1.b(downloadTask.getSong().getTitle(), null, c1159d2.f12771d, E3.a.V(14), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c0372q, 3072, 3120, 120818);
            Q a10 = P.a(c1556b, fVar, c0372q, 48);
            int i11 = c0372q.f5679P;
            InterfaceC0365m0 n8 = c0372q.n();
            o d9 = Z.a.d(c0372q, lVar);
            if (!z4) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c1761n = c1761n2;
                c0372q.m(c1761n);
            } else {
                c1761n = c1761n2;
                c0372q.k0();
            }
            C0346d.Y(c1755h3, c0372q, a10);
            C0346d.Y(c1755h4, c0372q, n8);
            if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i11))) {
                c1755h2 = c1755h7;
                AbstractC0703a.l(i11, c0372q, i11, c1755h2);
            } else {
                c1755h2 = c1755h7;
            }
            C0346d.Y(c1755h6, c0372q, d9);
            d.x(downloadTask.getQuality().getLabel(), c1159d2.f12769b, false, c0372q, 0);
            DlState state = downloadTask.getState();
            int[] iArr = K.f12025a;
            int i12 = iArr[state.ordinal()];
            if (i12 != 1) {
                i7 = 2;
                d5 = i12 != 2 ? c1159d2.f12772e : g0.L.d(4294929259L);
            } else {
                i7 = 2;
                d5 = g0.L.d(4282242700L);
            }
            long j5 = d5;
            int i13 = iArr[downloadTask.getState().ordinal()];
            if (i13 == 1) {
                String result = downloadTask.getResult();
                if (result == null) {
                    result = "";
                }
                concat = "完成 · ".concat(result);
            } else if (i13 == i7) {
                concat = downloadTask.getError();
                if (concat == null) {
                    concat = "失败";
                }
            } else if (i13 == 3) {
                concat = s.g("下载中 ", (int) (downloadTask.getProgress() * 100), "%");
            } else {
                if (i13 != 4) {
                    throw new RuntimeException();
                }
                concat = "排队中";
            }
            C1755h c1755h8 = c1755h2;
            C1761n c1761n3 = c1761n;
            O1.b(concat, null, j5, E3.a.V(11), null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, null, c0372q, 3072, 3120, 120818);
            c0372q.q(true);
            c0372q.q(true);
            int i14 = iArr[downloadTask.getState().ordinal()];
            if (i14 != 1) {
                Object obj = C0364m.f5651a;
                if (i14 != 2) {
                    c0372q.X(-1691532751);
                    c0372q.X(-1691532156);
                    boolean i15 = c0372q.i(downloadTask);
                    Object N4 = c0372q.N();
                    if (i15 || N4 == obj) {
                        final int i16 = 1;
                        N4 = new B3.a() { // from class: m3.J
                            @Override // B3.a
                            public final Object a() {
                                switch (i16) {
                                    case 0:
                                        ServiceLocator.c().retry(downloadTask.getId());
                                        return o3.z.f13166a;
                                    default:
                                        ServiceLocator.c().cancel(downloadTask.getId());
                                        return o3.z.f13166a;
                                }
                            }
                        };
                        c0372q.h0(N4);
                    }
                    r12 = 0;
                    c0372q.q(false);
                    c1159d = c1159d2;
                    K.P.c((B3.a) N4, null, false, null, null, V.f.b(-460753353, new C0935y(c1159d, 17), c0372q), c0372q, 196608, 30);
                    c0372q.q(false);
                } else {
                    c1159d = c1159d2;
                    r12 = 0;
                    c0372q.X(-1691538226);
                    c0372q.X(-1691537629);
                    boolean i17 = c0372q.i(downloadTask);
                    Object N5 = c0372q.N();
                    if (i17 || N5 == obj) {
                        final int i18 = 0;
                        N5 = new B3.a() { // from class: m3.J
                            @Override // B3.a
                            public final Object a() {
                                switch (i18) {
                                    case 0:
                                        ServiceLocator.c().retry(downloadTask.getId());
                                        return o3.z.f13166a;
                                    default:
                                        ServiceLocator.c().cancel(downloadTask.getId());
                                        return o3.z.f13166a;
                                }
                            }
                        };
                        c0372q.h0(N5);
                    }
                    c0372q.q(false);
                    K.P.c((B3.a) N5, null, false, null, null, V.f.b(-1428398496, new C0935y(c1159d, 16), c0372q), c0372q, 196608, 30);
                    c0372q.q(false);
                }
            } else {
                c1159d = c1159d2;
                r12 = 0;
                c0372q.X(-1691533787);
                c0372q.q(false);
            }
            c0372q.q(true);
            c0372q.X(49493702);
            if (downloadTask.getState() == DlState.RUNNING || downloadTask.getState() == DlState.QUEUED) {
                AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.f(lVar, f5));
                float f6 = 4;
                o b6 = androidx.compose.foundation.a.b(AbstractC0474a.n(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(lVar, 1.0f), f6), B.e.a()), c1159d.f12775h, g0.L.f9599a);
                InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, r12);
                int i19 = c0372q.f5679P;
                InterfaceC0365m0 n9 = c0372q.n();
                o d10 = Z.a.d(c0372q, b6);
                if (!z4) {
                    C0346d.K();
                    throw null;
                }
                c0372q.b0();
                if (c0372q.f5678O) {
                    c0372q.m(c1761n3);
                } else {
                    c0372q.k0();
                }
                C0346d.Y(c1755h3, c0372q, e5);
                C0346d.Y(c1755h4, c0372q, n9);
                if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i19))) {
                    AbstractC0703a.l(i19, c0372q, i19, c1755h8);
                }
                C0346d.Y(c1755h6, c0372q, d10);
                AbstractC1569o.a(androidx.compose.foundation.a.a(AbstractC0474a.n(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.d(lVar, m4.d.p(((Number) b5.getValue()).floatValue(), 0.0f, 1.0f)), f6), B.e.a()), F.y(AbstractC1307o.W(new C0743u(c1159d.f12770c), new C0743u(c1159d.f12769b))), null, 6), c0372q, r12);
                c0372q.q(true);
            }
            c0372q.q(r12);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0964f(i5, 2, downloadTask);
        }
    }

    public static final int j(int i5, P.d dVar) {
        int i6 = dVar.f6367p - 1;
        int i7 = 0;
        while (i7 < i6) {
            int i8 = ((i6 - i7) / 2) + i7;
            Object[] objArr = dVar.f6365n;
            int i9 = ((C1706g) objArr[i8]).f16591a;
            if (i9 != i5) {
                if (i9 < i5) {
                    i7 = i8 + 1;
                    if (i5 < ((C1706g) objArr[i7]).f16591a) {
                    }
                } else {
                    i6 = i8 - 1;
                }
            }
            return i8;
        }
        return i7;
    }

    public static final boolean k(Object[] objArr, int i5, int i6, List list) {
        if (i6 != list.size()) {
            return false;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            if (!l.a(objArr[i5 + i7], list.get(i7))) {
                return false;
            }
        }
        return true;
    }

    public static final String l(Object[] objArr, int i5, int i6, Collection collection) {
        StringBuilder sb = new StringBuilder((i6 * 3) + 2);
        sb.append("[");
        for (int i7 = 0; i7 < i6; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i5 + i7];
            if (obj == collection) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String sb2 = sb.toString();
        l.e(sb2, "toString(...)");
        return sb2;
    }

    public static final A m(r4.F f5) {
        l.f(f5, "<this>");
        return new A(f5);
    }

    public static final B n(H h5) {
        l.f(h5, "<this>");
        return new B(h5);
    }

    public static void o(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static long p(long j5, long j6) {
        long j7 = j5 + j6;
        if (((j5 ^ j6) < 0) || ((j5 ^ j7) >= 0)) {
            return j7;
        }
        StringBuilder sb = new StringBuilder("overflow: checkedAdd(");
        sb.append(j5);
        sb.append(", ");
        throw new ArithmeticException(s.f(j6, ")", sb));
    }

    public static O q(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            l.e(newInstance, "{\n            modelClass…).newInstance()\n        }");
            return (O) newInstance;
        } catch (IllegalAccessException e5) {
            throw new RuntimeException("Cannot create an instance of " + cls, e5);
        } catch (InstantiationException e6) {
            throw new RuntimeException("Cannot create an instance of " + cls, e6);
        } catch (NoSuchMethodException e7) {
            throw new RuntimeException("Cannot create an instance of " + cls, e7);
        }
    }

    public static long r(long j5, long j6, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j7 = j5 / j6;
        long j8 = j5 - (j6 * j7);
        if (j8 == 0) {
            return j7;
        }
        int i5 = ((int) ((j5 ^ j6) >> 63)) | 1;
        switch (e.f9293a[roundingMode.ordinal()]) {
            case 1:
                if (j8 == 0) {
                    return j7;
                }
                throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
            case 2:
                return j7;
            case 3:
                if (i5 >= 0) {
                    return j7;
                }
                break;
            case 4:
                break;
            case AbstractC1557c.f15657f /* 5 */:
                if (i5 <= 0) {
                    return j7;
                }
                break;
            case AbstractC1557c.f15655d /* 6 */:
            case 7:
            case 8:
                long abs = Math.abs(j8);
                long abs2 = abs - (Math.abs(j6) - abs);
                if (abs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j7) == 0)) {
                        return j7;
                    }
                } else if (abs2 <= 0) {
                    return j7;
                }
                break;
            default:
                throw new AssertionError();
        }
        return j7 + i5;
    }

    public static final C1592b s(Enum[] enumArr) {
        l.f(enumArr, "entries");
        return new C1592b(enumArr);
    }

    public static long t(long j5, long j6) {
        g.u(j5, "a");
        g.u(j6, "b");
        if (j5 == 0) {
            return j6;
        }
        if (j6 == 0) {
            return j5;
        }
        int numberOfTrailingZeros = Long.numberOfTrailingZeros(j5);
        long j7 = j5 >> numberOfTrailingZeros;
        int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(j6);
        long j8 = j6 >> numberOfTrailingZeros2;
        while (j7 != j8) {
            long j9 = j7 - j8;
            long j10 = (j9 >> 63) & j9;
            long j11 = (j9 - j10) - j10;
            j8 += j10;
            j7 = j11 >> Long.numberOfTrailingZeros(j11);
        }
        return j7 << Math.min(numberOfTrailingZeros, numberOfTrailingZeros2);
    }

    public static y u(String str) {
        if (str.equals("http/1.0")) {
            return y.HTTP_1_0;
        }
        if (str.equals("http/1.1")) {
            return y.HTTP_1_1;
        }
        if (str.equals("h2_prior_knowledge")) {
            return y.H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals("h2")) {
            return y.HTTP_2;
        }
        if (str.equals("spdy/3.1")) {
            return y.SPDY_3;
        }
        if (str.equals("quic")) {
            return y.QUIC;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    public static final boolean v(AssertionError assertionError) {
        Logger logger = w.f14187a;
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? K3.o.l0(message, "getsockname failed") : false;
    }

    public static void w(InterfaceC1149d interfaceC1149d, int i5, x1.e eVar) {
        long m2 = interfaceC1149d.m(i5);
        List t4 = interfaceC1149d.t(m2);
        if (t4.isEmpty()) {
            return;
        }
        if (i5 == interfaceC1149d.w() - 1) {
            throw new IllegalStateException();
        }
        long m5 = interfaceC1149d.m(i5 + 1) - interfaceC1149d.m(i5);
        if (m5 > 0) {
            eVar.b(new C1146a(t4, m2, m5));
        }
    }

    public static C0182k x(String str) {
        int i5;
        String str2;
        l.f(str, "statusLine");
        boolean g02 = v.g0(false, str, "HTTP/1.");
        y yVar = y.HTTP_1_0;
        if (g02) {
            i5 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int charAt = str.charAt(7) - '0';
            if (charAt != 0) {
                if (charAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                yVar = y.HTTP_1_1;
            }
        } else {
            if (!v.g0(false, str, "ICY ")) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i5 = 4;
        }
        int i6 = i5 + 3;
        if (str.length() < i6) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            String substring = str.substring(i5, i6);
            l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            int parseInt = Integer.parseInt(substring);
            if (str.length() <= i6) {
                str2 = "";
            } else {
                if (str.charAt(i6) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                str2 = str.substring(i5 + 4);
                l.e(str2, "this as java.lang.String).substring(startIndex)");
            }
            return new C0182k(yVar, parseInt, str2, 8);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public static final void y(Object[] objArr, int i5, int i6) {
        l.f(objArr, "<this>");
        while (i5 < i6) {
            objArr[i5] = null;
            i5++;
        }
    }

    public static long z(long j5, long j6) {
        int numberOfLeadingZeros = Long.numberOfLeadingZeros(~j6) + Long.numberOfLeadingZeros(j6) + Long.numberOfLeadingZeros(~j5) + Long.numberOfLeadingZeros(j5);
        if (numberOfLeadingZeros > 65) {
            return j5 * j6;
        }
        long j7 = ((j5 ^ j6) >>> 63) + Long.MAX_VALUE;
        if ((numberOfLeadingZeros < 64) || ((j6 == Long.MIN_VALUE) & (j5 < 0))) {
            return j7;
        }
        long j8 = j5 * j6;
        return (j5 == 0 || j8 / j5 == j6) ? j8 : j7;
    }

    public abstract void A(boolean z4);

    public abstract void B(boolean z4);
}
