package l3;

import java.util.List;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class d0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f11221o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.c f11222p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ List f11223q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(B3.c cVar, List list, int i5) {
        super(1);
        this.f11221o = i5;
        this.f11222p = cVar;
        this.f11223q = list;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f11221o) {
            case 0:
                return this.f11222p.invoke(this.f11223q.get(((Number) obj).intValue()));
            case 1:
                return this.f11222p.invoke(this.f11223q.get(((Number) obj).intValue()));
            case 2:
                return this.f11222p.invoke(this.f11223q.get(((Number) obj).intValue()));
            case 3:
                return this.f11222p.invoke(this.f11223q.get(((Number) obj).intValue()));
            case 4:
                return this.f11222p.invoke(this.f11223q.get(((Number) obj).intValue()));
            case AbstractC1557c.f15657f /* 5 */:
                return this.f11222p.invoke(this.f11223q.get(((Number) obj).intValue()));
            case AbstractC1557c.f15655d /* 6 */:
                return this.f11222p.invoke(this.f11223q.get(((Number) obj).intValue()));
            case 7:
                return this.f11222p.invoke(this.f11223q.get(((Number) obj).intValue()));
            case 8:
                return this.f11222p.invoke(this.f11223q.get(((Number) obj).intValue()));
            default:
                return this.f11222p.invoke(this.f11223q.get(((Number) obj).intValue()));
        }
    }
}
