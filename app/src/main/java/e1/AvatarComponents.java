/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】头像组件集合
 * 【判断依据】界面文案 "头像"
 * 【重命名】e1.AbstractC0672c → e1.AvatarComponents（语义推断，非原始命名）
 */
package e1;

import B1.s;
import B2.C0054s;
import K.O1;
import K.P;
import L2.t;
import N.AbstractC0371p0;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.C0389z;
import N.G;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.V;
import Q1.K;
import T0.k;
import Z.o;
import a.AbstractC0474a;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.view.View;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.liuli.music.R;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.UserPlaylist;
import d.F;
import e.AbstractC0652e;
import e.C0648a;
import e.C0649b;
import e.C0654g;
import e1.AvatarComponents;
import e3.f;
import f0.AbstractC0697a;
import f1.AbstractC0703a;
import g.InterfaceC0720h;
import g0.C0743u;
import g0.L;
import i3.ServiceLocator;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k3.C0911a;
import k3.C0913c;
import k3.PlaylistDetailScreen;
import l0.AbstractC0944b;
import l1.C0945a;
import l3.C0959a0;
import l3.C0970l;
import l3.C0976s;
import m3.C1086h1;
import m3.BackgroundSettingsSection;
import m3.C1139z1;
import m3.H;
import n3.AppTheme;
import n3.C1159d;
import o3.j;
import o3.p;
import p.AbstractC1232A;
import p.AbstractC1244d;
import p3.AbstractC1307o;
import q.AbstractC1356z;
import q.C1344m;
import q.r0;
import q.s0;
import q.t0;
import q.u0;
import s.EnumC1418c0;
import s.InterfaceC1461y0;
import s.Z;
import s3.C1486b;
import s3.C1494j;
import s3.InterfaceC1491g;
import s3.InterfaceC1492h;
import s3.InterfaceC1493i;
import u.h;
import u.l;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.AbstractC1573t;
import v.C1575v;
import w0.C1641k;
import w0.InterfaceC1616J;
import w3.AbstractC1679a;
import x0.C1732g;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;
import z0.AbstractC1819g0;

