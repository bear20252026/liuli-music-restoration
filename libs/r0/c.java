package r0;

import B2.C;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class c extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f14047n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C f14048o;

    /* renamed from: p, reason: collision with root package name */
    public int f14049p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(C c5, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14048o = c5;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14047n = obj;
        this.f14049p |= Integer.MIN_VALUE;
        return this.f14048o.F(0L, this);
    }
}
