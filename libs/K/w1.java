package K;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class w1 extends AbstractC1548i implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4223n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f4224o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w1(Object obj, InterfaceC1488d interfaceC1488d, int i5) {
        super(3, interfaceC1488d);
        this.f4223n = i5;
        this.f4224o = obj;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f4223n) {
            case 0:
                ((Number) obj2).floatValue();
                w1 w1Var = new w1((D1) this.f4224o, (InterfaceC1488d) obj3, 0);
                o3.z zVar = o3.z.f13166a;
                w1Var.invokeSuspend(zVar);
                return zVar;
            default:
                w1 w1Var2 = new w1((C3.s) this.f4224o, (InterfaceC1488d) obj3, 1);
                o3.z zVar2 = o3.z.f13166a;
                w1Var2.invokeSuspend(zVar2);
                return zVar2;
        }
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        o3.z zVar = o3.z.f13166a;
        Object obj2 = this.f4224o;
        switch (this.f4223n) {
            case 0:
                t3.a aVar = t3.a.f14864n;
                e3.d.a0(obj);
                ((D1) obj2).f3504y.a();
                return zVar;
            default:
                t3.a aVar2 = t3.a.f14864n;
                e3.d.a0(obj);
                ((C3.s) obj2).f1297n = true;
                return zVar;
        }
    }
}
