package y;

import p.InterfaceC1260l;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: y.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1734A extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public D f16770n;

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC1260l f16771o;

    /* renamed from: p, reason: collision with root package name */
    public int f16772p;

    /* renamed from: q, reason: collision with root package name */
    public float f16773q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f16774r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ D f16775s;

    /* renamed from: t, reason: collision with root package name */
    public int f16776t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1734A(D d5, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f16775s = d5;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f16774r = obj;
        this.f16776t |= Integer.MIN_VALUE;
        return this.f16775s.f(0, 0.0f, null, this);
    }
}
