package X;

/* renamed from: X.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0466a extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f7705o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.c f7706p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.c f7707q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0466a(B3.c cVar, B3.c cVar2, int i5) {
        super(1);
        this.f7705o = i5;
        this.f7706p = cVar;
        this.f7707q = cVar2;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        int i5;
        switch (this.f7705o) {
            case 0:
                l lVar = (l) obj;
                synchronized (n.f7749b) {
                    i5 = n.f7751d;
                    n.f7751d = i5 + 1;
                }
                return new C0468c(i5, lVar, this.f7706p, this.f7707q);
            case 1:
                this.f7706p.invoke(obj);
                this.f7707q.invoke(obj);
                return o3.z.f13166a;
            default:
                this.f7706p.invoke(obj);
                this.f7707q.invoke(obj);
                return o3.z.f13166a;
        }
    }
}
