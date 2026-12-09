package w;

import q.n0;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class t extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public x f15956n;

    /* renamed from: o, reason: collision with root package name */
    public n0 f15957o;

    /* renamed from: p, reason: collision with root package name */
    public B3.e f15958p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f15959q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ x f15960r;

    /* renamed from: s, reason: collision with root package name */
    public int f15961s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(x xVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f15960r = xVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f15959q = obj;
        this.f15961s |= Integer.MIN_VALUE;
        return this.f15960r.d(null, null, this);
    }
}
