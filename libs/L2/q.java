package L2;

import Q3.InterfaceC0444e;
import Q3.InterfaceC0445f;
import Q3.T;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class q implements InterfaceC0444e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4947n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0444e f4948o;

    public /* synthetic */ q(T t4, int i5) {
        this.f4947n = i5;
        this.f4948o = t4;
    }

    @Override // Q3.InterfaceC0444e
    public final Object a(InterfaceC0445f interfaceC0445f, InterfaceC1488d interfaceC1488d) {
        switch (this.f4947n) {
            case 0:
                Object a5 = this.f4948o.a(new p(interfaceC0445f, 0), interfaceC1488d);
                return a5 == t3.a.f14864n ? a5 : o3.z.f13166a;
            default:
                Object a6 = this.f4948o.a(new p(interfaceC0445f, 1), interfaceC1488d);
                return a6 == t3.a.f14864n ? a6 : o3.z.f13166a;
        }
    }
}
