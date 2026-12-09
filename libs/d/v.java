package d;

/* loaded from: classes.dex */
public final class v extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f9131o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0625C f9132p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(C0625C c0625c, int i5) {
        super(0);
        this.f9131o = i5;
        this.f9132p = c0625c;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f9131o) {
            case 0:
                this.f9132p.d();
                return o3.z.f13166a;
            case 1:
                this.f9132p.c();
                return o3.z.f13166a;
            default:
                this.f9132p.d();
                return o3.z.f13166a;
        }
    }
}
