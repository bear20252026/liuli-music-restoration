package s0;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class y extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f14674n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ z f14675o;

    /* renamed from: p, reason: collision with root package name */
    public int f14676p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14675o = zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14674n = obj;
        this.f14676p |= Integer.MIN_VALUE;
        return this.f14675o.n(0L, null, this);
    }
}
