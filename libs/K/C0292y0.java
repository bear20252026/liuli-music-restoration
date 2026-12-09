package K;

/* renamed from: K.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0292y0 extends C3.r implements I3.c {

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f4283u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0292y0(int i5, int i6, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i5);
        this.f4283u = i6;
    }

    @Override // B3.a
    public final Object a() {
        return get();
    }

    @Override // C3.d
    public final I3.a b() {
        C3.x.f1302a.getClass();
        return this;
    }

    @Override // I3.c
    public final Object get() {
        switch (this.f4283u) {
            case 0:
                return ((N.U0) this.f1282o).getValue();
            case 1:
                return this.f1282o.getClass().getSimpleName();
            case 2:
                return ((N.U0) this.f1282o).getValue();
            default:
                return ((N.U0) this.f1282o).getValue();
        }
    }
}
