package s;

import N3.InterfaceC0417w;
import f0.C0699c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class V extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14367n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14368o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ X f14369p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f14370q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(X x4, long j5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14369p = x4;
        this.f14370q = j5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        V v4 = new V(this.f14369p, this.f14370q, interfaceC1488d);
        v4.f14368o = obj;
        return v4;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((V) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14367n;
        if (i5 == 0) {
            e3.d.a0(obj);
            InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f14368o;
            B3.f fVar = this.f14369p.f14381N;
            C0699c c0699c = new C0699c(this.f14370q);
            this.f14367n = 1;
            if (fVar.c(interfaceC0417w, c0699c, this) == aVar) {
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
