package m3;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: m3.k1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1095k1 extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f12445n;

    /* renamed from: o, reason: collision with root package name */
    public int f12446o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C2.u f12447p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1095k1(C2.u uVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f12447p = uVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f12445n = obj;
        this.f12446o |= Integer.MIN_VALUE;
        return this.f12447p.g(null, this);
    }
}
