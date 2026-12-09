package R3;

import C.C0092p;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class l extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public C0092p f6979n;

    /* renamed from: o, reason: collision with root package name */
    public Object f6980o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f6981p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0092p f6982q;

    /* renamed from: r, reason: collision with root package name */
    public int f6983r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(C0092p c0092p, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6982q = c0092p;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6981p = obj;
        this.f6983r |= Integer.MIN_VALUE;
        return this.f6982q.g(null, this);
    }
}