/* renamed from: e1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AvatarComponents {
    public static final o A(o oVar, InterfaceC1461y0 interfaceC1461y0, EnumC1418c0 enumC1418c0, boolean z4, boolean z5, Z z6, l lVar, y.o oVar2, C0372q c0372q, int i5) {
        u0 u0Var;
        y.o oVar3 = (i5 & 64) != 0 ? null : oVar2;
        Context context = (Context) c0372q.l(AndroidCompositionLocals_androidKt.f8490b);
        s0 s0Var = (s0) c0372q.l(t0.f13898a);
        if (s0Var != null) {
            c0372q.X(1586021609);
            boolean g5 = c0372q.g(context) | c0372q.g(s0Var);
            Object N4 = c0372q.N();
            if (g5 || N4 == C0364m.f5651a) {
                N4 = new C1344m(context, s0Var);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            u0Var = (C1344m) N4;
        } else {
            c0372q.X(1586120933);
            c0372q.q(false);
            u0Var = r0.f13881p;
        }
        EnumC1418c0 enumC1418c02 = EnumC1418c0.f14418n;
        o i6 = oVar.i(enumC1418c0 == enumC1418c02 ? AbstractC1356z.f13931c : AbstractC1356z.f13930b).i(u0Var.e());
        boolean z7 = !z5;
        if (((k) c0372q.l(AbstractC1819g0.f17541l)) == k.f7206o && enumC1418c0 != enumC1418c02) {
            z7 = z5;
        }
        return androidx.compose.foundation.gestures.a.b(i6, interfaceC1461y0, enumC1418c0, u0Var, z4, z7, z6, lVar, oVar3);
    }

    public static void B(K k5) {
        k5.t(3);
        k5.t(8);
        boolean h5 = k5.h();
        boolean h6 = k5.h();
        if (h5) {
            k5.t(5);
        }
        if (h6) {
            k5.t(6);
        }
    }

    public static void C(K k5) {
        int i5;
        int i6 = k5.i(2);
        if (i6 == 0) {
            k5.t(6);
            return;
        }
        int y2 = y(k5, 5, 8, 16) + 1;
        if (i6 == 1) {
            k5.t(y2 * 7);
            return;
        }
        if (i6 == 2) {
            boolean h5 = k5.h();
            int i7 = h5 ? 1 : 5;
            int i8 = h5 ? 7 : 5;
            int i9 = h5 ? 8 : 6;
            int i10 = 0;
            while (i10 < y2) {
                if (k5.h()) {
                    k5.t(7);
                    i5 = 0;
                } else {
                    if (k5.i(2) == 3 && k5.i(i8) * i7 != 0) {
                        k5.s();
                    }
                    i5 = k5.i(i9) * i7;
                    if (i5 != 0 && i5 != 180) {
                        k5.s();
                    }
                    k5.s();
                }
                if (i5 != 0 && i5 != 180 && k5.h()) {
                    i10++;
                }
                i10++;
            }
        }
    }

    public static final void a(final String str, final int i5, C0372q c0372q, final int i6) {
        int i7;
        c0372q.Z(-2024484456);
        if ((i6 & 6) == 0) {
            i7 = (c0372q.g(str) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= c0372q.e(i5) ? 32 : 16;
        }
        if ((i7 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            Object g5 = AbstractC1244d.g(AbstractC1244d.p("ring", c0372q, 0), 0.0f, 360.0f, AbstractC1244d.o(AbstractC1244d.r(7000, 0, AbstractC1232A.f13176b, 2), 0, 0L, 6), "angle", c0372q, 29112, 0);
            Z.l lVar = Z.l.f7932b;
            o k5 = androidx.compose.foundation.layout.d.k(lVar, i5 + 8);
            InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7912r, false);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            o d5 = Z.a.d(c0372q, k5);
            InterfaceC1757j.f17178l.getClass();
            B3.a aVar = C1756i.f17171b;
            if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(aVar);
            } else {
                c0372q.k0();
            }
            C0346d.Y(C1756i.f17174e, c0372q, e5);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i8))) {
                AbstractC0703a.l(i8, c0372q, i8, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            FillElement fillElement = androidx.compose.foundation.layout.d.f8355c;
            B.d dVar = B.e.f338a;
            AbstractC1569o.a(androidx.compose.foundation.a.a(AbstractC0474a.n(fillElement, dVar), F.E(AbstractC1307o.W(new C0743u(L.c(1432150502)), new C0743u(C0743u.c(0.22f, c1159d.f12769b)), new C0743u(C0743u.f9686f)), 0L, 0.0f, 14), null, 6), c0372q, 0);
            o k6 = androidx.compose.foundation.layout.d.k(lVar, i5);
            c0372q.X(1811421453);
            boolean g6 = c0372q.g(g5) | c0372q.g(c1159d);
            Object N4 = c0372q.N();
            if (g6 || N4 == C0364m.f5651a) {
                N4 = new O3.d(g5, 16, c1159d);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            f.a(k6, (B3.c) N4, c0372q, 0);
            AbstractC0944b N5 = m4.d.N(R.drawable.avatar_default_celadon, c0372q);
            t.b(str != null ? new File(str) : null, "头像", e3.d.D(AbstractC0474a.n(androidx.compose.foundation.layout.d.k(lVar, i5 - 6), dVar), (float) 2.2d, c1159d.f12777j, dVar), N5, N5, N5, null, null, C1641k.f16074a, c0372q, 48, 6, 64448);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: m3.t1
                @Override // B3.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int c02 = C0346d.c0(i6 | 1);
                    AvatarComponents.a(str, i5, (C0372q) obj, c02);
                    return o3.z.f13166a;
                }
            };
        }
    }

    public static final long b(float f5, float f6) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32);
        int i5 = AbstractC0697a.f9510b;
        return floatToRawIntBits;
    }

    public static final void c(B3.a aVar, C0372q c0372q, int i5) {
        int i6;
        int i7 = 0;
        c0372q.Z(1144894668);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(aVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            AbstractC0371p0 abstractC0371p0 = AndroidCompositionLocals_androidKt.f8490b;
            Object obj = (Context) c0372q.l(abstractC0371p0);
            AppSettings value = ServiceLocator.i().getValue();
            c0372q.X(-1323902820);
            Object N4 = c0372q.N();
            Object obj2 = C0364m.f5651a;
            V v4 = V.f5595s;
            if (N4 == obj2) {
                N4 = C0346d.Q(value.getNickname(), v4);
                c0372q.h0(N4);
            }
            InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) N4;
            Object c5 = s.c(-1323901027, c0372q, false);
            if (c5 == obj2) {
                c5 = C0346d.Q(value.getSignature(), v4);
                c0372q.h0(c5);
            }
            InterfaceC0341a0 interfaceC0341a02 = (InterfaceC0341a0) c5;
            Object c6 = s.c(-1323899137, c0372q, false);
            if (c6 == obj2) {
                c6 = C0346d.Q(Integer.valueOf(value.getBannerIndex()), v4);
                c0372q.h0(c6);
            }
            InterfaceC0341a0 interfaceC0341a03 = (InterfaceC0341a0) c6;
            Object c7 = s.c(-1323897186, c0372q, false);
            if (c7 == obj2) {
                c7 = C0346d.Q(value.getAvatarPath(), v4);
                c0372q.h0(c7);
            }
            InterfaceC0341a0 interfaceC0341a04 = (InterfaceC0341a0) c7;
            c0372q.q(false);
            Object dVar = new h.d(i7);
            c0372q.X(-1323892400);
            boolean i8 = c0372q.i(obj);
            Object N5 = c0372q.N();
            if (i8 || N5 == obj2) {
                N5 = new O3.d(obj, 15, interfaceC0341a04);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            c0372q.Y(-1408504823);
            C0346d.U(dVar, c0372q);
            Object U4 = C0346d.U((B3.c) N5, c0372q);
            Object obj3 = (String) AbstractC0474a.E(new Object[0], null, C0649b.f9177p, c0372q, 3072, 6);
            C0389z c0389z = AbstractC0652e.f9183a;
            c0372q.Y(1418020823);
            InterfaceC0720h interfaceC0720h = (InterfaceC0720h) c0372q.l(AbstractC0652e.f9183a);
            if (interfaceC0720h == null) {
                Object obj4 = (Context) c0372q.l(abstractC0371p0);
                while (true) {
                    if (!(obj4 instanceof ContextWrapper)) {
                        obj4 = null;
                        break;
                    } else if (obj4 instanceof InterfaceC0720h) {
                        break;
                    } else {
                        obj4 = ((ContextWrapper) obj4).getBaseContext();
                    }
                }
                interfaceC0720h = (InterfaceC0720h) obj4;
            }
            c0372q.q(false);
            if (interfaceC0720h == null) {
                throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner".toString());
            }
            d.l lVar = (d.l) interfaceC0720h;
            c0372q.Y(-1672765924);
            Object N6 = c0372q.N();
            if (N6 == obj2) {
                N6 = new Object();
                c0372q.h0(N6);
            }
            C0648a c0648a = (C0648a) N6;
            c0372q.q(false);
            c0372q.Y(-1672765850);
            Object N7 = c0372q.N();
            if (N7 == obj2) {
                N7 = new C0654g(c0648a);
                c0372q.h0(N7);
            }
            C0654g c0654g = (C0654g) N7;
            c0372q.q(false);
            c0372q.Y(-1672765582);
            boolean g5 = c0372q.g(c0648a);
            Object obj5 = lVar.f9113v;
            boolean g6 = g5 | c0372q.g(obj5) | c0372q.g(obj3) | c0372q.g(dVar) | c0372q.g(U4);
            Object N8 = c0372q.N();
            if (g6 || N8 == obj2) {
                N8 = new C0054s(c0648a, obj5, obj3, dVar, U4, 4);
                c0372q.h0(N8);
            }
            B3.c cVar = (B3.c) N8;
            c0372q.q(false);
            boolean g7 = c0372q.g(obj3) | c0372q.g(obj5) | c0372q.g(dVar);
            Object N9 = c0372q.N();
            if (g7 || N9 == obj2) {
                N9 = new G(cVar);
                c0372q.h0(N9);
            }
            c0372q.q(false);
            P.a(aVar, V.f.b(729524612, new BackgroundSettingsSection(aVar, interfaceC0341a0, interfaceC0341a02, interfaceC0341a03, interfaceC0341a04, c1159d), c0372q), null, V.f.b(-1243640766, new C0959a0(aVar, 3, c1159d), c0372q), null, H.f11999c, V.f.b(91578463, new BackgroundSettingsSection(c1159d, c0654g, interfaceC0341a04, interfaceC0341a0, interfaceC0341a02, interfaceC0341a03), c0372q), null, 0L, 0L, 0L, 0L, 0.0f, null, c0372q, (i6 & 14) | 1772592, 0);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0913c(aVar, i5, 8);
        }
    }

    public static final void d(o oVar, C0372q c0372q, int i5) {
        c0372q.Z(-1675015872);
        int i6 = (i5 & 6) == 0 ? (c0372q.g(oVar) ? 4 : 2) | i5 : i5;
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            Object g5 = AbstractC1244d.g(AbstractC1244d.p("petals", c0372q, 0), 0.0f, 1.0f, AbstractC1244d.o(AbstractC1244d.r(9000, 0, AbstractC1232A.f13176b, 2), 0, 0L, 6), "p", c0372q, 29112, 0);
            c0372q.X(2091420839);
            Object N4 = c0372q.N();
            Object obj = C0364m.f5651a;
            Object obj2 = N4;
            if (N4 == obj) {
                ArrayList arrayList = new ArrayList(9);
                for (int i7 = 0; i7 < 9; i7++) {
                    float f5 = i7;
                    arrayList.add(new p(Float.valueOf(((0.113f * f5) + 0.05f) % 1.0f), Float.valueOf((f5 * 0.37f) % 1.0f), Float.valueOf(((i7 % 3) * 0.25f) + 0.6f)));
                }
                c0372q.h0(arrayList);
                obj2 = arrayList;
            }
            Object obj3 = (List) obj2;
            c0372q.q(false);
            c0372q.X(2091425201);
            boolean i8 = c0372q.i(obj3) | c0372q.g(g5);
            Object N5 = c0372q.N();
            if (i8 || N5 == obj) {
                N5 = new O3.d(obj3, 17, g5);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            f.a(oVar, (B3.c) N5, c0372q, i6 & 14);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0976s(oVar, i5, 1);
        }
    }

    public static final void e(UserPlaylist userPlaylist, B3.a aVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(695936474);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(userPlaylist) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(aVar) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            float f5 = 16;
            e3.d.i(e3.d.F(androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.d.d(Z.l.f7932b, 1.0f), f5, 5), true, aVar), B.e.b(f5), false, null, V.f.b(-968171933, new PlaylistDetailScreen(userPlaylist, 11, (C1159d) c0372q.l(AppTheme.f12781b)), c0372q), c0372q, 24576, 12);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0911a(userPlaylist, aVar, i5, 6);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v40 ??, still in use, count: 1, list:
          (r1v40 ?? I:java.lang.Object) from 0x03a8: INVOKE (r40v0 ?? I:N.q), (r1v40 ?? I:java.lang.Object) VIRTUAL call: N.q.h0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:34)
        */
    public static final void f(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v40 ??, still in use, count: 1, list:
          (r1v40 ?? I:java.lang.Object) from 0x03a8: INVOKE (r40v0 ?? I:N.q), (r1v40 ?? I:java.lang.Object) VIRTUAL call: N.q.h0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r39v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:237)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    public static final void g(InterfaceC0341a0 interfaceC0341a0, boolean z4) {
        interfaceC0341a0.setValue(Boolean.valueOf(z4));
    }

    public static final void h(String str, String str2, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-1986340439);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(str) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(str2) ? 32 : 16;
        }
        int i7 = i6;
        if ((i7 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            C1159d c1159d = (C1159d) c0372q.l(AppTheme.f12781b);
            Z.e eVar = Z.b.f7905A;
            Z.l lVar = Z.l.f7932b;
            C1575v a5 = AbstractC1573t.a(AbstractC1564j.f15676c, eVar, c0372q, 48);
            int i8 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            o d5 = Z.a.d(c0372q, lVar);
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
            O1.b(str, null, c1159d.f12771d, E3.a.V(18), null, M0.k.f5264u, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, (i7 & 14) | 199680, 0, 131026);
            O1.b(str2, null, c1159d.f12773f, E3.a.V(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, ((i7 >> 3) & 14) | 3072, 0, 131058);
            c0372q.q(true);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C1086h1(i5, 1, str, str2);
        }
    }

    public static final void i(int i5, C0372q c0372q) {
        c0372q.Z(-437271340);
        if (i5 == 0 && c0372q.D()) {
            c0372q.S();
        } else {
            AbstractC1569o.a(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.d.f(androidx.compose.foundation.layout.d.n(Z.l.f7932b, 1), 24), C0743u.c(0.45f, ((C1159d) c0372q.l(AppTheme.f12781b)).f12776i), L.f9599a), c0372q, 0);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0970l(i5, 16);
        }
    }

    public static final void j(final int i5, final String str, final String str2, final o oVar, final B3.a aVar, C0372q c0372q, final int i6) {
        int i7;
        c0372q.Z(-29501265);
        if ((i6 & 6) == 0) {
            i7 = (c0372q.e(i5) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= c0372q.g(str) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= c0372q.g(str2) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= c0372q.g(oVar) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= c0372q.i(aVar) ? 16384 : 8192;
        }
        if ((i7 & 9363) == 9362 && c0372q.D()) {
            c0372q.S();
        } else {
            e3.d.i(e3.d.F(androidx.compose.foundation.layout.d.f(oVar, 72), true, aVar), null, false, null, V.f.b(-1706023930, new C1139z1(i5, str, (C1159d) c0372q.l(AppTheme.f12781b), str2), c0372q), c0372q, 24576, 14);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: m3.u1
                @Override // B3.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    AvatarComponents.j(i5, str, str2, oVar, aVar, (C0372q) obj, C0346d.c0(i6 | 1));
                    return o3.z.f13166a;
                }
            };
        }
    }

    public static void k(Throwable th, Throwable th2) {
        C3.l.f(th, "<this>");
        C3.l.f(th2, "exception");
        if (th != th2) {
            Integer num = x3.a.f16769a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = AbstractC1679a.f16521a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0023, code lost:
    
        if (r1 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0017, code lost:
    
        r3 = r3 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0014, code lost:
    
        if (r6 == false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int l(int r3, int r4, int r5, boolean r6) {
        /*
            r0 = 0
            if (r4 < r5) goto L9
            if (r6 == 0) goto L6
            goto L28
        L6:
            int r0 = r5 - r4
            goto L28
        L9:
            r1 = r6 ^ 1
            if (r1 == 0) goto L10
            if (r4 > r3) goto L1a
            goto L14
        L10:
            int r2 = r5 - r4
            if (r2 <= r3) goto L1a
        L14:
            if (r6 == 0) goto L17
            goto L18
        L17:
            int r3 = r3 - r4
        L18:
            r0 = r3
            goto L28
        L1a:
            if (r6 == 0) goto L1f
            if (r4 > r3) goto L26
            goto L23
        L1f:
            int r6 = r5 - r4
            if (r6 <= r3) goto L26
        L23:
            if (r1 == 0) goto L17
            goto L18
        L26:
            if (r1 == 0) goto L6
        L28:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e1.AvatarComponents.l(int, int, int, boolean):int");
    }

    public static final Bundle m(j... jVarArr) {
        Bundle bundle = new Bundle(jVarArr.length);
        for (j jVar : jVarArr) {
            String str = (String) jVar.f13145n;
            Object obj = jVar.f13146o;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                C3.l.c(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                AbstractC0670a.a(bundle, str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
                }
                AbstractC0670a.b(bundle, str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static final InterfaceC0341a0 n(l lVar, C0372q c0372q, int i5) {
        Object N4 = c0372q.N();
        V v4 = C0364m.f5651a;
        if (N4 == v4) {
            N4 = C0346d.Q(Boolean.FALSE, V.f5595s);
            c0372q.h0(N4);
        }
        InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) N4;
        boolean z4 = (((i5 & 14) ^ 6) > 4 && c0372q.g(lVar)) || (i5 & 6) == 4;
        Object N5 = c0372q.N();
        if (z4 || N5 == v4) {
            N5 = new h(lVar, interfaceC0341a0, null);
            c0372q.h0(N5);
        }
        C0346d.e((B3.e) N5, c0372q, lVar);
        return interfaceC0341a0;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static e4.p p(javax.net.ssl.SSLSession r6) {
        /*
            p3.v r0 = p3.C1314v.f13647n
            java.lang.String r1 = r6.getCipherSuite()
            if (r1 == 0) goto L7e
            java.lang.String r2 = "TLS_NULL_WITH_NULL_NULL"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L12
            r2 = 1
            goto L18
        L12:
            java.lang.String r2 = "SSL_NULL_WITH_NULL_NULL"
            boolean r2 = r1.equals(r2)
        L18:
            if (r2 != 0) goto L72
            e4.b r2 = e4.j.f9377b
            e4.j r1 = r2.c(r1)
            java.lang.String r2 = r6.getProtocol()
            if (r2 == 0) goto L66
            java.lang.String r3 = "NONE"
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L5e
            e4.G r2 = e4.l.A(r2)
            java.security.cert.Certificate[] r3 = r6.getPeerCertificates()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L42
            if (r3 == 0) goto L42
            int r4 = r3.length     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L42
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L42
            java.util.List r3 = f4.b.l(r3)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> L42
            goto L43
        L42:
            r3 = r0
        L43:
            e4.p r4 = new e4.p
            java.security.cert.Certificate[] r6 = r6.getLocalCertificates()
            if (r6 == 0) goto L54
            int r0 = r6.length
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r0)
            java.util.List r0 = f4.b.l(r6)
        L54:
            e4.o r6 = new e4.o
            r5 = 0
            r6.<init>(r5, r3)
            r4.<init>(r2, r1, r0, r6)
            return r4
        L5e:
            java.io.IOException r6 = new java.io.IOException
            java.lang.String r0 = "tlsVersion == NONE"
            r6.<init>(r0)
            throw r6
        L66:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "tlsVersion == null"
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        L72:
            java.io.IOException r6 = new java.io.IOException
            java.lang.String r0 = "cipherSuite == "
            java.lang.String r0 = r0.concat(r1)
            r6.<init>(r0)
            throw r6
        L7e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "cipherSuite == null"
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: e1.AvatarComponents.p(javax.net.ssl.SSLSession):e4.p");
    }

    public static InterfaceC1491g q(InterfaceC1491g interfaceC1491g, InterfaceC1492h interfaceC1492h) {
        C3.l.f(interfaceC1492h, "key");
        if (C3.l.a(interfaceC1491g.getKey(), interfaceC1492h)) {
            return interfaceC1491g;
        }
        return null;
    }

    public static Set s() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (invoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) invoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public static final C0945a t(View view) {
        C0945a c0945a = (C0945a) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (c0945a != null) {
            return c0945a;
        }
        C0945a c0945a2 = new C0945a();
        view.setTag(R.id.pooling_container_listener_holder_tag, c0945a2);
        return c0945a2;
    }

    public static String u(h.c cVar) {
        C3.l.f(cVar, "input");
        if (cVar instanceof h.b) {
            return "image/*";
        }
        if (cVar instanceof h.a) {
            return null;
        }
        throw new RuntimeException();
    }

    public static int v(long j5) {
        return (int) (j5 ^ (j5 >>> 32));
    }

    public static InterfaceC1493i w(InterfaceC1491g interfaceC1491g, InterfaceC1492h interfaceC1492h) {
        C3.l.f(interfaceC1492h, "key");
        return C3.l.a(interfaceC1491g.getKey(), interfaceC1492h) ? C1494j.f14697n : interfaceC1491g;
    }

    public static InterfaceC1493i x(InterfaceC1491g interfaceC1491g, InterfaceC1493i interfaceC1493i) {
        C3.l.f(interfaceC1493i, "context");
        return interfaceC1493i == C1494j.f14697n ? interfaceC1491g : (InterfaceC1493i) interfaceC1493i.f(interfaceC1491g, C1486b.f14691q);
    }

    public static int y(K k5, int i5, int i6, int i7) {
        x1.c.d(Math.max(Math.max(i5, i6), i7) <= 31);
        int i8 = (1 << i5) - 1;
        int i9 = (1 << i6) - 1;
        e3.d.I(e3.d.I(i8, i9), 1 << i7);
        if (k5.b() < i5) {
            return -1;
        }
        int i10 = k5.i(i5);
        if (i10 != i8) {
            return i10;
        }
        if (k5.b() < i6) {
            return -1;
        }
        int i11 = k5.i(i6);
        int i12 = i10 + i11;
        if (i11 != i9) {
            return i12;
        }
        if (k5.b() < i7) {
            return -1;
        }
        return i12 + k5.i(i7);
    }

    public abstract boolean o(C1732g c1732g);

    public abstract Object r(C1732g c1732g);

    public abstract void z();
}
