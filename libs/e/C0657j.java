package e;

import B2.C0042f;
import N3.InterfaceC0417w;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: e.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0657j extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0656i f9194n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f9195o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0657j(C0656i c0656i, boolean z4, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f9194n = c0656i;
        this.f9195o = z4;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0657j(this.f9194n, this.f9195o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0657j c0657j = (C0657j) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2);
        z zVar = z.f13166a;
        c0657j.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        C0042f c0042f;
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        C0656i c0656i = this.f9194n;
        boolean z4 = this.f9195o;
        if (!z4 && c0656i.f9126a && (c0042f = c0656i.f9193f) != null) {
            c0042f.d();
        }
        c0656i.f9126a = z4;
        B3.a aVar2 = c0656i.f9128c;
        if (aVar2 != null) {
            aVar2.a();
        }
        return z.f13166a;
    }
}
