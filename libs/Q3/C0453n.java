package Q3;

import L.C0328i;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: Q3.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0453n extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public C0328i f6850n;

    /* renamed from: o, reason: collision with root package name */
    public Object f6851o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f6852p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0328i f6853q;

    /* renamed from: r, reason: collision with root package name */
    public int f6854r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0453n(C0328i c0328i, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6853q = c0328i;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6852p = obj;
        this.f6854r |= Integer.MIN_VALUE;
        return this.f6853q.g(null, this);
    }
}
