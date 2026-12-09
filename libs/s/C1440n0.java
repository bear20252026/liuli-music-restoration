package s;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: s.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1440n0 extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public long f14511n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14512o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1442o0 f14513p;

    /* renamed from: q, reason: collision with root package name */
    public int f14514q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1440n0(C1442o0 c1442o0, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14513p = c1442o0;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14512o = obj;
        this.f14514q |= Integer.MIN_VALUE;
        return this.f14513p.k(0L, 0L, this);
    }
}
