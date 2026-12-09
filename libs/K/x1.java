package K;

/* loaded from: classes.dex */
public final class x1 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4266o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f4267p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f4268q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x1(int i5, Object obj, boolean z4) {
        super(1);
        this.f4266o = i5;
        this.f4267p = z4;
        this.f4268q = obj;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        o3.z zVar = o3.z.f13166a;
        Object obj2 = this.f4268q;
        boolean z4 = this.f4267p;
        switch (this.f4266o) {
            case 0:
                F0.i iVar = (F0.i) obj;
                if (!z4) {
                    I3.d[] dVarArr = F0.s.f2218a;
                    iVar.e(F0.p.f2197i, zVar);
                }
                C0278s1 c0278s1 = new C0278s1((D1) obj2, 1);
                I3.d[] dVarArr2 = F0.s.f2218a;
                iVar.e(F0.h.f2133g, new F0.a(null, c0278s1));
                return zVar;
            default:
                ((g0.O) obj).e(!z4 && ((Boolean) ((B3.a) obj2).a()).booleanValue());
                return zVar;
        }
    }
}
