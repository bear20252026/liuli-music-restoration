package Q3;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: Q3.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0456q extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public C2.u f6861n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f6862o;

    /* renamed from: p, reason: collision with root package name */
    public int f6863p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C2.u f6864q;

    /* renamed from: r, reason: collision with root package name */
    public Object f6865r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0456q(C2.u uVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6864q = uVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6862o = obj;
        this.f6863p |= Integer.MIN_VALUE;
        return this.f6864q.g(null, this);
    }
}
