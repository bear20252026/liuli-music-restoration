package K;

import N.C0372q;
import o3.InterfaceC1230e;

/* renamed from: K.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0285v extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4194o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f4195p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f4196q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1230e f4197r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0285v(long j5, Object obj, B3.e eVar, int i5) {
        super(2);
        this.f4194o = i5;
        this.f4195p = j5;
        this.f4196q = obj;
        this.f4197r = eVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4194o) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    L.u.a(this.f4195p, ((T1) c0372q.l(U1.f3823a)).f3809m, V.f.b(1327513942, new C2.l((v.L) this.f4196q, 4, (V.a) ((B3.f) this.f4197r)), c0372q), c0372q, 384);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    L.N.b(this.f4195p, (H0.J) this.f4196q, (B3.e) this.f4197r, c0372q2, 0);
                }
                return o3.z.f13166a;
        }
    }
}
