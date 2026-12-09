package k3;

import N.InterfaceC0341a0;
import N.U0;
import N.V0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import p.A0;
import p.AbstractC1232A;
import p.AbstractC1244d;
import p.C1242c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: k3.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0928r extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f10927n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f10928o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1242c f10929p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ U0 f10930q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0928r(C1242c c1242c, InterfaceC0341a0 interfaceC0341a0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10929p = c1242c;
        this.f10930q = interfaceC0341a0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0928r c0928r = new C0928r(this.f10929p, (InterfaceC0341a0) this.f10930q, interfaceC1488d);
        c0928r.f10928o = obj;
        return c0928r;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0928r) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0417w interfaceC0417w;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f10927n;
        if (i5 == 0) {
            e3.d.a0(obj);
            InterfaceC0417w interfaceC0417w2 = (InterfaceC0417w) this.f10928o;
            InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) this.f10930q;
            V0 v0 = MainScreen.f10702a;
            if (((Boolean) interfaceC0341a0.getValue()).booleanValue()) {
                interfaceC0417w = interfaceC0417w2;
            }
            return o3.z.f13166a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC0417w = (InterfaceC0417w) this.f10928o;
        e3.d.a0(obj);
        while (AbstractC0419y.p(interfaceC0417w)) {
            C1242c c1242c = this.f10929p;
            Float f5 = new Float(((Number) c1242c.d()).floatValue() + 360.0f);
            A0 r5 = AbstractC1244d.r(16000, 0, AbstractC1232A.f13176b, 2);
            this.f10928o = interfaceC0417w;
            this.f10927n = 1;
            if (C1242c.c(c1242c, f5, r5, null, this, 12) == aVar) {
                return aVar;
            }
        }
        return o3.z.f13166a;
    }
}
