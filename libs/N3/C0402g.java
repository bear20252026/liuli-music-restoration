package N3;

/* renamed from: N3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0402g implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f6066n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f6067o;

    public /* synthetic */ C0402g(int i5, Object obj) {
        this.f6066n = i5;
        this.f6067o = obj;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        Throwable th = (Throwable) obj;
        switch (this.f6066n) {
            case 0:
                ((B3.c) this.f6067o).invoke(th);
                return o3.z.f13166a;
            default:
                ((V3.h) this.f6067o).c();
                return o3.z.f13166a;
        }
    }
}
