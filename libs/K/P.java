package K;

import N.C0372q;
import N.C0374r0;

/* loaded from: classes.dex */
public abstract class P {

    /* renamed from: a, reason: collision with root package name */
    public static final C0288w0 f3756a = new C0288w0();

    /* renamed from: b, reason: collision with root package name */
    public static final J.h f3757b = new J.h(0.16f, 0.1f, 0.08f, 0.1f);

    public static final void a(B3.a aVar, V.a aVar2, Z.o oVar, B3.e eVar, B3.e eVar2, B3.e eVar3, B3.e eVar4, g0.S s5, long j5, long j6, long j7, long j8, float f5, W0.q qVar, C0372q c0372q, int i5, int i6) {
        int i7;
        int i8;
        float f6;
        g0.S s6;
        long j9;
        W0.q qVar2;
        B3.e eVar5;
        long j10;
        long j11;
        long j12;
        Z.o oVar2;
        int i9;
        Z.o oVar3;
        B3.e eVar6;
        g0.S s7;
        long j13;
        long j14;
        long j15;
        long j16;
        float f7;
        W0.q qVar3;
        c0372q.Z(-2081346864);
        if ((i5 & 6) == 0) {
            i7 = (c0372q.i(aVar) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= c0372q.i(aVar2) ? 32 : 16;
        }
        int i10 = i7 | 384;
        if ((i5 & 3072) == 0) {
            i10 |= c0372q.i(eVar) ? 2048 : 1024;
        }
        int i11 = i10 | 24576;
        if ((196608 & i5) == 0) {
            i11 |= c0372q.i(eVar3) ? 131072 : 65536;
        }
        if ((1572864 & i5) == 0) {
            i11 |= c0372q.i(eVar4) ? 1048576 : 524288;
        }
        if ((12582912 & i5) == 0) {
            i11 |= 4194304;
        }
        if ((100663296 & i5) == 0) {
            i11 |= 33554432;
        }
        if ((805306368 & i5) == 0) {
            i11 |= 268435456;
        }
        int i12 = (i6 & 6) == 0 ? i6 | 2 : i6;
        if ((i6 & 48) == 0) {
            i12 |= 16;
        }
        int i13 = i12 | 3456;
        if ((306783379 & i11) == 306783378 && (i13 & 1171) == 1170 && c0372q.D()) {
            c0372q.S();
            oVar3 = oVar;
            eVar6 = eVar2;
            s7 = s5;
            j13 = j5;
            j14 = j6;
            j15 = j7;
            j16 = j8;
            f7 = f5;
            qVar3 = qVar;
        } else {
            c0372q.U();
            if ((i5 & 1) == 0 || c0372q.B()) {
                Z.l lVar = Z.l.f7932b;
                float f8 = AbstractC0223a.f3858a;
                g0.S a5 = AbstractC0228b1.a(M.c.f5066a, c0372q);
                long c5 = AbstractC0293z.c(38, c0372q);
                long c6 = AbstractC0293z.c(M.c.f5071f, c0372q);
                long c7 = AbstractC0293z.c(M.c.f5067b, c0372q);
                long c8 = AbstractC0293z.c(M.c.f5069d, c0372q);
                i8 = i13 & (-127);
                f6 = AbstractC0223a.f3858a;
                s6 = a5;
                j9 = c5;
                qVar2 = new W0.q(7);
                eVar5 = null;
                j10 = c6;
                j11 = c7;
                j12 = c8;
                oVar2 = lVar;
                i9 = i11 & (-2143289345);
            } else {
                c0372q.S();
                i9 = i11 & (-2143289345);
                i8 = i13 & (-127);
                oVar2 = oVar;
                eVar5 = eVar2;
                s6 = s5;
                j9 = j5;
                j10 = j6;
                j11 = j7;
                j12 = j8;
                f6 = f5;
                qVar2 = qVar;
            }
            c0372q.r();
            AbstractC0253k.c(aVar, aVar2, oVar2, eVar, eVar5, eVar3, eVar4, s6, j9, j10, j11, j12, f6, qVar2, c0372q, i9 & 2147483646, i8 & 8190);
            oVar3 = oVar2;
            eVar6 = eVar5;
            s7 = s6;
            j13 = j9;
            j14 = j10;
            j15 = j11;
            j16 = j12;
            f7 = f6;
            qVar3 = qVar2;
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0247i(aVar, aVar2, oVar3, eVar, eVar6, eVar3, eVar4, s7, j13, j14, j15, j16, f7, qVar3, i5, i6, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0364  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(B3.a r34, Z.o r35, boolean r36, g0.S r37, K.C0265o r38, K.C0279t r39, q.C1351u r40, v.L r41, u.l r42, V.a r43, N.C0372q r44, int r45, int r46) {
        /*
            Method dump skipped, instructions count: 1018
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K.P.b(B3.a, Z.o, boolean, g0.S, K.o, K.t, q.u, v.L, u.l, V.a, N.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(B3.a r34, Z.o r35, boolean r36, K.H r37, u.l r38, V.a r39, N.C0372q r40, int r41, int r42) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K.P.c(B3.a, Z.o, boolean, K.H, u.l, V.a, N.q, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v29 ??, still in use, count: 1, list:
          (r0v29 ?? I:java.lang.Object) from 0x0193: INVOKE (r28v0 ?? I:N.q), (r0v29 ?? I:java.lang.Object) VIRTUAL call: N.q.h0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:34)
        */
    public static final void d(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v29 ??, still in use, count: 1, list:
          (r0v29 ?? I:java.lang.Object) from 0x0193: INVOKE (r28v0 ?? I:N.q), (r0v29 ?? I:java.lang.Object) VIRTUAL call: N.q.h0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(B3.a r25, Z.o r26, boolean r27, g0.S r28, K.C0265o r29, K.C0279t r30, q.C1351u r31, v.L r32, u.l r33, V.a r34, N.C0372q r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K.P.e(B3.a, Z.o, boolean, g0.S, K.o, K.t, q.u, v.L, u.l, V.a, N.q, int, int):void");
    }
}
