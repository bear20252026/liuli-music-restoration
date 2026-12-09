package m3;

import java.util.List;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class C1 extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public D1 f11925n;

    /* renamed from: o, reason: collision with root package name */
    public D1 f11926o;

    /* renamed from: p, reason: collision with root package name */
    public List f11927p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f11928q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ D1 f11929r;

    /* renamed from: s, reason: collision with root package name */
    public int f11930s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1(D1 d12, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f11929r = d12;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f11928q = obj;
        this.f11930s |= Integer.MIN_VALUE;
        return this.f11929r.h(this);
    }
}
