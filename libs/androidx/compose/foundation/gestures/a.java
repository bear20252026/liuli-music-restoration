package androidx.compose.foundation.gestures;

import Z.o;
import q.u0;
import s.C1430i0;
import s.C1432j0;
import s.C1434k0;
import s.EnumC1418c0;
import s.InterfaceC1421e;
import s.InterfaceC1461y0;
import s.Z;
import u.l;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1432j0 f8318a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final C1430i0 f8319b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final C1434k0 f8320c = new Object();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r14v2, types: [C3.t, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(s.F0 r11, long r12, s3.InterfaceC1488d r14) {
        /*
            boolean r0 = r14 instanceof s.C1436l0
            if (r0 == 0) goto L13
            r0 = r14
            s.l0 r0 = (s.C1436l0) r0
            int r1 = r0.f14497q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14497q = r1
            goto L18
        L13:
            s.l0 r0 = new s.l0
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f14496p
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14497q
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            C3.t r11 = r0.f14495o
            s.F0 r12 = r0.f14494n
            e3.d.a0(r14)
            r14 = r11
            r11 = r12
            goto L56
        L2d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L35:
            e3.d.a0(r14)
            C3.t r14 = new C3.t
            r14.<init>()
            q.n0 r2 = q.n0.f13843n
            s.m0 r10 = new s.m0
            r9 = 0
            r4 = r10
            r5 = r11
            r6 = r12
            r8 = r14
            r4.<init>(r5, r6, r8, r9)
            r0.f14494n = r11
            r0.f14495o = r14
            r0.f14497q = r3
            java.lang.Object r12 = r11.e(r2, r10, r0)
            if (r12 != r1) goto L56
            goto L61
        L56:
            float r12 = r14.f1298n
            long r11 = r11.g(r12)
            f0.c r1 = new f0.c
            r1.<init>(r11)
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.a.a(s.F0, long, s3.d):java.lang.Object");
    }

    public static final o b(o oVar, InterfaceC1461y0 interfaceC1461y0, EnumC1418c0 enumC1418c0, u0 u0Var, boolean z4, boolean z5, Z z6, l lVar, InterfaceC1421e interfaceC1421e) {
        return oVar.i(new ScrollableElement(u0Var, interfaceC1421e, z6, enumC1418c0, interfaceC1461y0, lVar, z4, z5));
    }
}
