package L2;

import w0.AbstractC1623Q;
import w0.AbstractC1624S;

/* loaded from: classes.dex */
public final /* synthetic */ class v implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4970n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S f4971o;

    public /* synthetic */ v(AbstractC1624S abstractC1624S, int i5) {
        this.f4970n = i5;
        this.f4971o = abstractC1624S;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        AbstractC1623Q abstractC1623Q = (AbstractC1623Q) obj;
        switch (this.f4970n) {
            case 0:
                AbstractC1623Q.d(abstractC1623Q, this.f4971o, 0, 0);
                return o3.z.f13166a;
            default:
                AbstractC1623Q.f(abstractC1623Q, this.f4971o, 0, 0);
                return o3.z.f13166a;
        }
    }
}
