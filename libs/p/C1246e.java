package p;

import N.InterfaceC0341a0;
import N.U0;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: p.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1246e extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f13371n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f13372o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1242c f13373p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ U0 f13374q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ U0 f13375r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1246e(Object obj, C1242c c1242c, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13372o = obj;
        this.f13373p = c1242c;
        this.f13374q = interfaceC0341a0;
        this.f13375r = interfaceC0341a02;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1246e(this.f13372o, this.f13373p, (InterfaceC0341a0) this.f13374q, (InterfaceC0341a0) this.f13375r, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1246e) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13371n;
        C1242c c1242c = this.f13373p;
        if (i5 == 0) {
            e3.d.a0(obj);
            if (!C3.l.a(this.f13372o, c1242c.f13333e.getValue())) {
                C1251g0 c1251g0 = AbstractC1250g.f13391a;
                InterfaceC1260l interfaceC1260l = (InterfaceC1260l) this.f13374q.getValue();
                this.f13371n = 1;
                if (C1242c.c(this.f13373p, this.f13372o, interfaceC1260l, null, this, 12) == aVar) {
                    return aVar;
                }
            }
            return o3.z.f13166a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        e3.d.a0(obj);
        C1251g0 c1251g02 = AbstractC1250g.f13391a;
        B3.c cVar = (B3.c) this.f13375r.getValue();
        if (cVar != null) {
            cVar.invoke(c1242c.d());
        }
        return o3.z.f13166a;
    }
}
