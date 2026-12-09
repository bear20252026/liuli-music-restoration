package q;

/* loaded from: classes.dex */
public final class Z extends C3.m implements B3.a {

    /* renamed from: p, reason: collision with root package name */
    public static final Z f13746p = new Z(0, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final Z f13747q = new Z(0, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f13748o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z(int i5, int i6) {
        super(i5);
        this.f13748o = i6;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f13748o) {
            case 0:
                return C1319C.f13662a;
            default:
                return new s0();
        }
    }
}
