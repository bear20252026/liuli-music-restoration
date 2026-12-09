package P2;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class k extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public l f6432n;

    /* renamed from: o, reason: collision with root package name */
    public N2.i f6433o;

    /* renamed from: p, reason: collision with root package name */
    public Object f6434p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f6435q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ l f6436r;

    /* renamed from: s, reason: collision with root package name */
    public int f6437s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6436r = lVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6435q = obj;
        this.f6437s |= Integer.MIN_VALUE;
        return this.f6436r.a(this);
    }
}
