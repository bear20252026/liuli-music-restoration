package s;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: s.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1463z0 extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public C3.v f14587n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14588o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ F0 f14589p;

    /* renamed from: q, reason: collision with root package name */
    public int f14590q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1463z0(F0 f02, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14589p = f02;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14588o = obj;
        this.f14590q |= Integer.MIN_VALUE;
        return this.f14589p.b(0L, this);
    }
}
