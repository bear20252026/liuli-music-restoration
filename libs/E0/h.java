package E0;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class h extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public i f1891n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f1892o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ i f1893p;

    /* renamed from: q, reason: collision with root package name */
    public int f1894q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f1893p = iVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f1892o = obj;
        this.f1894q |= Integer.MIN_VALUE;
        return this.f1893p.b(0.0f, this);
    }
}
