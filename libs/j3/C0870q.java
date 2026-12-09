package j3;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: j3.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0870q extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public float f10458n;

    /* renamed from: o, reason: collision with root package name */
    public int f10459o;

    /* renamed from: p, reason: collision with root package name */
    public int f10460p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ x f10461q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0870q(x xVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10461q = xVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0870q(this.f10461q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0870q) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0045 -> B:5:0x0048). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r8.f10460p
            r2 = -1
            r3 = 1
            j3.x r4 = r8.f10461q
            if (r1 == 0) goto L1c
            if (r1 != r3) goto L14
            int r1 = r8.f10459o
            float r5 = r8.f10458n
            e3.d.a0(r9)
            goto L48
        L14:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1c:
            e3.d.a0(r9)
            j3.A r9 = r4.f10490b
            D1.M r9 = r9.f10389f
            r9.y1()
            float r9 = r9.f1365T
            r1 = 9
            r5 = r9
        L2b:
            if (r2 >= r1) goto L4a
            j3.A r9 = r4.f10490b
            D1.M r9 = r9.f10389f
            float r6 = (float) r1
            float r6 = r6 * r5
            r7 = 1092616192(0x41200000, float:10.0)
            float r6 = r6 / r7
            r9.E0(r6)
            r8.f10458n = r5
            r8.f10459o = r1
            r8.f10460p = r3
            r6 = 30
            java.lang.Object r9 = N3.AbstractC0419y.g(r6, r8)
            if (r9 != r0) goto L48
            return r0
        L48:
            int r1 = r1 + r2
            goto L2b
        L4a:
            j3.A r9 = r4.f10490b
            D1.M r9 = r9.f10389f
            r9.h()
            j3.A r9 = r4.f10490b
            D1.M r9 = r9.f10389f
            r0 = 1065353216(0x3f800000, float:1.0)
            r9.E0(r0)
            o3.z r9 = o3.z.f13166a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.C0870q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
