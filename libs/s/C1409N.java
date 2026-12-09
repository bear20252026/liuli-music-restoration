package s;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: s.N, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1409N extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public AbstractC1412Q f14316n;

    /* renamed from: o, reason: collision with root package name */
    public C1454v f14317o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f14318p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ AbstractC1412Q f14319q;

    /* renamed from: r, reason: collision with root package name */
    public int f14320r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1409N(AbstractC1412Q abstractC1412Q, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14319q = abstractC1412Q;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14318p = obj;
        this.f14320r |= Integer.MIN_VALUE;
        return AbstractC1412Q.U0(this.f14319q, null, this);
    }
}
