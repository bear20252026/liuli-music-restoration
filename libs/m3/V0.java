package m3;

import N3.InterfaceC0417w;
import p.C1242c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class V0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12204n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1077e1 f12205o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1242c f12206p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V0(C1077e1 c1077e1, C1242c c1242c, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12205o = c1077e1;
        this.f12206p = c1242c;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new V0(this.f12205o, this.f12206p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((V0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0068 A[RETURN] */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r11.f12204n
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            e3.d.a0(r12)
            goto L69
        L11:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L19:
            e3.d.a0(r12)
            goto L49
        L1d:
            e3.d.a0(r12)
            m3.e1 r12 = r11.f12205o
            boolean r1 = r12.f12354g
            if (r1 == 0) goto L69
            boolean r12 = r12.f12353f
            if (r12 == 0) goto L69
            java.lang.Float r6 = new java.lang.Float
            r12 = 1068037571(0x3fa8f5c3, float:1.32)
            r6.<init>(r12)
            r12 = 6
            r1 = 120(0x78, float:1.68E-43)
            r5 = 0
            p.A0 r7 = p.AbstractC1244d.r(r1, r5, r4, r12)
            r11.f12204n = r3
            r8 = 0
            r10 = 12
            p.c r5 = r11.f12206p
            r9 = r11
            java.lang.Object r12 = p.C1242c.c(r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L49
            return r0
        L49:
            java.lang.Float r6 = new java.lang.Float
            r12 = 1065353216(0x3f800000, float:1.0)
            r6.<init>(r12)
            r12 = 4
            r1 = 1051931443(0x3eb33333, float:0.35)
            r3 = 1140457472(0x43fa0000, float:500.0)
            p.g0 r7 = p.AbstractC1244d.q(r1, r3, r4, r12)
            r11.f12204n = r2
            r8 = 0
            r10 = 12
            p.c r5 = r11.f12206p
            r9 = r11
            java.lang.Object r12 = p.C1242c.c(r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L69
            return r0
        L69:
            o3.z r12 = o3.z.f13166a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.V0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
