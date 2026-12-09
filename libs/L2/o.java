package L2;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class o extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f4942n;

    /* renamed from: o, reason: collision with root package name */
    public int f4943o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p f4944p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f4944p = pVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f4942n = obj;
        this.f4943o |= Integer.MIN_VALUE;
        return this.f4944p.g(null, this);
    }
}
