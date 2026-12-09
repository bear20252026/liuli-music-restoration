package J;

import N3.InterfaceC0417w;
import p.A0;
import p.AbstractC1232A;
import p.AbstractC1244d;
import p.C1242c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class l extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f3300n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p f3301o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f3301o = pVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new l(this.f3301o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f3300n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1242c c1242c = this.f3301o.f3315h;
            Float f5 = new Float(1.0f);
            A0 r5 = AbstractC1244d.r(225, 0, AbstractC1232A.f13176b, 2);
            this.f3300n = 1;
            if (C1242c.c(c1242c, f5, r5, null, this, 12) == aVar) {
                return aVar;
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
