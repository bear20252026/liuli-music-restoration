package q;

import e4.AbstractC0691c;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: q.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1343l extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f13819n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f13820o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1344m f13821p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1343l(C1344m c1344m, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13821p = c1344m;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1343l c1343l = new C1343l(this.f13821p, interfaceC1488d);
        c1343l.f13820o = obj;
        return c1343l;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1343l) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13819n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1465B c1465b = (C1465B) this.f13820o;
            C1342k c1342k = new C1342k(this.f13821p, null);
            this.f13819n = 1;
            if (AbstractC0691c.n(c1465b, c1342k, this) == aVar) {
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
