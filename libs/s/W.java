package s;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class W extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14372n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14373o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ X f14374p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f14375q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(X x4, long j5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14374p = x4;
        this.f14375q = j5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        W w4 = new W(this.f14374p, this.f14375q, interfaceC1488d);
        w4.f14373o = obj;
        return w4;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((W) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14372n;
        if (i5 == 0) {
            e3.d.a0(obj);
            InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f14373o;
            X x4 = this.f14374p;
            B3.f fVar = x4.f14382O;
            boolean z4 = x4.f14383P;
            long f5 = T0.o.f(z4 ? -1.0f : 1.0f, this.f14375q);
            EnumC1418c0 enumC1418c0 = x4.f14379L;
            S s5 = T.f14359a;
            Float f6 = new Float(enumC1418c0 == EnumC1418c0.f14418n ? T0.o.c(f5) : T0.o.b(f5));
            this.f14372n = 1;
            if (fVar.c(interfaceC0417w, f6, this) == aVar) {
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
