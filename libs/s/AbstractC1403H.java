package s;

import e4.AbstractC0691c;
import java.util.List;
import s0.AbstractC1480o;
import s0.C1465B;
import s0.C1473h;
import s0.C1481p;
import s3.InterfaceC1488d;

/* renamed from: s.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1403H {

    /* renamed from: a, reason: collision with root package name */
    public static final float f14276a = ((float) 0.125d) / 18;

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b5, code lost:
    
        if ((!f0.C0699c.b(s0.AbstractC1480o.h(r7, true), 0)) != false) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r15v5, types: [C3.v, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0057 -> B:10:0x005a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(long r12, s0.z r14, s3.InterfaceC1488d r15) {
        /*
            boolean r0 = r15 instanceof s.C1458x
            if (r0 == 0) goto L13
            r0 = r15
            s.x r0 = (s.C1458x) r0
            int r1 = r0.f14563q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14563q = r1
            goto L18
        L13:
            s.x r0 = new s.x
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f14562p
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14563q
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            C3.v r12 = r0.f14561o
            s0.z r13 = r0.f14560n
            e3.d.a0(r15)
            r14 = r13
            goto L5a
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L35:
            e3.d.a0(r15)
            s0.B r15 = r14.f14681r
            s0.h r15 = r15.f14598F
            boolean r15 = g(r15, r12)
            if (r15 == 0) goto L43
            return r4
        L43:
            C3.v r15 = new C3.v
            r15.<init>()
            r15.f1300n = r12
            r12 = r15
        L4b:
            r0.f14560n = r14
            r0.f14561o = r12
            r0.f14563q = r3
            s0.i r13 = s0.EnumC1474i.f14627o
            java.lang.Object r15 = r14.c(r13, r0)
            if (r15 != r1) goto L5a
            return r1
        L5a:
            s0.h r15 = (s0.C1473h) r15
            java.util.List r13 = r15.f14623a
            int r2 = r13.size()
            r5 = 0
            r6 = r5
        L64:
            if (r6 >= r2) goto L7b
            java.lang.Object r7 = r13.get(r6)
            r8 = r7
            s0.q r8 = (s0.q) r8
            long r8 = r8.f14638a
            long r10 = r12.f1300n
            boolean r8 = s0.C1481p.a(r8, r10)
            if (r8 == 0) goto L78
            goto L7c
        L78:
            int r6 = r6 + 1
            goto L64
        L7b:
            r7 = r4
        L7c:
            s0.q r7 = (s0.q) r7
            if (r7 != 0) goto L82
            r7 = r4
            goto Lb7
        L82:
            boolean r13 = s0.AbstractC1480o.c(r7)
            if (r13 == 0) goto Laa
            java.util.List r13 = r15.f14623a
            int r15 = r13.size()
        L8e:
            if (r5 >= r15) goto L9f
            java.lang.Object r2 = r13.get(r5)
            r6 = r2
            s0.q r6 = (s0.q) r6
            boolean r6 = r6.f14641d
            if (r6 == 0) goto L9c
            goto La0
        L9c:
            int r5 = r5 + 1
            goto L8e
        L9f:
            r2 = r4
        La0:
            s0.q r2 = (s0.q) r2
            if (r2 != 0) goto La5
            goto Lb7
        La5:
            long r5 = r2.f14638a
            r12.f1300n = r5
            goto L4b
        Laa:
            long r5 = s0.AbstractC1480o.h(r7, r3)
            r8 = 0
            boolean r13 = f0.C0699c.b(r5, r8)
            r13 = r13 ^ r3
            if (r13 == 0) goto L4b
        Lb7:
            if (r7 == 0) goto Lc0
            boolean r12 = r7.b()
            if (r12 != 0) goto Lc0
            r4 = r7
        Lc0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: s.AbstractC1403H.a(long, s0.z, s3.d):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r10v1, types: [C3.v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v2, types: [C3.v] */
    /* JADX WARN: Type inference failed for: r10v4, types: [C3.v] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [s3.d, s.y] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r5v1, types: [s0.z] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2, types: [s0.z] */
    /* JADX WARN: Type inference failed for: r5v4, types: [s0.z] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0139 -> B:11:0x013d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(s0.z r17, long r18, int r20, C.C0093p0 r21, s3.InterfaceC1488d r22) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.AbstractC1403H.b(s0.z, long, int, C.p0, s3.d):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r12v8, types: [C3.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v4, types: [C3.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(long r9, s0.z r11, s3.InterfaceC1488d r12) {
        /*
            boolean r0 = r12 instanceof s.C1462z
            if (r0 == 0) goto L13
            r0 = r12
            s.z r0 = (s.C1462z) r0
            int r1 = r0.f14586q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14586q = r1
            goto L18
        L13:
            s.z r0 = new s.z
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f14585p
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14586q
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            C3.w r9 = r0.f14584o
            s0.q r10 = r0.f14583n
            e3.d.a0(r12)     // Catch: s0.C1475j -> L90
            goto L99
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L35:
            e3.d.a0(r12)
            s0.B r12 = r11.f14681r
            s0.h r12 = r12.f14598F
            boolean r12 = g(r12, r9)
            if (r12 == 0) goto L43
            return r4
        L43:
            s0.B r12 = r11.f14681r
            s0.h r12 = r12.f14598F
            java.util.List r12 = r12.f14623a
            int r2 = r12.size()
            r5 = 0
        L4e:
            if (r5 >= r2) goto L63
            java.lang.Object r6 = r12.get(r5)
            r7 = r6
            s0.q r7 = (s0.q) r7
            long r7 = r7.f14638a
            boolean r7 = s0.C1481p.a(r7, r9)
            if (r7 == 0) goto L60
            goto L64
        L60:
            int r5 = r5 + 1
            goto L4e
        L63:
            r6 = r4
        L64:
            r10 = r6
            s0.q r10 = (s0.q) r10
            if (r10 != 0) goto L6a
            return r4
        L6a:
            C3.w r9 = new C3.w
            r9.<init>()
            C3.w r12 = new C3.w
            r12.<init>()
            r12.f1301n = r10
            z0.O0 r2 = r11.g()
            long r5 = r2.c()
            s.A r2 = new s.A     // Catch: s0.C1475j -> L90
            r2.<init>(r12, r9, r4)     // Catch: s0.C1475j -> L90
            r0.f14583n = r10     // Catch: s0.C1475j -> L90
            r0.f14584o = r9     // Catch: s0.C1475j -> L90
            r0.f14586q = r3     // Catch: s0.C1475j -> L90
            java.lang.Object r9 = r11.i(r5, r2, r0)     // Catch: s0.C1475j -> L90
            if (r9 != r1) goto L99
            return r1
        L90:
            java.lang.Object r9 = r9.f1301n
            s0.q r9 = (s0.q) r9
            if (r9 != 0) goto L98
            r4 = r10
            goto L99
        L98:
            r4 = r9
        L99:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: s.AbstractC1403H.c(long, s0.z, s3.d):java.lang.Object");
    }

    public static Object d(C1465B c1465b, B3.a aVar, B3.a aVar2, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        Object n5 = AbstractC0691c.n(c1465b, new C1400E(C1423f.f14446q, eVar, aVar, aVar2, null), interfaceC1488d);
        return n5 == t3.a.f14864n ? n5 : o3.z.f13166a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0042 -> B:10:0x0045). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(s0.z r4, long r5, B3.c r7, s3.InterfaceC1488d r8) {
        /*
            boolean r0 = r8 instanceof s.C1401F
            if (r0 == 0) goto L13
            r0 = r8
            s.F r0 = (s.C1401F) r0
            int r1 = r0.f14253q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14253q = r1
            goto L18
        L13:
            s.F r0 = new s.F
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f14252p
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f14253q
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            B3.c r4 = r0.f14251o
            s0.z r5 = r0.f14250n
            e3.d.a0(r8)
            r7 = r4
            r4 = r5
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            e3.d.a0(r8)
        L38:
            r0.f14250n = r4
            r0.f14251o = r7
            r0.f14253q = r3
            java.lang.Object r8 = a(r5, r4, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            s0.q r8 = (s0.q) r8
            if (r8 != 0) goto L4c
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4c:
            boolean r5 = s0.AbstractC1480o.c(r8)
            if (r5 == 0) goto L55
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L55:
            r7.invoke(r8)
            long r5 = r8.f14638a
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: s.AbstractC1403H.e(s0.z, long, B3.c, s3.d):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f9, code lost:
    
        if ((!((r8 != null ? r8 == s.EnumC1418c0.f14418n ? f0.C0699c.e(r0) : f0.C0699c.d(r0) : f0.C0699c.c(r0)) == 0.0f)) != false) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:39:0x00b5, B:51:0x00d8], limit reached: 72 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [C3.v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3, types: [B3.c] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r1v2, types: [s.G] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0079 -> B:10:0x007f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(s0.z r18, long r19, s.C1399D r21, s3.InterfaceC1488d r22) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.AbstractC1403H.f(s0.z, long, s.D, s3.d):java.lang.Object");
    }

    public static final boolean g(C1473h c1473h, long j5) {
        Object obj;
        List list = c1473h.f14623a;
        int size = list.size();
        boolean z4 = false;
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i5);
            if (C1481p.a(((s0.q) obj).f14638a, j5)) {
                break;
            }
            i5++;
        }
        s0.q qVar = (s0.q) obj;
        if (qVar != null && qVar.f14641d) {
            z4 = true;
        }
        return true ^ z4;
    }

    public static final float h(z0.O0 o02, int i5) {
        return AbstractC1480o.e(i5, 2) ? o02.d() * f14276a : o02.d();
    }
}
