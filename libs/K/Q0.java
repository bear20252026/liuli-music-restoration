package K;

import w0.AbstractC1623Q;
import w0.AbstractC1624S;

/* loaded from: classes.dex */
public final class Q0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f3769o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S f3770p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f3771q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q0(int i5, int i6, AbstractC1624S abstractC1624S) {
        super(1);
        this.f3769o = i6;
        this.f3770p = abstractC1624S;
        this.f3771q = i5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f3769o) {
            case 0:
                AbstractC1623Q.d((AbstractC1623Q) obj, this.f3770p, 0, -this.f3771q);
                return o3.z.f13166a;
            default:
                AbstractC1623Q.d((AbstractC1623Q) obj, this.f3770p, -this.f3771q, 0);
                return o3.z.f13166a;
        }
    }
}
