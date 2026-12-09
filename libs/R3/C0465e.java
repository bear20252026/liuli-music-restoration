package R3;

import N3.InterfaceC0417w;
import Q3.AbstractC0448i;
import Q3.InterfaceC0445f;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: R3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0465e extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f6961n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f6962o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0445f f6963p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ g f6964q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0465e(InterfaceC0445f interfaceC0445f, g gVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f6963p = interfaceC0445f;
        this.f6964q = gVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0465e c0465e = new C0465e(this.f6963p, this.f6964q, interfaceC1488d);
        c0465e.f6962o = obj;
        return c0465e;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0465e) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f6961n;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            P3.v i6 = this.f6964q.i((InterfaceC0417w) this.f6962o);
            this.f6961n = 1;
            Object g5 = AbstractC0448i.g(this.f6963p, i6, true, this);
            if (g5 != aVar) {
                g5 = zVar;
            }
            if (g5 == aVar) {
                return aVar;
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
