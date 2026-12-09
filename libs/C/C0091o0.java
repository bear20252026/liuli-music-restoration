package C;

/* renamed from: C.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0091o0 extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f970o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0100t0 f971p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0091o0(InterfaceC0100t0 interfaceC0100t0, int i5) {
        super(0);
        this.f970o = i5;
        this.f971p = interfaceC0100t0;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f970o) {
            case 0:
                this.f971p.a();
                return o3.z.f13166a;
            default:
                this.f971p.onCancel();
                return o3.z.f13166a;
        }
    }
}
