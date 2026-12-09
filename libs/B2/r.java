package B2;

/* loaded from: classes.dex */
public final class r extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f627o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ M f628p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(M m2, int i5) {
        super(1);
        this.f627o = i5;
        this.f628p = m2;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f627o) {
            case 0:
                C3.l.f((F) obj, "destination");
                return Boolean.valueOf(!this.f628p.f506m.containsKey(Integer.valueOf(r2.f467t)));
            default:
                C3.l.f((F) obj, "destination");
                return Boolean.valueOf(!this.f628p.f506m.containsKey(Integer.valueOf(r2.f467t)));
        }
    }
}
