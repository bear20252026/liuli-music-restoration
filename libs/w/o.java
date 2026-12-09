package w;

import java.util.List;

/* loaded from: classes.dex */
public final class o extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final o f15915p = new o(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final o f15916q = new o(1, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f15917o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i5, int i6) {
        super(i5);
        this.f15917o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f15917o) {
            case 0:
                return o3.z.f13166a;
            default:
                List list = (List) obj;
                return new x(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
        }
    }
}
