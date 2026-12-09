package t;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: t.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1497b extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public B3.c f14747n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14748o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g f14749p;

    /* renamed from: q, reason: collision with root package name */
    public int f14750q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1497b(g gVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14749p = gVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14748o = obj;
        this.f14750q |= Integer.MIN_VALUE;
        return this.f14749p.c(null, 0.0f, null, this);
    }
}
