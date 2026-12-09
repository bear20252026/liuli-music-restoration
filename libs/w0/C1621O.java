package w0;

import y0.InterfaceC1768v;

/* renamed from: w0.O, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1621O extends Z.n implements InterfaceC1768v {

    /* renamed from: A, reason: collision with root package name */
    public B3.c f16030A;

    /* renamed from: B, reason: collision with root package name */
    public long f16031B;

    @Override // Z.n
    public final boolean E0() {
        return true;
    }

    @Override // y0.InterfaceC1768v
    public final void w(long j5) {
        if (T0.j.a(this.f16031B, j5)) {
            return;
        }
        this.f16030A.invoke(new T0.j(j5));
        this.f16031B = j5;
    }
}
