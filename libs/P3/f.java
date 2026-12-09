package P3;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class f extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f6462n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ g f6463o;

    /* renamed from: p, reason: collision with root package name */
    public int f6464p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6463o = gVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6462n = obj;
        this.f6464p |= Integer.MIN_VALUE;
        Object F4 = this.f6463o.F(null, 0, 0L, this);
        return F4 == t3.a.f14864n ? F4 : new n(F4);
    }
}
