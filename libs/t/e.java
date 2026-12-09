package t;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class e extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f14760n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ g f14761o;

    /* renamed from: p, reason: collision with root package name */
    public int f14762p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14761o = gVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14760n = obj;
        this.f14762p |= Integer.MIN_VALUE;
        return this.f14761o.d(null, 0.0f, null, this);
    }
}
