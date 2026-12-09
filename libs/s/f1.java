package s;

import o3.InterfaceC1230e;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class f1 extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public g1 f14455n;

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC1230e f14456o;

    /* renamed from: p, reason: collision with root package name */
    public B3.a f14457p;

    /* renamed from: q, reason: collision with root package name */
    public float f14458q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f14459r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ g1 f14460s;

    /* renamed from: t, reason: collision with root package name */
    public int f14461t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(g1 g1Var, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f14460s = g1Var;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f14459r = obj;
        this.f14461t |= Integer.MIN_VALUE;
        return this.f14460s.a(null, null, this);
    }
}
