package C;

import f0.C0699c;

/* renamed from: C.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0097s extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1015o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ G.P f1016p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0097s(G.P p4, int i5) {
        super(1);
        this.f1015o = i5;
        this.f1016p = p4;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f1015o) {
            case 0:
                return new r(0, this.f1016p);
            default:
                long j5 = ((C0699c) obj).f9515a;
                this.f1016p.t();
                return o3.z.f13166a;
        }
    }
}
