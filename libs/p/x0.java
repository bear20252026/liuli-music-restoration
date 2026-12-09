package p;

import N3.InterfaceC0401f;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class x0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public V3.c f13554n;

    /* renamed from: o, reason: collision with root package name */
    public W1.d f13555o;

    /* renamed from: p, reason: collision with root package name */
    public int f13556p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ W1.d f13557q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(C1245d0 c1245d0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13557q = c1245d0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new x0((C1245d0) this.f13557q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((x0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        V3.c cVar;
        W1.d dVar;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13556p;
        if (i5 == 0) {
            e3.d.a0(obj);
            W1.d dVar2 = this.f13557q;
            C1245d0 c1245d0 = (C1245d0) dVar2;
            c1245d0.getClass();
            ((X.x) z0.f13560a.getValue()).c(c1245d0, n0.f13449r, c1245d0.f13360g);
            cVar = c1245d0.f13363j;
            this.f13554n = cVar;
            this.f13555o = dVar2;
            this.f13556p = 1;
            if (cVar.d(null, this) == aVar) {
                return aVar;
            }
            dVar = dVar2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = this.f13555o;
            cVar = this.f13554n;
            e3.d.a0(obj);
        }
        try {
            ((C1245d0) dVar).f13357d = dVar.S0();
            InterfaceC0401f interfaceC0401f = ((C1245d0) dVar).f13362i;
            if (interfaceC0401f != null) {
                interfaceC0401f.resumeWith(dVar.S0());
            }
            ((C1245d0) dVar).f13362i = null;
            cVar.f(null);
            return o3.z.f13166a;
        } catch (Throwable th) {
            cVar.f(null);
            throw th;
        }
    }
}
