package y;

import N.C0349e0;
import N.C0351f0;

/* renamed from: y.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1741f extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16861o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ D f16862p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1741f(D d5, int i5) {
        super(0);
        this.f16861o = i5;
        this.f16862p = d5;
    }

    @Override // B3.a
    public final Object a() {
        int j5;
        switch (this.f16861o) {
            case 0:
                return Integer.valueOf(this.f16862p.l());
            case 1:
                return Integer.valueOf(this.f16862p.l());
            case 2:
                D d5 = this.f16862p;
                return Integer.valueOf(d5.f16802j.b() ? d5.f16811s.j() : d5.j());
            default:
                D d6 = this.f16862p;
                if (d6.f16802j.b()) {
                    C0351f0 c0351f0 = d6.f16810r;
                    j5 = c0351f0.j() != -1 ? c0351f0.j() : Math.abs(((C0349e0) d6.f16795c.f4579d).j()) >= Math.abs(Math.min(d6.f16808p.B(I.f16829a), ((float) d6.m()) / 2.0f) / ((float) d6.m())) ? ((Boolean) d6.f16791E.getValue()).booleanValue() ? d6.f16796d + 1 : d6.f16796d : d6.j();
                } else {
                    j5 = d6.j();
                }
                return Integer.valueOf(d6.i(j5));
        }
    }
}
