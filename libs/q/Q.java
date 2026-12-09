package q;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class Q extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public U f13726n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f13727o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ U f13728p;

    /* renamed from: q, reason: collision with root package name */
    public int f13729q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(U u4, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f13728p = u4;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f13727o = obj;
        this.f13729q |= Integer.MIN_VALUE;
        return U.Q0(this.f13728p, this);
    }
}
