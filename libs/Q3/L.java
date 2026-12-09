package Q3;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class L extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f6787n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C2.u f6788o;

    /* renamed from: p, reason: collision with root package name */
    public int f6789p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(C2.u uVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6788o = uVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6787n = obj;
        this.f6789p |= Integer.MIN_VALUE;
        return this.f6788o.a(0, this);
    }
}
