package p;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: p.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1243c0 extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public C1245d0 f13340n;

    /* renamed from: o, reason: collision with root package name */
    public Object f13341o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f13342p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1245d0 f13343q;

    /* renamed from: r, reason: collision with root package name */
    public int f13344r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1243c0(C1245d0 c1245d0, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f13343q = c1245d0;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f13342p = obj;
        this.f13344r |= Integer.MIN_VALUE;
        return C1245d0.f1(this.f13343q, this);
    }
}
