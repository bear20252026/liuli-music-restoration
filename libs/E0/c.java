package E0;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class c extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public f f1869n;

    /* renamed from: o, reason: collision with root package name */
    public Object f1870o;

    /* renamed from: p, reason: collision with root package name */
    public T0.i f1871p;

    /* renamed from: q, reason: collision with root package name */
    public int f1872q;

    /* renamed from: r, reason: collision with root package name */
    public int f1873r;

    /* renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f1874s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ f f1875t;

    /* renamed from: u, reason: collision with root package name */
    public int f1876u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f1875t = fVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f1874s = obj;
        this.f1876u |= Integer.MIN_VALUE;
        return f.a(this.f1875t, null, null, this);
    }
}
