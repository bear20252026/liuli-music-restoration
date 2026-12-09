package q;

import C.C0092p;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: q.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1317A extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f13652n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1318B f13653o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1317A(C1318B c1318b, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13653o = c1318b;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1317A(this.f13653o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1317A) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13652n;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
            return o3.z.f13166a;
        }
        e3.d.a0(obj);
        Object obj2 = new Object();
        Object obj3 = new Object();
        Object obj4 = new Object();
        C1318B c1318b = this.f13653o;
        Q3.F f5 = c1318b.f13655A.f14887a;
        C0092p c0092p = new C0092p(obj2, obj3, obj4, c1318b, 2);
        this.f13652n = 1;
        f5.getClass();
        Q3.F.m(f5, c0092p, this);
        return aVar;
    }
}
