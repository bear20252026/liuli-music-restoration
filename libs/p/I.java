package p;

import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class I extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public C3.t f13218n;

    /* renamed from: o, reason: collision with root package name */
    public int f13219o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f13220p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f13221q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ J f13222r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(InterfaceC0341a0 interfaceC0341a0, J j5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13221q = interfaceC0341a0;
        this.f13222r = j5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        I i5 = new I(this.f13221q, this.f13222r, interfaceC1488d);
        i5.f13220p = obj;
        return i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((I) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
        return t3.a.f14864n;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0068 A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v1, types: [C3.t, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [B3.e, u3.i] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x006e -> B:6:0x003a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x008b -> B:6:0x003a). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r11.f13219o
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L2a
            if (r1 == r2) goto L1f
            if (r1 != r3) goto L17
            C3.t r1 = r11.f13218n
            java.lang.Object r4 = r11.f13220p
            N3.w r4 = (N3.InterfaceC0417w) r4
            e3.d.a0(r12)
            r12 = r4
            goto L3a
        L17:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1f:
            C3.t r1 = r11.f13218n
            java.lang.Object r4 = r11.f13220p
            N3.w r4 = (N3.InterfaceC0417w) r4
            e3.d.a0(r12)
            r12 = r4
            goto L69
        L2a:
            e3.d.a0(r12)
            java.lang.Object r12 = r11.f13220p
            N3.w r12 = (N3.InterfaceC0417w) r12
            C3.t r1 = new C3.t
            r1.<init>()
            r4 = 1065353216(0x3f800000, float:1.0)
            r1.f1298n = r4
        L3a:
            B2.u r4 = new B2.u
            N.a0 r6 = r11.f13221q
            p.J r7 = r11.f13222r
            r10 = 3
            r5 = r4
            r8 = r1
            r9 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r11.f13220p = r12
            r11.f13218n = r1
            r11.f13219o = r2
            s3.i r5 = r11.getContext()
            z0.q0 r6 = z0.C1839q0.f17617n
            s3.g r5 = r5.i(r6)
            p.AbstractC1254i.b(r5)
            s3.i r5 = r11.getContext()
            N.W r5 = N.C0346d.J(r5)
            java.lang.Object r4 = r5.A(r4, r11)
            if (r4 != r0) goto L69
            return r0
        L69:
            float r4 = r1.f1298n
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L3a
            A.b r4 = new A.b
            r5 = 28
            r4.<init>(r5, r12)
            Q3.g r4 = N.C0346d.Z(r4)
            p.H r5 = new p.H
            r6 = 0
            r5.<init>(r3, r6)
            r11.f13220p = r12
            r11.f13218n = r1
            r11.f13219o = r3
            java.lang.Object r4 = Q3.AbstractC0448i.h(r4, r5, r11)
            if (r4 != r0) goto L3a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p.I.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
