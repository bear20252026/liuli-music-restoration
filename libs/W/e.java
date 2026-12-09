package W;

import java.util.Map;

/* loaded from: classes.dex */
public final class e extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final e f7532p = new e(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final e f7533q = new e(1, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f7534o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i5, int i6) {
        super(i5);
        this.f7534o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f7534o) {
            case 0:
                return new g((Map) obj);
            default:
                return obj;
        }
    }
}
