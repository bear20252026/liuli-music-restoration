package W;

import java.util.LinkedHashMap;
import java.util.Map;
import p3.AbstractC1288B;

/* loaded from: classes.dex */
public final class d extends C3.m implements B3.e {

    /* renamed from: p, reason: collision with root package name */
    public static final d f7529p = new d(2, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final d f7530q = new d(2, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f7531o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i5, int i6) {
        super(i5);
        this.f7531o = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f7531o) {
            case 0:
                g gVar = (g) obj2;
                LinkedHashMap M4 = AbstractC1288B.M(gVar.f7539a);
                for (f fVar : gVar.f7540b.values()) {
                    if (fVar.f7536b) {
                        Map c5 = fVar.f7537c.c();
                        boolean isEmpty = c5.isEmpty();
                        Object obj3 = fVar.f7535a;
                        if (isEmpty) {
                            M4.remove(obj3);
                        } else {
                            M4.put(obj3, c5);
                        }
                    }
                }
                if (M4.isEmpty()) {
                    return null;
                }
                return M4;
            default:
                return obj2;
        }
    }
}
