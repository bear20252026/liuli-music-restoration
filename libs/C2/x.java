package C2;

import B2.C0049m;
import N.C0349e0;
import N.InterfaceC0341a0;
import N.U0;
import N3.InterfaceC0417w;
import java.util.List;
import p.C1245d0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class x extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f1258n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1245d0 f1259o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ U0 f1260p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0349e0 f1261q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(C1245d0 c1245d0, InterfaceC0341a0 interfaceC0341a0, C0349e0 c0349e0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1259o = c1245d0;
        this.f1260p = interfaceC0341a0;
        this.f1261q = c0349e0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new x(this.f1259o, (InterfaceC0341a0) this.f1260p, this.f1261q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((x) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f1258n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C0049m c0049m = (C0049m) ((List) this.f1260p.getValue()).get(((List) r4.getValue()).size() - 2);
            float j5 = this.f1261q.j();
            this.f1258n = 1;
            if (this.f1259o.i1(j5, c0049m, this) == aVar) {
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
