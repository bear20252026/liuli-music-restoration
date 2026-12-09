package s;

import s3.InterfaceC1488d;
import u.C1510b;
import u3.AbstractC1542c;

/* renamed from: s.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1408M extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public AbstractC1412Q f14309n;

    /* renamed from: o, reason: collision with root package name */
    public C1452u f14310o;

    /* renamed from: p, reason: collision with root package name */
    public C1510b f14311p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f14312q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ AbstractC1412Q f14313r;

    /* renamed from: s, reason: collision with root package name */
    public int f14314s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1408M(AbstractC1412Q abstractC1412Q, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14313r = abstractC1412Q;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14312q = obj;
        this.f14314s |= Integer.MIN_VALUE;
        return AbstractC1412Q.T0(this.f14313r, null, this);
    }
}
