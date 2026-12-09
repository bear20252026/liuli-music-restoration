package E;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import z0.AbstractC1857z0;

/* loaded from: classes.dex */
public final class w extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f1836n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ x f1837o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.e f1838p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, C0145e c0145e, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1837o = xVar;
        this.f1838p = c0145e;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new w(this.f1837o, (C0145e) this.f1838p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((w) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
        return t3.a.f14864n;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f1836n;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
            throw new RuntimeException();
        }
        e3.d.a0(obj);
        this.f1836n = 1;
        AbstractC1857z0.a(this.f1837o, (C0145e) this.f1838p, this);
        return aVar;
    }
}
