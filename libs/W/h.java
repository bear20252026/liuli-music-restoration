package W;

import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class h extends C3.m implements B3.a {

    /* renamed from: p, reason: collision with root package name */
    public static final h f7542p = new h(0, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final h f7543q = new h(0, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f7544o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i5, int i6) {
        super(i5);
        this.f7544o = i6;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f7544o) {
            case 0:
                return new g(new LinkedHashMap());
            default:
                return null;
        }
    }
}
