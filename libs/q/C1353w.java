package q;

import N3.AbstractC0419y;
import f0.C0699c;
import s.C1424f0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: q.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1353w extends AbstractC1548i implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public int f13905n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ C1424f0 f13906o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ long f13907p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1354x f13908q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1353w(C1354x c1354x, InterfaceC1488d interfaceC1488d) {
        super(3, interfaceC1488d);
        this.f13908q = c1354x;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        long j5 = ((C0699c) obj2).f9515a;
        C1353w c1353w = new C1353w(this.f13908q, (InterfaceC1488d) obj3);
        c1353w.f13906o = (C1424f0) obj;
        c1353w.f13907p = j5;
        return c1353w.invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13905n;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1424f0 c1424f0 = this.f13906o;
            long j5 = this.f13907p;
            C1354x c1354x = this.f13908q;
            if (c1354x.f13914G) {
                this.f13905n = 1;
                u.l lVar = c1354x.f13910C;
                if (lVar == null || (obj2 = AbstractC0419y.f(new C1329d(c1424f0, j5, lVar, c1354x, null), this)) != aVar) {
                    obj2 = zVar;
                }
                if (obj2 == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return zVar;
    }
}
