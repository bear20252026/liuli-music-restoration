package androidx.compose.material3.internal;

import B3.e;
import L.C0324e;
import L.t;
import Z.o;
import o3.z;
import q.n0;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|23|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(B3.a r4, B3.e r5, s3.InterfaceC1488d r6) {
        /*
            boolean r0 = r6 instanceof L.C0325f
            if (r0 == 0) goto L13
            r0 = r6
            L.f r0 = (L.C0325f) r0
            int r1 = r0.f4778o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4778o = r1
            goto L18
        L13:
            L.f r0 = new L.f
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f4777n
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f4778o
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            e3.d.a0(r6)     // Catch: L.C0323d -> L41
            goto L41
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            e3.d.a0(r6)
            L.j r6 = new L.j     // Catch: L.C0323d -> L41
            r2 = 0
            r6.<init>(r4, r5, r2)     // Catch: L.C0323d -> L41
            r0.f4778o = r3     // Catch: L.C0323d -> L41
            java.lang.Object r4 = N3.AbstractC0419y.f(r6, r0)     // Catch: L.C0323d -> L41
            if (r4 != r1) goto L41
            goto L43
        L41:
            o3.z r1 = o3.z.f13166a
        L43:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.a.a(B3.a, B3.e, s3.d):java.lang.Object");
    }

    public static final Object b(t tVar, Object obj, float f5, InterfaceC1488d interfaceC1488d) {
        Object a5 = tVar.a(obj, n0.f13843n, new C0324e(tVar, f5, null), interfaceC1488d);
        return a5 == t3.a.f14864n ? a5 : z.f13166a;
    }

    public static final o c(o oVar, t tVar, e eVar) {
        return oVar.i(new DraggableAnchorsElement(tVar, eVar));
    }
}
