package Q2;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class f extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public i f6716n;

    /* renamed from: o, reason: collision with root package name */
    public k f6717o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f6718p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ i f6719q;

    /* renamed from: r, reason: collision with root package name */
    public int f6720r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6719q = iVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6718p = obj;
        this.f6720r |= Integer.MIN_VALUE;
        return this.f6719q.d(null, this);
    }
}
