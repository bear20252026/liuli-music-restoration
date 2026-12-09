package P2;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class j extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f6429n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ l f6430o;

    /* renamed from: p, reason: collision with root package name */
    public int f6431p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6430o = lVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6429n = obj;
        this.f6431p |= Integer.MIN_VALUE;
        return this.f6430o.b(null, this);
    }
}
