package v;

import w0.AbstractC1623Q;
import w0.AbstractC1624S;
import w0.InterfaceC1618L;

/* renamed from: v.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1574u extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S[] f15710o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1575v f15711p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f15712q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1618L f15713r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int[] f15714s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1574u(AbstractC1624S[] abstractC1624SArr, C1575v c1575v, int i5, InterfaceC1618L interfaceC1618L, int[] iArr) {
        super(1);
        this.f15710o = abstractC1624SArr;
        this.f15711p = c1575v;
        this.f15712q = i5;
        this.f15713r = interfaceC1618L;
        this.f15714s = iArr;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        AbstractC1623Q abstractC1623Q = (AbstractC1623Q) obj;
        AbstractC1624S[] abstractC1624SArr = this.f15710o;
        int length = abstractC1624SArr.length;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            AbstractC1624S abstractC1624S = abstractC1624SArr[i5];
            int i7 = i6 + 1;
            C3.l.c(abstractC1624S);
            Object h5 = abstractC1624S.h();
            O o5 = h5 instanceof O ? (O) h5 : null;
            T0.k layoutDirection = this.f15713r.getLayoutDirection();
            C1575v c1575v = this.f15711p;
            c1575v.getClass();
            C1577x c1577x = o5 != null ? o5.f15606c : null;
            int i8 = this.f15712q;
            AbstractC1623Q.d(abstractC1623Q, abstractC1624S, c1577x != null ? c1577x.a(i8 - abstractC1624S.f16034n, layoutDirection) : c1575v.f15716b.a(0, i8 - abstractC1624S.f16034n, layoutDirection), this.f15714s[i6]);
            i5++;
            i6 = i7;
        }
        return o3.z.f13166a;
    }
}
