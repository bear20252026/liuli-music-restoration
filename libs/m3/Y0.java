package m3;

import N.InterfaceC0341a0;
import a4.C0501v;
import e4.AbstractC0691c;
import f0.C0699c;
import java.util.List;
import s.AbstractC1403H;
import s.C1400E;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class Y0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12244n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f12245o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12246p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12247q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12248r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y0(InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12246p = interfaceC0341a0;
        this.f12247q = interfaceC0341a02;
        this.f12248r = interfaceC0341a03;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        Y0 y02 = new Y0(this.f12246p, (InterfaceC0341a0) this.f12247q, (InterfaceC0341a0) this.f12248r, interfaceC1488d);
        y02.f12245o = obj;
        return y02;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((Y0) create((C1465B) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12244n;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            final C1465B c1465b = (C1465B) this.f12245o;
            final InterfaceC0341a0 interfaceC0341a0 = this.f12246p;
            O3.d dVar = new O3.d(c1465b, 14, interfaceC0341a0);
            C0501v c0501v = new C0501v(interfaceC0341a0, 17, (InterfaceC0341a0) this.f12247q);
            l3.H h5 = new l3.H(10, interfaceC0341a0);
            final InterfaceC0341a0 interfaceC0341a02 = (InterfaceC0341a0) this.f12248r;
            B3.e eVar = new B3.e() { // from class: m3.X0
                @Override // B3.e
                public final Object invoke(Object obj2, Object obj3) {
                    ((Float) obj3).floatValue();
                    float p4 = m4.d.p(C0699c.d(((s0.q) obj2).f14640c) / ((int) (C1465B.this.f14600J >> 32)), 0.0f, 1.0f);
                    Float valueOf = Float.valueOf(p4);
                    List list = NowPlayingScreen.f12327a;
                    interfaceC0341a0.setValue(valueOf);
                    ((B3.c) interfaceC0341a02.getValue()).invoke(Float.valueOf(p4));
                    return o3.z.f13166a;
                }
            };
            this.f12244n = 1;
            float f5 = AbstractC1403H.f14276a;
            Object n5 = AbstractC0691c.n(c1465b, new C1400E(dVar, eVar, c0501v, h5, null), this);
            if (n5 != aVar) {
                n5 = zVar;
            }
            if (n5 == aVar) {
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
