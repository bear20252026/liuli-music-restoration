package t;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class f extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f14763n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ g f14764o;

    /* renamed from: p, reason: collision with root package name */
    public int f14765p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14764o = gVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14763n = obj;
        this.f14765p |= Integer.MIN_VALUE;
        return g.b(this.f14764o, null, 0.0f, 0.0f, null, this);
    }
}
