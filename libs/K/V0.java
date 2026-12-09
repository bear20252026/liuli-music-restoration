package K;

import N.C0364m;
import N.C0372q;
import N.C0374r0;
import e4.AbstractC0691c;
import f0.C0702f;
import i0.C0815h;
import i0.InterfaceC0811d;
import p.C1270v;

/* loaded from: classes.dex */
public abstract class V0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f3827a;

    /* renamed from: b, reason: collision with root package name */
    public static final Z.o f3828b;

    /* renamed from: c, reason: collision with root package name */
    public static final float f3829c = 240;

    /* renamed from: d, reason: collision with root package name */
    public static final float f3830d;

    /* renamed from: e, reason: collision with root package name */
    public static final float f3831e;

    /* renamed from: f, reason: collision with root package name */
    public static final C1270v f3832f;

    static {
        float f5 = 10;
        f3827a = f5;
        f3828b = androidx.compose.foundation.layout.a.l(F0.j.a(androidx.compose.ui.layout.a.b(Z.l.f7932b, R0.f3775p), true, C0282u.f4187u), 0.0f, f5, 1);
        float f6 = M.h.f5135c;
        f3830d = f6;
        f3831e = M.h.f5136d - (f6 * 2);
        new C1270v(0.2f, 0.0f, 0.8f);
        new C1270v(0.4f, 0.0f, 1.0f);
        new C1270v(0.0f, 0.0f, 0.65f);
        new C1270v(0.1f, 0.0f, 0.45f);
        f3832f = new C1270v(0.4f, 0.0f, 0.2f);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v10 ??, still in use, count: 1, list:
          (r1v10 ?? I:java.lang.Object) from 0x0175: INVOKE (r33v0 ?? I:N.q), (r1v10 ?? I:java.lang.Object) VIRTUAL call: N.q.h0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:34)
        */
    public static final void a(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v10 ??, still in use, count: 1, list:
          (r1v10 ?? I:java.lang.Object) from 0x0175: INVOKE (r33v0 ?? I:N.q), (r1v10 ?? I:java.lang.Object) VIRTUAL call: N.q.h0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r24v0 ??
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

    /* JADX WARN: Code restructure failed: missing block: B:47:0x01d4, code lost:
    
        if (r36.f(r30) != false) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(Z.o r29, long r30, float r32, long r33, int r35, N.C0372q r36, int r37) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K.V0.b(Z.o, long, float, long, int, N.q, int):void");
    }

    public static final void c(B3.a aVar, Z.o oVar, long j5, long j6, int i5, float f5, B3.c cVar, C0372q c0372q, int i6) {
        int i7;
        B3.c cVar2;
        float f6;
        int i8;
        int i9;
        Z.o oVar2;
        B3.c cVar3;
        B3.c cVar4;
        int i10;
        float f7;
        c0372q.Z(-339970038);
        if ((i6 & 6) == 0) {
            i7 = (c0372q.i(aVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= c0372q.g(oVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= c0372q.f(j5) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= c0372q.f(j6) ? 2048 : 1024;
        }
        int i11 = 221184 | i7;
        if ((1572864 & i6) == 0) {
            i11 = 745472 | i7;
        }
        if ((599187 & i11) == 599186 && c0372q.D()) {
            c0372q.S();
            i10 = i5;
            f7 = f5;
            cVar4 = cVar;
        } else {
            c0372q.U();
            int i12 = i6 & 1;
            Object obj = C0364m.f5651a;
            if (i12 == 0 || c0372q.B()) {
                int i13 = L0.f3705a;
                float f8 = L0.f3709e;
                boolean z4 = ((((i11 & 896) ^ 384) > 256 && c0372q.f(j5)) || (i11 & 384) == 256) | ((i11 & 57344) == 16384);
                Object N4 = c0372q.N();
                if (z4 || N4 == obj) {
                    N4 = new S0(j5, i13);
                    c0372q.h0(N4);
                }
                cVar2 = (B3.c) N4;
                f6 = f8;
                i8 = i13;
                i9 = i11 & (-3670017);
            } else {
                c0372q.S();
                i9 = i11 & (-3670017);
                i8 = i5;
                f6 = f5;
                cVar2 = cVar;
            }
            c0372q.r();
            boolean z5 = (i9 & 14) == 4;
            Object N5 = c0372q.N();
            if (z5 || N5 == obj) {
                N5 = new C0263n0(aVar, 3);
                c0372q.h0(N5);
            }
            B3.a aVar2 = (B3.a) N5;
            Z.o i14 = oVar.i(f3828b);
            boolean g5 = c0372q.g(aVar2);
            Object N6 = c0372q.N();
            if (g5 || N6 == obj) {
                N6 = new F0.r(aVar2, 6);
                c0372q.h0(N6);
            }
            Z.o l5 = androidx.compose.foundation.layout.d.l(F0.j.a(i14, true, (B3.c) N6), f3829c, f3830d);
            boolean g6 = ((i9 & 57344) == 16384) | ((458752 & i9) == 131072) | c0372q.g(aVar2) | ((((i9 & 7168) ^ 3072) > 2048 && c0372q.f(j6)) || (i9 & 3072) == 2048) | ((((i9 & 896) ^ 384) > 256 && c0372q.f(j5)) || (i9 & 384) == 256) | c0372q.g(cVar2);
            Object N7 = c0372q.N();
            if (g6 || N7 == obj) {
                oVar2 = l5;
                cVar3 = cVar2;
                Object t02 = new T0(i8, f6, aVar2, j6, j5, cVar3);
                c0372q.h0(t02);
                N7 = t02;
            } else {
                oVar2 = l5;
                cVar3 = cVar2;
            }
            e3.f.a(oVar2, (B3.c) N7, c0372q, 0);
            cVar4 = cVar3;
            i10 = i8;
            f7 = f6;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new U0(aVar, oVar, j5, j6, i10, f7, cVar4, i6);
        }
    }

    public static final void d(InterfaceC0811d interfaceC0811d, float f5, float f6, long j5, float f7, int i5) {
        float d5 = C0702f.d(interfaceC0811d.d());
        float b5 = C0702f.b(interfaceC0811d.d());
        float f8 = 2;
        float f9 = b5 / f8;
        boolean z4 = interfaceC0811d.getLayoutDirection() == T0.k.f7205n;
        float f10 = (z4 ? f5 : 1.0f - f6) * d5;
        float f11 = (z4 ? f6 : 1.0f - f5) * d5;
        if (g0.L.s(i5, 0) || b5 > d5) {
            interfaceC0811d.I(j5, e3.d.r(f10, f9), e3.d.r(f11, f9), f7, (r22 & 16) != 0 ? 0 : 0, 1.0f, null, 3);
            return;
        }
        float f12 = f7 / f8;
        H3.a aVar = new H3.a(f12, d5 - f12);
        float floatValue = ((Number) m4.d.t(Float.valueOf(f10), aVar)).floatValue();
        float floatValue2 = ((Number) m4.d.t(Float.valueOf(f11), aVar)).floatValue();
        if (Math.abs(f6 - f5) > 0.0f) {
            interfaceC0811d.I(j5, e3.d.r(floatValue, f9), e3.d.r(floatValue2, f9), f7, (r22 & 16) != 0 ? 0 : i5, 1.0f, null, 3);
        }
    }

    public static final void e(InterfaceC0811d interfaceC0811d, float f5, float f6, long j5, C0815h c0815h) {
        float f7 = 2;
        float f8 = c0815h.f9979a / f7;
        float d5 = C0702f.d(interfaceC0811d.d()) - (f7 * f8);
        interfaceC0811d.o0(j5, f5, f6, e3.d.r(f8, f8), AbstractC0691c.i(d5, d5), 1.0f, c0815h, null, 3);
    }
}
