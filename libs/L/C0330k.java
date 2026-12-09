package L;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: L.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0330k extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public t f4796n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f4797o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ t f4798p;

    /* renamed from: q, reason: collision with root package name */
    public int f4799q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0330k(t tVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f4798p = tVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f4797o = obj;
        this.f4799q |= Integer.MIN_VALUE;
        return this.f4798p.b(null, null, this);
    }
}
