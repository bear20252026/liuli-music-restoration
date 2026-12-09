package k3;

import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import android.net.Uri;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: k3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0915e extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f10868n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ w0 f10869o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0915e(InterfaceC0341a0 interfaceC0341a0, w0 w0Var, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10868n = interfaceC0341a0;
        this.f10869o = w0Var;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0915e(this.f10868n, this.f10869o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0915e c0915e = (C0915e) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        c0915e.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        InterfaceC0341a0 interfaceC0341a0 = this.f10868n;
        String str = (String) interfaceC0341a0.getValue();
        if (str != null) {
            this.f10869o.c("import?link=" + Uri.encode(str));
            interfaceC0341a0.setValue(null);
        }
        return o3.z.f13166a;
    }
}
