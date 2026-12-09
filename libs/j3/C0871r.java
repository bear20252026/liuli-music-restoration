package j3;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: j3.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0871r extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f10462n;

    /* renamed from: o, reason: collision with root package name */
    public int f10463o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ x f10464p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0871r(x xVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10464p = xVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0871r(this.f10464p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0871r) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0029 -> B:5:0x002c). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r5.f10463o
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            int r1 = r5.f10462n
            e3.d.a0(r6)
            goto L2c
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            e3.d.a0(r6)
            r1 = r2
        L1b:
            r6 = 11
            if (r1 >= r6) goto L3b
            r5.f10462n = r1
            r5.f10463o = r2
            r3 = 40
            java.lang.Object r6 = N3.AbstractC0419y.g(r3, r5)
            if (r6 != r0) goto L2c
            return r0
        L2c:
            j3.x r6 = r5.f10464p
            j3.A r6 = r6.f10490b
            D1.M r6 = r6.f10389f
            float r3 = (float) r1
            r4 = 1092616192(0x41200000, float:10.0)
            float r3 = r3 / r4
            r6.E0(r3)
            int r1 = r1 + r2
            goto L1b
        L3b:
            o3.z r6 = o3.z.f13166a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.C0871r.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
