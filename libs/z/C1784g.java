package z;

import K.C0254k0;
import N3.InterfaceC0417w;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import y0.AbstractC1753f;
import y0.Y;

/* renamed from: z.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1784g extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f17283n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1786i f17284o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.a f17285p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1784g(C1786i c1786i, C0254k0 c0254k0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f17284o = c1786i;
        this.f17285p = c0254k0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1784g(this.f17284o, (C0254k0) this.f17285p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1784g) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        InterfaceC1778a interfaceC1778a;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f17283n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1786i c1786i = this.f17284o;
            if (c1786i.f7945z) {
                if (c1786i.f7933n.f7945z) {
                    interfaceC1778a = (InterfaceC1778a) AbstractC1753f.j(c1786i, C1786i.f17291C);
                    if (interfaceC1778a == null) {
                        interfaceC1778a = new C1787j(c1786i);
                    }
                } else {
                    interfaceC1778a = null;
                }
                if (interfaceC1778a != null) {
                    Y s5 = AbstractC1753f.s(c1786i);
                    this.f17283n = 1;
                    if (interfaceC1778a.e0(s5, this.f17285p, this) == aVar) {
                        return aVar;
                    }
                }
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return z.f13166a;
    }
}
