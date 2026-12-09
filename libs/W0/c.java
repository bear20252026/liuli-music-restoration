package W0;

import java.util.UUID;

/* loaded from: classes.dex */
public final class c extends C3.m implements B3.a {

    /* renamed from: p, reason: collision with root package name */
    public static final c f7559p = new c(0, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final c f7560q = new c(0, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final c f7561r = new c(0, 2);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f7562o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i5, int i6) {
        super(i5);
        this.f7562o = i6;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f7562o) {
            case 0:
                return UUID.randomUUID();
            case 1:
                return "DEFAULT_TEST_TAG";
            default:
                return UUID.randomUUID();
        }
    }
}
