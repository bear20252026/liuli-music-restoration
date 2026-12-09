package R3;

import Q3.InterfaceC0445f;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class B implements InterfaceC0445f {

    /* renamed from: n, reason: collision with root package name */
    public final P3.w f6947n;

    public B(P3.w wVar) {
        this.f6947n = wVar;
    }

    @Override // Q3.InterfaceC0445f
    public final Object g(Object obj, InterfaceC1488d interfaceC1488d) {
        Object r5 = this.f6947n.r(obj, interfaceC1488d);
        return r5 == t3.a.f14864n ? r5 : o3.z.f13166a;
    }
}
