package W0;

import N.C0372q;
import o3.z;

/* loaded from: classes.dex */
public final class m extends C3.m implements B3.e {

    /* renamed from: p, reason: collision with root package name */
    public static final m f7585p = new m(2, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final m f7586q = new m(2, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f7587o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(int i5, int i6) {
        super(i5);
        this.f7587o = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f7587o) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                }
                return z.f13166a;
            default:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                }
                return z.f13166a;
        }
    }
}
