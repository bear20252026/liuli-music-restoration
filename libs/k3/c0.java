package k3;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import p.A0;
import p.AbstractC1232A;
import p.AbstractC1244d;
import p.C1242c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class c0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f10857n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f10858o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f10859p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1242c f10860q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(boolean z4, C1242c c1242c, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10859p = z4;
        this.f10860q = c1242c;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        c0 c0Var = new c0(this.f10859p, this.f10860q, interfaceC1488d);
        c0Var.f10858o = obj;
        return c0Var;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0417w interfaceC0417w;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f10857n;
        if (i5 == 0) {
            e3.d.a0(obj);
            InterfaceC0417w interfaceC0417w2 = (InterfaceC0417w) this.f10858o;
            if (this.f10859p) {
                interfaceC0417w = interfaceC0417w2;
            }
            return o3.z.f13166a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC0417w = (InterfaceC0417w) this.f10858o;
        e3.d.a0(obj);
        while (AbstractC0419y.p(interfaceC0417w)) {
            C1242c c1242c = this.f10860q;
            Float f5 = new Float(((Number) c1242c.d()).floatValue() + 360.0f);
            A0 r5 = AbstractC1244d.r(20000, 0, AbstractC1232A.f13176b, 2);
            this.f10858o = interfaceC0417w;
            this.f10857n = 1;
            if (C1242c.c(c1242c, f5, r5, null, this, 12) == aVar) {
                return aVar;
            }
        }
        return o3.z.f13166a;
    }
}
