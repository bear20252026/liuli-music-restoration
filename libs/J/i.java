package J;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class i extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public p f3292n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f3293o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p f3294p;

    /* renamed from: q, reason: collision with root package name */
    public int f3295q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f3294p = pVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f3293o = obj;
        this.f3295q |= Integer.MIN_VALUE;
        return this.f3294p.a(this);
    }
}
