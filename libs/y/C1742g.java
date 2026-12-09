package y;

import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* renamed from: y.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1742g extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public s0.q f16863o;

    /* renamed from: p, reason: collision with root package name */
    public s0.q f16864p;

    /* renamed from: q, reason: collision with root package name */
    public int f16865q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f16866r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ D f16867s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1742g(C1739d c1739d, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f16867s = c1739d;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1742g c1742g = new C1742g((C1739d) this.f16867s, interfaceC1488d);
        c1742g.f16866r = obj;
        return c1742g;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1742g) create((s0.z) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0071  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0063 -> B:6:0x0066). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r12.f16865q
            s0.i r2 = s0.EnumC1474i.f14626n
            r3 = 1
            y.D r4 = r12.f16867s
            r5 = 2
            r6 = 0
            if (r1 == 0) goto L2d
            if (r1 == r3) goto L25
            if (r1 != r5) goto L1d
            s0.q r1 = r12.f16864p
            s0.q r3 = r12.f16863o
            java.lang.Object r7 = r12.f16866r
            s0.z r7 = (s0.z) r7
            e3.d.a0(r13)
            goto L66
        L1d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L25:
            java.lang.Object r1 = r12.f16866r
            s0.z r1 = (s0.z) r1
            e3.d.a0(r13)
            goto L40
        L2d:
            e3.d.a0(r13)
            java.lang.Object r13 = r12.f16866r
            r1 = r13
            s0.z r1 = (s0.z) r1
            r12.f16866r = r1
            r12.f16865q = r3
            java.lang.Object r13 = s.e1.b(r1, r6, r2, r12)
            if (r13 != r0) goto L40
            return r0
        L40:
            s0.q r13 = (s0.q) r13
            r4.getClass()
            f0.c r3 = new f0.c
            r7 = 0
            r3.<init>(r7)
            N.i0 r7 = r4.f16793a
            r7.setValue(r3)
            r3 = 0
            r7 = r1
            r1 = r3
            r3 = r13
        L55:
            if (r1 != 0) goto L8b
            r12.f16866r = r7
            r12.f16863o = r3
            r12.f16864p = r1
            r12.f16865q = r5
            java.lang.Object r13 = r7.c(r2, r12)
            if (r13 != r0) goto L66
            return r0
        L66:
            s0.h r13 = (s0.C1473h) r13
            java.util.List r8 = r13.f14623a
            int r9 = r8.size()
            r10 = r6
        L6f:
            if (r10 >= r9) goto L81
            java.lang.Object r11 = r8.get(r10)
            s0.q r11 = (s0.q) r11
            boolean r11 = s0.AbstractC1480o.b(r11)
            if (r11 != 0) goto L7e
            goto L55
        L7e:
            int r10 = r10 + 1
            goto L6f
        L81:
            java.util.List r13 = r13.f14623a
            java.lang.Object r13 = r13.get(r6)
            r1 = r13
            s0.q r1 = (s0.q) r1
            goto L55
        L8b:
            long r2 = r3.f14640c
            long r0 = r1.f14640c
            long r0 = f0.C0699c.g(r0, r2)
            r4.getClass()
            f0.c r13 = new f0.c
            r13.<init>(r0)
            N.i0 r0 = r4.f16793a
            r0.setValue(r13)
            o3.z r13 = o3.z.f13166a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: y.C1742g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
