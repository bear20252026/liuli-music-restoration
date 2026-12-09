package L2;

import K.C0263n0;
import N.C0346d;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import a.AbstractC0474a;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import coil.compose.ContentPainterElement;
import f1.AbstractC0703a;
import g0.C0730g;
import g0.C0735l;
import l0.AbstractC0944b;
import m0.C1025e;
import w0.InterfaceC1642l;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final s f4965a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final A f4966b = new Object();

    /* JADX WARN: Removed duplicated region for block: B:103:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01fd A[Catch: all -> 0x0206, TRY_ENTER, TryCatch #0 {all -> 0x0206, blocks: (B:96:0x01e8, B:99:0x01fd, B:100:0x0209), top: B:95:0x01e8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final L2.u r23, final java.lang.String r24, final Z.o r25, final B3.c r26, final L2.C r27, final Z.c r28, final w0.InterfaceC1642l r29, final float r30, final g0.C0735l r31, final int r32, final boolean r33, N.C0372q r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L2.t.a(L2.u, java.lang.String, Z.o, B3.c, L2.C, Z.c, w0.l, float, g0.l, int, boolean, N.q, int, int):void");
    }

    public static final void b(Object obj, String str, Z.o oVar, AbstractC0944b abstractC0944b, AbstractC0944b abstractC0944b2, AbstractC0944b abstractC0944b3, B3.c cVar, B3.c cVar2, InterfaceC1642l interfaceC1642l, C0372q c0372q, int i5, int i6, int i7) {
        int i8 = 0;
        c0372q.Y(1693837359);
        Object obj2 = null;
        AbstractC0944b abstractC0944b4 = (i7 & 8) != 0 ? null : abstractC0944b;
        AbstractC0944b abstractC0944b5 = (i7 & 16) != 0 ? null : abstractC0944b2;
        AbstractC0944b abstractC0944b6 = (i7 & 32) != 0 ? abstractC0944b5 : abstractC0944b3;
        B3.c cVar3 = (i7 & 128) != 0 ? null : cVar;
        B3.c cVar4 = (i7 & 256) != 0 ? null : cVar2;
        Z.g gVar = Z.b.f7912r;
        A a5 = f4966b;
        K2.l lVar = (K2.l) c0372q.l(B.f4894a);
        if (lVar == null) {
            lVar = K2.a.a((Context) c0372q.l(AndroidCompositionLocals_androidKt.f8490b));
        }
        int i9 = i5 << 3;
        int i10 = (i5 & 112) | 2392584 | (i9 & 7168) | (i9 & 29360128) | (i9 & 234881024) | (i9 & 1879048192);
        int i11 = i6 << 3;
        int i12 = ((i5 >> 27) & 14) | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (i11 & 458752) | (i11 & 3670016);
        c0372q.Y(-1481548872);
        u uVar = new u(obj, a5, lVar);
        W2.e eVar = E.f4902b;
        B3.c c5 = (abstractC0944b4 == null && abstractC0944b5 == null && abstractC0944b6 == null) ? r.f4949G : new C(abstractC0944b4, abstractC0944b6, abstractC0944b5, 1);
        int i13 = i12 << 15;
        a(uVar, str, oVar, c5, (cVar3 == null && cVar4 == null) ? null : new C(obj2, cVar3, cVar4, i8), gVar, interfaceC1642l, 1.0f, null, 1, true, c0372q, (i10 & 112) | ((i10 >> 3) & 896) | (i13 & 458752) | (i13 & 3670016) | (29360128 & i13) | (234881024 & i13) | (i13 & 1879048192), (i12 >> 15) & 14);
        c0372q.q(false);
        c0372q.q(false);
    }

    public static final void c(final Z.o oVar, final r rVar, final String str, final Z.c cVar, final InterfaceC1642l interfaceC1642l, final float f5, final C0735l c0735l, final boolean z4, C0372q c0372q, final int i5) {
        int i6;
        int i7 = 0;
        int i8 = 4;
        c0372q.Z(777774312);
        if ((i5 & 14) == 0) {
            i6 = (c0372q.g(oVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 112) == 0) {
            i6 |= c0372q.g(rVar) ? 32 : 16;
        }
        if ((i5 & 896) == 0) {
            i6 |= c0372q.g(str) ? 256 : 128;
        }
        if ((i5 & 7168) == 0) {
            i6 |= c0372q.g(cVar) ? 2048 : 1024;
        }
        if ((57344 & i5) == 0) {
            i6 |= c0372q.g(interfaceC1642l) ? 16384 : 8192;
        }
        if ((458752 & i5) == 0) {
            i6 |= c0372q.d(f5) ? 131072 : 65536;
        }
        if ((3670016 & i5) == 0) {
            i6 |= c0372q.g(c0735l) ? 1048576 : 524288;
        }
        if ((29360128 & i5) == 0) {
            i6 |= c0372q.h(z4) ? 8388608 : 4194304;
        }
        if ((i6 & 23967451) == 4793490 && c0372q.D()) {
            c0372q.S();
        } else {
            W2.e eVar = E.f4902b;
            Z.o a5 = str != null ? F0.j.a(oVar, false, new D(str, i7)) : oVar;
            if (z4) {
                a5 = AbstractC0474a.o(a5);
            }
            Z.o i9 = a5.i(new ContentPainterElement(rVar, cVar, interfaceC1642l, f5, c0735l));
            C0338d c0338d = C0338d.f4926a;
            c0372q.Y(544976794);
            int i10 = c0372q.f5679P;
            Z.o d5 = Z.a.d(c0372q, i9);
            InterfaceC0365m0 n5 = c0372q.n();
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            c0372q.Y(1405779621);
            if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(new C0263n0(c1761n, i8));
            } else {
                c0372q.k0();
            }
            C0346d.Y(C1756i.f17174e, c0372q, c0338d);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i10))) {
                AbstractC0703a.l(i10, c0372q, i10, c1755h);
            }
            B1.s.q(c0372q, true, false, false);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new B3.e() { // from class: L2.b
                @Override // B3.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    t.c(Z.o.this, rVar, str, cVar, interfaceC1642l, f5, c0735l, z4, (C0372q) obj, C0346d.c0(i5 | 1));
                    return o3.z.f13166a;
                }
            };
        }
    }

    public static void d(String str) {
        throw new IllegalArgumentException("Unsupported type: " + str + ". " + B1.s.i("If you wish to display this ", str, ", use androidx.compose.foundation.Image."));
    }

    public static final void e(V2.i iVar) {
        Object obj = iVar.f7442b;
        if (obj instanceof V2.h) {
            throw new IllegalArgumentException("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
        }
        if (obj instanceof C0730g) {
            d("ImageBitmap");
            throw null;
        }
        if (obj instanceof C1025e) {
            d("ImageVector");
            throw null;
        }
        if (obj instanceof AbstractC0944b) {
            d("Painter");
            throw null;
        }
        if (iVar.f7443c != null) {
            throw new IllegalArgumentException("request.target must be null.".toString());
        }
    }
}
