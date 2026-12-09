package p;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: p.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1240b extends AbstractC1548i implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C1242c f13322n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f13323o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1240b(C1242c c1242c, Object obj, InterfaceC1488d interfaceC1488d) {
        super(1, interfaceC1488d);
        this.f13322n = c1242c;
        this.f13323o = obj;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(InterfaceC1488d interfaceC1488d) {
        return new C1240b(this.f13322n, this.f13323o, interfaceC1488d);
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        C1240b c1240b = (C1240b) create((InterfaceC1488d) obj);
        o3.z zVar = o3.z.f13166a;
        c1240b.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        C1242c c1242c = this.f13322n;
        C1242c.b(c1242c);
        Object a5 = C1242c.a(c1242c, this.f13323o);
        c1242c.f13331c.f13428o.setValue(a5);
        c1242c.f13333e.setValue(a5);
        return o3.z.f13166a;
    }
}
