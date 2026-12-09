package q;

/* loaded from: classes.dex */
public final class G0 extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f13686o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ H0 f13687p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G0(H0 h02, int i5) {
        super(0);
        this.f13686o = i5;
        this.f13687p = h02;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f13686o) {
            case 0:
                return Boolean.valueOf(this.f13687p.f() > 0);
            default:
                H0 h02 = this.f13687p;
                return Boolean.valueOf(h02.f13693a.j() < h02.f13696d.j());
        }
    }
}
