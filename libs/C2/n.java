package C2;

import B2.C0049m;
import N.InterfaceC0341a0;
import N.U0;
import N3.InterfaceC0417w;
import java.util.List;
import java.util.Set;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class n extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ U0 f1223n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r f1224o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ X.s f1225p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(InterfaceC0341a0 interfaceC0341a0, r rVar, X.s sVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1223n = interfaceC0341a0;
        this.f1224o = rVar;
        this.f1225p = sVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new n((InterfaceC0341a0) this.f1223n, this.f1224o, this.f1225p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        n nVar = (n) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        nVar.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        for (C0049m c0049m : (Set) this.f1223n.getValue()) {
            r rVar = this.f1224o;
            if (!((List) rVar.b().f618e.f6758n.getValue()).contains(c0049m) && !this.f1225p.contains(c0049m)) {
                rVar.b().b(c0049m);
            }
        }
        return o3.z.f13166a;
    }
}
