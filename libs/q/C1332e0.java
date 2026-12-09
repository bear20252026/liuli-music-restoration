package q;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: q.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1332e0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f13774n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1334f0 f13775o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1332e0(C1334f0 c1334f0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13775o = c1334f0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1332e0(this.f13775o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((C1332e0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
        return t3.a.f14864n;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0030 -> B:8:0x0021). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0048 -> B:6:0x004b). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r7.f13774n
            r2 = 2
            r3 = 1
            q.f0 r4 = r7.f13775o
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            e3.d.a0(r8)
            goto L4b
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            e3.d.a0(r8)
            goto L2e
        L1e:
            e3.d.a0(r8)
        L21:
            P3.g r8 = r4.f13794R
            if (r8 == 0) goto L2e
            r7.f13774n = r3
            java.lang.Object r8 = r8.a(r7)
            if (r8 != r0) goto L2e
            return r0
        L2e:
            q.v0 r8 = r4.f13789M
            if (r8 == 0) goto L21
            q.q r8 = q.C1348q.f13871r
            r7.f13774n = r2
            s3.i r1 = r7.getContext()
            N.W r1 = N.C0346d.J(r1)
            C2.H r5 = new C2.H
            r6 = 1
            r5.<init>(r6, r8)
            java.lang.Object r8 = r1.A(r5, r7)
            if (r8 != r0) goto L4b
            return r0
        L4b:
            q.v0 r8 = r4.f13789M
            if (r8 == 0) goto L21
            q.x0 r8 = (q.x0) r8
            r8.d()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: q.C1332e0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
