package l3;

import N.InterfaceC0341a0;
import N.U0;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class m0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f11300n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ w.x f11301o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ U0 f11302p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(w.x xVar, InterfaceC0341a0 interfaceC0341a0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f11301o = xVar;
        this.f11302p = interfaceC0341a0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new m0(this.f11301o, (InterfaceC0341a0) this.f11302p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((m0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f11300n;
        if (i5 == 0) {
            e3.d.a0(obj);
            U0 u02 = this.f11302p;
            if (((Number) u02.getValue()).intValue() > 2) {
                int intValue = ((Number) u02.getValue()).intValue() - 2;
                this.f11300n = 1;
                if (w.x.i(this.f11301o, intValue, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return o3.z.f13166a;
    }
}
