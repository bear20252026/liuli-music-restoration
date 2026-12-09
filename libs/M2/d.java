package M2;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class d extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public Object f5420n;

    /* renamed from: o, reason: collision with root package name */
    public V3.e f5421o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f5422p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ e f5423q;

    /* renamed from: r, reason: collision with root package name */
    public int f5424r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f5423q = eVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f5422p = obj;
        this.f5424r |= Integer.MIN_VALUE;
        return this.f5423q.a(this);
    }
}
