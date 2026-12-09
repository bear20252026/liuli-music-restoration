package r0;

import B2.C;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: r0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1379b extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f14044n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C f14045o;

    /* renamed from: p, reason: collision with root package name */
    public int f14046p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1379b(C c5, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14045o = c5;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14044n = obj;
        this.f14046p |= Integer.MIN_VALUE;
        return this.f14045o.E(0L, 0L, this);
    }
}
