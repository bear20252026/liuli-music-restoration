package Q3;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: Q3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0440a extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public R3.y f6812n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f6813o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0446g f6814p;

    /* renamed from: q, reason: collision with root package name */
    public int f6815q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0440a(C0446g c0446g, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6814p = c0446g;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6813o = obj;
        this.f6815q |= Integer.MIN_VALUE;
        return this.f6814p.a(null, this);
    }
}
