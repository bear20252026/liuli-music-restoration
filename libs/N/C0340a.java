package N;

import android.os.Looper;

/* renamed from: N.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0340a extends C3.m implements B3.a {

    /* renamed from: p, reason: collision with root package name */
    public static final C0340a f5600p = new C0340a(0, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C0340a f5601q = new C0340a(0, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f5602o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0340a(int i5, int i6) {
        super(i5);
        this.f5602o = i6;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f5602o) {
            case 0:
                return Looper.getMainLooper() != null ? D.f5467n : C0.f5466n;
            default:
                C0346d.z("Unexpected call to default provider");
                throw null;
        }
    }
}
