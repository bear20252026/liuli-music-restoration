package R3;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class p extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f6989n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ q f6990o;

    /* renamed from: p, reason: collision with root package name */
    public int f6991p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6990o = qVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6989n = obj;
        this.f6991p |= Integer.MIN_VALUE;
        return this.f6990o.g(null, this);
    }
}
