package z0;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: z0.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1788A extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public C1791D f17295n;

    /* renamed from: o, reason: collision with root package name */
    public m.q f17296o;

    /* renamed from: p, reason: collision with root package name */
    public P3.c f17297p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f17298q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C1791D f17299r;

    /* renamed from: s, reason: collision with root package name */
    public int f17300s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1788A(C1791D c1791d, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f17299r = c1791d;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f17298q = obj;
        this.f17300s |= Integer.MIN_VALUE;
        return this.f17299r.d(this);
    }
}
