package v;

import java.util.List;
import p3.C1315w;
import w0.InterfaceC1616J;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;

/* renamed from: v.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1568n implements InterfaceC1616J {

    /* renamed from: b, reason: collision with root package name */
    public static final C1568n f15689b = new C1568n(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C1568n f15690c = new C1568n(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15691a;

    public /* synthetic */ C1568n(int i5) {
        this.f15691a = i5;
    }

    @Override // w0.InterfaceC1616J
    public final InterfaceC1617K b(InterfaceC1618L interfaceC1618L, List list, long j5) {
        switch (this.f15691a) {
            case 0:
                return interfaceC1618L.l(T0.a.j(j5), T0.a.i(j5), C1315w.f13648n, C1567m.f15685p);
            default:
                return interfaceC1618L.l(T0.a.f(j5) ? T0.a.h(j5) : 0, T0.a.e(j5) ? T0.a.g(j5) : 0, C1315w.f13648n, C1567m.f15687r);
        }
    }
}
