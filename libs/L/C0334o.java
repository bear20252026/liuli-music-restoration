package L;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: L.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0334o extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public t f4809n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f4810o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ t f4811p;

    /* renamed from: q, reason: collision with root package name */
    public int f4812q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0334o(t tVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f4811p = tVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f4810o = obj;
        this.f4812q |= Integer.MIN_VALUE;
        return this.f4811p.a(null, null, null, this);
    }
}
