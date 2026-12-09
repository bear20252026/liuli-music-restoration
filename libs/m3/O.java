package m3;

import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import y.C1739d;

/* loaded from: classes.dex */
public final class O extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12067n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ y.D f12068o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12069p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(C1739d c1739d, InterfaceC0341a0 interfaceC0341a0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12068o = c1739d;
        this.f12069p = interfaceC0341a0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new O((C1739d) this.f12068o, (InterfaceC0341a0) this.f12069p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((O) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
        return t3.a.f14864n;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0026 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002f -> B:11:0x001c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004b -> B:11:0x001c). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r6.f12067n
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L19
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L15:
            e3.d.a0(r7)
            goto L27
        L19:
            e3.d.a0(r7)
        L1c:
            r6.f12067n = r3
            r4 = 4500(0x1194, double:2.2233E-320)
            java.lang.Object r7 = N3.AbstractC0419y.g(r4, r6)
            if (r7 != r0) goto L27
            return r0
        L27:
            y.D r7 = r6.f12068o
            s.r r1 = r7.f16802j
            boolean r1 = r1.b()
            if (r1 != 0) goto L1c
            int r1 = r7.j()
            int r1 = r1 + r3
            N.U0 r4 = r6.f12069p
            java.lang.Object r4 = r4.getValue()
            java.util.List r4 = (java.util.List) r4
            int r4 = r4.size()
            int r1 = r1 % r4
            r6.f12067n = r2
            y.d r7 = (y.C1739d) r7
            java.lang.Object r7 = y.D.g(r7, r1, r6)
            if (r7 != r0) goto L1c
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.O.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
