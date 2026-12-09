package s;

import f0.C0699c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class S extends AbstractC1548i implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f14356n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S(int i5, InterfaceC1488d interfaceC1488d, int i6) {
        super(i5, interfaceC1488d);
        this.f14356n = i6;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f14356n) {
            case 0:
                long j5 = ((C0699c) obj2).f9515a;
                S s5 = new S(3, (InterfaceC1488d) obj3, 0);
                o3.z zVar = o3.z.f13166a;
                s5.invokeSuspend(zVar);
                return zVar;
            case 1:
                ((Number) obj2).floatValue();
                S s6 = new S(3, (InterfaceC1488d) obj3, 1);
                o3.z zVar2 = o3.z.f13166a;
                s6.invokeSuspend(zVar2);
                return zVar2;
            default:
                long j6 = ((C0699c) obj2).f9515a;
                S s7 = new S(3, (InterfaceC1488d) obj3, 2);
                o3.z zVar3 = o3.z.f13166a;
                s7.invokeSuspend(zVar3);
                return zVar3;
        }
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        o3.z zVar = o3.z.f13166a;
        switch (this.f14356n) {
            case 0:
                t3.a aVar = t3.a.f14864n;
                e3.d.a0(obj);
                return zVar;
            case 1:
                t3.a aVar2 = t3.a.f14864n;
                e3.d.a0(obj);
                return zVar;
            default:
                t3.a aVar3 = t3.a.f14864n;
                e3.d.a0(obj);
                return zVar;
        }
    }
}
