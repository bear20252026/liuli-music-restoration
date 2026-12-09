package e;

import C3.m;
import java.util.UUID;

/* renamed from: e.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0649b extends m implements B3.a {

    /* renamed from: p, reason: collision with root package name */
    public static final C0649b f9177p = new C0649b(0, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C0649b f9178q = new C0649b(0, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final C0649b f9179r = new C0649b(0, 2);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f9180o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0649b(int i5, int i6) {
        super(i5);
        this.f9180o = i6;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f9180o) {
            case 0:
                return UUID.randomUUID().toString();
            case 1:
                return null;
            default:
                return null;
        }
    }
}
