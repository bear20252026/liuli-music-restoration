package Q3;

import N3.Y;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class S extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public T f6800n;

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC0445f f6801o;

    /* renamed from: p, reason: collision with root package name */
    public U f6802p;

    /* renamed from: q, reason: collision with root package name */
    public Y f6803q;

    /* renamed from: r, reason: collision with root package name */
    public Object f6804r;

    /* renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f6805s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ T f6806t;

    /* renamed from: u, reason: collision with root package name */
    public int f6807u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(T t4, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f6806t = t4;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f6805s = obj;
        this.f6807u |= Integer.MIN_VALUE;
        this.f6806t.a(null, this);
        return t3.a.f14864n;
    }
}
