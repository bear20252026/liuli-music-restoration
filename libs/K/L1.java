package K;

import g0.C0743u;
import g0.InterfaceC0744v;
import o3.InterfaceC1230e;

/* loaded from: classes.dex */
public final /* synthetic */ class L1 implements InterfaceC0744v, C3.h {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ B3.a f3711n;

    public L1(C0292y0 c0292y0) {
        this.f3711n = c0292y0;
    }

    @Override // g0.InterfaceC0744v
    public final /* synthetic */ long a() {
        return ((C0743u) this.f3711n.a()).f9689a;
    }

    @Override // C3.h
    public final InterfaceC1230e b() {
        return this.f3711n;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC0744v) || !(obj instanceof C3.h)) {
            return false;
        }
        return C3.l.a(this.f3711n, ((C3.h) obj).b());
    }

    public final int hashCode() {
        return this.f3711n.hashCode();
    }
}
