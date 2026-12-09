package x;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: x.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1701b extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public InterfaceC1488d f16582n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f16583o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1702c f16584p;

    /* renamed from: q, reason: collision with root package name */
    public int f16585q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1701b(C1702c c1702c, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f16584p = c1702c;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f16583o = obj;
        this.f16585q |= Integer.MIN_VALUE;
        return this.f16584p.j(this);
    }
}
