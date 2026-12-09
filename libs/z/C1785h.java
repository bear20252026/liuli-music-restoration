package z;

import K.C0254k0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import w0.InterfaceC1650t;
import y0.Y;

/* renamed from: z.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1785h extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f17286n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1786i f17287o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1650t f17288p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.a f17289q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.a f17290r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1785h(C1786i c1786i, Y y2, B3.a aVar, C0254k0 c0254k0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f17287o = c1786i;
        this.f17288p = y2;
        this.f17289q = aVar;
        this.f17290r = c0254k0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1785h c1785h = new C1785h(this.f17287o, (Y) this.f17288p, this.f17289q, (C0254k0) this.f17290r, interfaceC1488d);
        c1785h.f17286n = obj;
        return c1785h;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1785h) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        InterfaceC0417w interfaceC0417w = (InterfaceC0417w) this.f17286n;
        Y y2 = (Y) this.f17288p;
        C1786i c1786i = this.f17287o;
        AbstractC0419y.s(interfaceC0417w, null, null, new C1783f(c1786i, y2, this.f17289q, null), 3);
        return AbstractC0419y.s(interfaceC0417w, null, null, new C1784g(c1786i, (C0254k0) this.f17290r, null), 3);
    }
}
