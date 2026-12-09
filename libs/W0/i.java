package W0;

import java.util.List;
import p3.C1315w;
import w0.InterfaceC1616J;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;

/* loaded from: classes.dex */
public final class i implements InterfaceC1616J {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f7576a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T0.k f7577b;

    public i(u uVar, T0.k kVar) {
        this.f7576a = uVar;
        this.f7577b = kVar;
    }

    @Override // w0.InterfaceC1616J
    public final InterfaceC1617K b(InterfaceC1618L interfaceC1618L, List list, long j5) {
        this.f7576a.setParentLayoutDirection(this.f7577b);
        return interfaceC1618L.l(0, 0, C1315w.f13648n, b.f7554r);
    }
}
