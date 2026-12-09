package s;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: s.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1420d0 extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public C1424f0 f14431n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14432o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1424f0 f14433p;

    /* renamed from: q, reason: collision with root package name */
    public int f14434q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1420d0(C1424f0 c1424f0, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14433p = c1424f0;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14432o = obj;
        this.f14434q |= Integer.MIN_VALUE;
        return this.f14433p.b(this);
    }
}
