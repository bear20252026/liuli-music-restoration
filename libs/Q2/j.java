package Q2;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class j extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public k f6745n;

    /* renamed from: o, reason: collision with root package name */
    public i f6746o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f6747p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ k f6748q;

    /* renamed from: r, reason: collision with root package name */
    public int f6749r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6748q = kVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6747p = obj;
        this.f6749r |= Integer.MIN_VALUE;
        return this.f6748q.b(null, this);
    }
}
