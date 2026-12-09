package y;

import java.util.List;

/* renamed from: y.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1738c extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final C1738c f16840p = new C1738c(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C1738c f16841q = new C1738c(1, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16842o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1738c(int i5, int i6) {
        super(i5);
        this.f16842o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f16842o) {
            case 0:
                List list = (List) obj;
                Object obj2 = list.get(0);
                C3.l.d(obj2, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) obj2).intValue();
                Object obj3 = list.get(1);
                C3.l.d(obj3, "null cannot be cast to non-null type kotlin.Float");
                return new C1739d(intValue, ((Float) obj3).floatValue(), new e4.o(1, list));
            default:
                return o3.z.f13166a;
        }
    }
}
