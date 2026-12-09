package C;

import v.AbstractC1557c;
import w0.AbstractC1623Q;
import w0.AbstractC1624S;

/* loaded from: classes.dex */
public final class P0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f792o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S f793p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P0(AbstractC1624S abstractC1624S, int i5) {
        super(1);
        this.f792o = i5;
        this.f793p = abstractC1624S;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f792o) {
            case 0:
                AbstractC1623Q.f((AbstractC1623Q) obj, this.f793p, 0, 0);
                return o3.z.f13166a;
            case 1:
                AbstractC1623Q.d((AbstractC1623Q) obj, this.f793p, 0, 0);
                return o3.z.f13166a;
            case 2:
                AbstractC1623Q.d((AbstractC1623Q) obj, this.f793p, 0, 0);
                return o3.z.f13166a;
            case 3:
                AbstractC1623Q.f((AbstractC1623Q) obj, this.f793p, 0, 0);
                return o3.z.f13166a;
            case 4:
                AbstractC1623Q.f((AbstractC1623Q) obj, this.f793p, 0, 0);
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                AbstractC1623Q.d((AbstractC1623Q) obj, this.f793p, 0, 0);
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                AbstractC1623Q.d((AbstractC1623Q) obj, this.f793p, 0, 0);
                return o3.z.f13166a;
            case 7:
                AbstractC1623Q.d((AbstractC1623Q) obj, this.f793p, 0, 0);
                return o3.z.f13166a;
            case 8:
                AbstractC1623Q.f((AbstractC1623Q) obj, this.f793p, 0, 0);
                return o3.z.f13166a;
            case AbstractC1557c.f15654c /* 9 */:
                AbstractC1623Q.f((AbstractC1623Q) obj, this.f793p, 0, 0);
                return o3.z.f13166a;
            case AbstractC1557c.f15656e /* 10 */:
                AbstractC1623Q abstractC1623Q = (AbstractC1623Q) obj;
                T0.k b5 = abstractC1623Q.b();
                T0.k kVar = T0.k.f7205n;
                AbstractC1624S abstractC1624S = this.f793p;
                if (b5 == kVar || abstractC1623Q.c() == 0) {
                    AbstractC1623Q.a(abstractC1623Q, abstractC1624S);
                    abstractC1624S.k0(T0.h.c(0L, abstractC1624S.f16038r), 0.0f, null);
                } else {
                    int i5 = (int) 0;
                    long a5 = m4.l.a((abstractC1623Q.c() - abstractC1624S.f16034n) - i5, i5);
                    AbstractC1623Q.a(abstractC1623Q, abstractC1624S);
                    abstractC1624S.k0(T0.h.c(a5, abstractC1624S.f16038r), 0.0f, null);
                }
                return o3.z.f13166a;
            case 11:
                AbstractC1623Q.f((AbstractC1623Q) obj, this.f793p, 0, 0);
                return o3.z.f13166a;
            case 12:
                AbstractC1623Q.f((AbstractC1623Q) obj, this.f793p, 0, 0);
                return o3.z.f13166a;
            default:
                AbstractC1623Q.g((AbstractC1623Q) obj, this.f793p, 0, 0);
                return o3.z.f13166a;
        }
    }
}
