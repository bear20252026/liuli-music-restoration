package q;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class P extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public U f13721n;

    /* renamed from: o, reason: collision with root package name */
    public u.i f13722o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f13723p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ U f13724q;

    /* renamed from: r, reason: collision with root package name */
    public int f13725r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(U u4, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f13724q = u4;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f13723p = obj;
        this.f13725r |= Integer.MIN_VALUE;
        return U.P0(this.f13724q, this);
    }
}
