package p;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: p.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1241b0 extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public C1245d0 f13324n;

    /* renamed from: o, reason: collision with root package name */
    public Object f13325o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f13326p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1245d0 f13327q;

    /* renamed from: r, reason: collision with root package name */
    public int f13328r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1241b0(C1245d0 c1245d0, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f13327q = c1245d0;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f13326p = obj;
        this.f13328r |= Integer.MIN_VALUE;
        return C1245d0.e1(this.f13327q, this);
    }
}
