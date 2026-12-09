package q;

import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* renamed from: q.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1341j extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public C1344m f13804n;

    /* renamed from: o, reason: collision with root package name */
    public long f13805o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f13806p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1344m f13807q;

    /* renamed from: r, reason: collision with root package name */
    public int f13808r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1341j(C1344m c1344m, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f13807q = c1344m;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f13806p = obj;
        this.f13808r |= Integer.MIN_VALUE;
        return this.f13807q.f(0L, null, this);
    }
}
