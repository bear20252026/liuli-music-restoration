package w0;

import f0.C0702f;

/* renamed from: w0.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1619M implements d0, InterfaceC1642l {

    /* renamed from: o, reason: collision with root package name */
    public static final C1619M f16027o = new C1619M(0);

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f16028n;

    public /* synthetic */ C1619M(int i5) {
        this.f16028n = i5;
    }

    @Override // w0.InterfaceC1642l
    public long a(long j5, long j6) {
        switch (this.f16028n) {
            case 1:
                float max = Math.max(C0702f.d(j6) / C0702f.d(j5), C0702f.b(j6) / C0702f.b(j5));
                return AbstractC1629X.a(max, max);
            case 2:
                float min = Math.min(C0702f.d(j6) / C0702f.d(j5), C0702f.b(j6) / C0702f.b(j5));
                return AbstractC1629X.a(min, min);
            default:
                if (C0702f.d(j5) <= C0702f.d(j6) && C0702f.b(j5) <= C0702f.b(j6)) {
                    return AbstractC1629X.a(1.0f, 1.0f);
                }
                float min2 = Math.min(C0702f.d(j6) / C0702f.d(j5), C0702f.b(j6) / C0702f.b(j5));
                return AbstractC1629X.a(min2, min2);
        }
    }

    @Override // w0.d0
    public void j(c0 c0Var) {
        c0Var.clear();
    }

    @Override // w0.d0
    public boolean n(Object obj, Object obj2) {
        return false;
    }

    public String toString() {
        switch (this.f16028n) {
            case 4:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }
}
