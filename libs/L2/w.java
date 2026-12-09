package L2;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class w extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f4972n;

    /* renamed from: o, reason: collision with root package name */
    public int f4973o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p f4974p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(p pVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f4974p = pVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f4972n = obj;
        this.f4973o |= Integer.MIN_VALUE;
        return this.f4974p.g(null, this);
    }
}
