package s0;

import N3.m0;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class w extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public m0 f14667n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14668o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ z f14669p;

    /* renamed from: q, reason: collision with root package name */
    public int f14670q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(z zVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14669p = zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14668o = obj;
        this.f14670q |= Integer.MIN_VALUE;
        return this.f14669p.i(0L, null, this);
    }
}
