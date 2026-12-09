package s;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: s.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1407L extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public AbstractC1412Q f14304n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14305o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ AbstractC1412Q f14306p;

    /* renamed from: q, reason: collision with root package name */
    public int f14307q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1407L(AbstractC1412Q abstractC1412Q, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14306p = abstractC1412Q;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14305o = obj;
        this.f14307q |= Integer.MIN_VALUE;
        return AbstractC1412Q.S0(this.f14306p, this);
    }
}
