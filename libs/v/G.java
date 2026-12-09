package v;

import y0.h0;

/* loaded from: classes.dex */
public final class G extends Z.n implements h0 {

    /* renamed from: A, reason: collision with root package name */
    public float f15585A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f15586B;

    @Override // y0.h0
    public final Object u0(Object obj) {
        O o5 = obj instanceof O ? (O) obj : null;
        if (o5 == null) {
            o5 = new O();
        }
        o5.f15604a = this.f15585A;
        o5.f15605b = this.f15586B;
        return o5;
    }
}
