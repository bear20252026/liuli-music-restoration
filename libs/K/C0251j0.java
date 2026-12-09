package K;

/* renamed from: K.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0251j0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4010o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0240f1 f4011p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.a f4012q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0251j0(C0240f1 c0240f1, B3.a aVar, int i5) {
        super(1);
        this.f4010o = i5;
        this.f4011p = c0240f1;
        this.f4012q = aVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f4010o) {
            case 0:
                if (!this.f4011p.c()) {
                    this.f4012q.a();
                }
                return o3.z.f13166a;
            default:
                if (!this.f4011p.c()) {
                    this.f4012q.a();
                }
                return o3.z.f13166a;
        }
    }
}
