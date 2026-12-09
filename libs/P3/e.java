package P3;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class e extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f6459n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ g f6460o;

    /* renamed from: p, reason: collision with root package name */
    public int f6461p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6460o = gVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6459n = obj;
        this.f6461p |= Integer.MIN_VALUE;
        Object E4 = g.E(this.f6460o, this);
        return E4 == t3.a.f14864n ? E4 : new n(E4);
    }
}
