package l3;

import java.util.List;

/* loaded from: classes.dex */
public final class o0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f11316o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.e f11317p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ List f11318q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0(B3.e eVar, List list, int i5) {
        super(1);
        this.f11316o = i5;
        this.f11317p = eVar;
        this.f11318q = list;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f11316o) {
            case 0:
                int intValue = ((Number) obj).intValue();
                return this.f11317p.invoke(Integer.valueOf(intValue), this.f11318q.get(intValue));
            case 1:
                int intValue2 = ((Number) obj).intValue();
                return this.f11317p.invoke(Integer.valueOf(intValue2), this.f11318q.get(intValue2));
            case 2:
                int intValue3 = ((Number) obj).intValue();
                return this.f11317p.invoke(Integer.valueOf(intValue3), this.f11318q.get(intValue3));
            case 3:
                int intValue4 = ((Number) obj).intValue();
                return this.f11317p.invoke(Integer.valueOf(intValue4), this.f11318q.get(intValue4));
            case 4:
                int intValue5 = ((Number) obj).intValue();
                return this.f11317p.invoke(Integer.valueOf(intValue5), this.f11318q.get(intValue5));
            default:
                int intValue6 = ((Number) obj).intValue();
                return this.f11317p.invoke(Integer.valueOf(intValue6), this.f11318q.get(intValue6));
        }
    }
}
