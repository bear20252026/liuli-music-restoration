package E0;

import C3.m;
import o3.z;

/* loaded from: classes.dex */
public final class d extends m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final d f1877p = new d(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final d f1878q = new d(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final d f1879r = new d(1, 2);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1880o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i5, int i6) {
        super(i5);
        this.f1880o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f1880o) {
            case 0:
                ((Number) obj).longValue();
                return z.f13166a;
            case 1:
                return Integer.valueOf(((l) obj).f1900b);
            default:
                T0.i iVar = ((l) obj).f1901c;
                return Integer.valueOf(iVar.f7203d - iVar.f7201b);
        }
    }
}
