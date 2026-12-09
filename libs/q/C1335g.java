package q;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: q.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1335g extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C1354x f13795n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1335g(C1354x c1354x, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13795n = c1354x;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1335g(this.f13795n, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C1335g c1335g = (C1335g) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        c1335g.invokeSuspend(zVar);
        return zVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [u.i, java.lang.Object] */
    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        C1354x c1354x = this.f13795n;
        if (c1354x.f13919N == null) {
            ?? obj2 = new Object();
            u.l lVar = c1354x.f13910C;
            if (lVar != null) {
                AbstractC0419y.s(c1354x.D0(), null, null, new C1323a(lVar, obj2, null), 3);
            }
            c1354x.f13919N = obj2;
        }
        return o3.z.f13166a;
    }
}
