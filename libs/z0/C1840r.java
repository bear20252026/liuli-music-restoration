package z0;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: z0.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1840r extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f17619n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1842s f17620o;

    /* renamed from: p, reason: collision with root package name */
    public int f17621p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1840r(C1842s c1842s, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f17620o = c1842s;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f17619n = obj;
        this.f17621p |= Integer.MIN_VALUE;
        this.f17620o.J(null, this);
        return t3.a.f14864n;
    }
}
