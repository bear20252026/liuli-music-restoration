package P;

import J3.l;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* loaded from: classes.dex */
public final class e extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public Object[] f6368o;

    /* renamed from: p, reason: collision with root package name */
    public long[] f6369p;

    /* renamed from: q, reason: collision with root package name */
    public int f6370q;

    /* renamed from: r, reason: collision with root package name */
    public int f6371r;

    /* renamed from: s, reason: collision with root package name */
    public int f6372s;

    /* renamed from: t, reason: collision with root package name */
    public int f6373t;

    /* renamed from: u, reason: collision with root package name */
    public long f6374u;

    /* renamed from: v, reason: collision with root package name */
    public int f6375v;

    /* renamed from: w, reason: collision with root package name */
    public /* synthetic */ Object f6376w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ f f6377x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f6377x = fVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        e eVar = new e(this.f6377x, interfaceC1488d);
        eVar.f6376w = obj;
        return eVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((l) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:14:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0051 -> B:6:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x006b -> B:5:0x008a). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = 1
            t3.a r2 = t3.a.f14864n
            int r3 = r0.f6375v
            r4 = 0
            r5 = 8
            if (r3 == 0) goto L2c
            if (r3 != r1) goto L24
            int r3 = r0.f6373t
            int r6 = r0.f6372s
            long r7 = r0.f6374u
            int r9 = r0.f6371r
            int r10 = r0.f6370q
            long[] r11 = r0.f6369p
            java.lang.Object[] r12 = r0.f6368o
            java.lang.Object r13 = r0.f6376w
            J3.l r13 = (J3.l) r13
            e3.d.a0(r21)
            goto L8a
        L24:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2c:
            e3.d.a0(r21)
            java.lang.Object r3 = r0.f6376w
            J3.l r3 = (J3.l) r3
            P.f r6 = r0.f6377x
            m.A r6 = r6.f6378n
            java.lang.Object[] r7 = r6.f11533b
            long[] r6 = r6.f11532a
            int r8 = r6.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L97
            r9 = r4
        L41:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L93
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r3
            r3 = r4
            r18 = r10
            r11 = r6
            r10 = r8
            r6 = r12
            r12 = r7
            r7 = r18
        L62:
            if (r3 >= r6) goto L8d
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r7
            r16 = 128(0x80, double:6.32E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L8a
            int r4 = r9 << 3
            int r4 = r4 + r3
            r4 = r12[r4]
            r0.f6376w = r13
            r0.f6368o = r12
            r0.f6369p = r11
            r0.f6370q = r10
            r0.f6371r = r9
            r0.f6374u = r7
            r0.f6372s = r6
            r0.f6373t = r3
            r0.f6375v = r1
            r13.d(r4, r0)
            t3.a r1 = t3.a.f14864n
            return r2
        L8a:
            long r7 = r7 >> r5
            int r3 = r3 + r1
            goto L62
        L8d:
            if (r6 != r5) goto L97
            r8 = r10
            r6 = r11
            r7 = r12
            r3 = r13
        L93:
            if (r9 == r8) goto L97
            int r9 = r9 + r1
            goto L41
        L97:
            o3.z r1 = o3.z.f13166a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: P.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
