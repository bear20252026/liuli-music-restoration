package s;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: s.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1422e0 extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public C1424f0 f14440n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14441o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1424f0 f14442p;

    /* renamed from: q, reason: collision with root package name */
    public int f14443q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1422e0(C1424f0 c1424f0, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14442p = c1424f0;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14441o = obj;
        this.f14443q |= Integer.MIN_VALUE;
        return this.f14442p.c(this);
    }
}
