package L;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: L.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0327h extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public C0328i f4783n;

    /* renamed from: o, reason: collision with root package name */
    public Object f4784o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f4785p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0328i f4786q;

    /* renamed from: r, reason: collision with root package name */
    public int f4787r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0327h(C0328i c0328i, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f4786q = c0328i;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f4785p = obj;
        this.f4787r |= Integer.MIN_VALUE;
        return this.f4786q.g(null, this);
    }
}
