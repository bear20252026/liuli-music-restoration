package r0;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class d extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public f f14050n;

    /* renamed from: o, reason: collision with root package name */
    public long f14051o;

    /* renamed from: p, reason: collision with root package name */
    public long f14052p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f14053q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ f f14054r;

    /* renamed from: s, reason: collision with root package name */
    public int f14055s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14054r = fVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14053q = obj;
        this.f14055s |= Integer.MIN_VALUE;
        return this.f14054r.k(0L, 0L, this);
    }
}
