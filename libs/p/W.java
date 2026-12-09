package p;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class W extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public C1245d0 f13291n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f13292o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1245d0 f13293p;

    /* renamed from: q, reason: collision with root package name */
    public int f13294q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(C1245d0 c1245d0, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f13293p = c1245d0;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f13292o = obj;
        this.f13294q |= Integer.MIN_VALUE;
        return C1245d0.d1(this.f13293p, this);
    }
}
