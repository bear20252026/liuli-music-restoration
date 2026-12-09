package y;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class J extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f16832n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ K f16833o;

    /* renamed from: p, reason: collision with root package name */
    public int f16834p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(K k5, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f16833o = k5;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f16832n = obj;
        this.f16834p |= Integer.MIN_VALUE;
        return this.f16833o.a(null, 0.0f, this);
    }
}
