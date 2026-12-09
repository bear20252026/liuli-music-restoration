package C;

import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* renamed from: C.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0095q0 extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public s0.q f985o;

    /* renamed from: p, reason: collision with root package name */
    public int f986p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f987q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0100t0 f988r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0095q0(InterfaceC0100t0 interfaceC0100t0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f988r = interfaceC0100t0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0095q0 c0095q0 = new C0095q0(this.f988r, interfaceC1488d);
        c0095q0.f987q = obj;
        return c0095q0;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0095q0) create((s0.z) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0050 -> B:6:0x0053). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r12.f986p
            r2 = 1
            r3 = 2
            C.t0 r4 = r12.f988r
            if (r1 == 0) goto L28
            if (r1 == r2) goto L20
            if (r1 != r3) goto L18
            s0.q r1 = r12.f985o
            java.lang.Object r2 = r12.f987q
            s0.z r2 = (s0.z) r2
            e3.d.a0(r13)
            goto L53
        L18:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L20:
            java.lang.Object r1 = r12.f987q
            s0.z r1 = (s0.z) r1
            e3.d.a0(r13)
            goto L3b
        L28:
            e3.d.a0(r13)
            java.lang.Object r13 = r12.f987q
            r1 = r13
            s0.z r1 = (s0.z) r1
            r12.f987q = r1
            r12.f986p = r2
            java.lang.Object r13 = s.e1.c(r1, r12, r3)
            if (r13 != r0) goto L3b
            return r0
        L3b:
            s0.q r13 = (s0.q) r13
            long r5 = r13.f14640c
            r4.d()
            r2 = r1
            r1 = r13
        L44:
            r12.f987q = r2
            r12.f985o = r1
            r12.f986p = r3
            s0.i r13 = s0.EnumC1474i.f14627o
            java.lang.Object r13 = r2.c(r13, r12)
            if (r13 != r0) goto L53
            return r0
        L53:
            s0.h r13 = (s0.C1473h) r13
            java.util.List r13 = r13.f14623a
            int r5 = r13.size()
            r6 = 0
        L5c:
            if (r6 >= r5) goto L76
            java.lang.Object r7 = r13.get(r6)
            s0.q r7 = (s0.q) r7
            long r8 = r7.f14638a
            long r10 = r1.f14638a
            boolean r8 = s0.C1481p.a(r8, r10)
            if (r8 == 0) goto L73
            boolean r7 = r7.f14641d
            if (r7 == 0) goto L73
            goto L44
        L73:
            int r6 = r6 + 1
            goto L5c
        L76:
            r4.b()
            o3.z r13 = o3.z.f13166a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: C.C0095q0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
