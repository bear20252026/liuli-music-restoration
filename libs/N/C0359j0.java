package N;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: N.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0359j0 extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public C0361k0 f5636n;

    /* renamed from: o, reason: collision with root package name */
    public B3.c f5637o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f5638p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0361k0 f5639q;

    /* renamed from: r, reason: collision with root package name */
    public int f5640r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0359j0(C0361k0 c0361k0, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f5639q = c0361k0;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f5638p = obj;
        this.f5640r |= Integer.MIN_VALUE;
        return this.f5639q.A(null, this);
    }
}
