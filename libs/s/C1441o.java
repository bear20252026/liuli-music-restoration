package s;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1441o extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14515n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14516o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ r f14517p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.e f14518q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1441o(r rVar, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14517p = rVar;
        this.f14518q = eVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1441o c1441o = new C1441o(this.f14517p, this.f14518q, interfaceC1488d);
        c1441o.f14516o = obj;
        return c1441o;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1441o) create((InterfaceC1426g0) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14515n;
        r rVar = this.f14517p;
        try {
            if (i5 == 0) {
                e3.d.a0(obj);
                InterfaceC1426g0 interfaceC1426g0 = (InterfaceC1426g0) this.f14516o;
                rVar.f14536d.setValue(Boolean.TRUE);
                B3.e eVar = this.f14518q;
                this.f14515n = 1;
                if (eVar.invoke(interfaceC1426g0, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e3.d.a0(obj);
            }
            rVar.f14536d.setValue(Boolean.FALSE);
            return o3.z.f13166a;
        } catch (Throwable th) {
            rVar.f14536d.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
