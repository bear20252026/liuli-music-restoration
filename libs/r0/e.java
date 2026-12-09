package r0;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class e extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public f f14056n;

    /* renamed from: o, reason: collision with root package name */
    public long f14057o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f14058p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ f f14059q;

    /* renamed from: r, reason: collision with root package name */
    public int f14060r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14059q = fVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14058p = obj;
        this.f14060r |= Integer.MIN_VALUE;
        return this.f14059q.g0(0L, this);
    }
}
