package y;

import q.n0;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: y.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1735B extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public D f16777n;

    /* renamed from: o, reason: collision with root package name */
    public n0 f16778o;

    /* renamed from: p, reason: collision with root package name */
    public B3.e f16779p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f16780q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ D f16781r;

    /* renamed from: s, reason: collision with root package name */
    public int f16782s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1735B(D d5, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f16781r = d5;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f16780q = obj;
        this.f16782s |= Integer.MIN_VALUE;
        return D.r(this.f16781r, null, null, this);
    }
}
