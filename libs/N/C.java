package N;

import N3.C0403h;
import N3.InterfaceC0401f;
import android.view.Choreographer;

/* loaded from: classes.dex */
public final class C implements Choreographer.FrameCallback {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f5463n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0401f f5464o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.c f5465p;

    public C(B3.c cVar, C0403h c0403h) {
        this.f5464o = c0403h;
        this.f5465p = cVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j5) {
        Object J4;
        Object J5;
        InterfaceC0401f interfaceC0401f = this.f5464o;
        B3.c cVar = this.f5465p;
        switch (this.f5463n) {
            case 0:
                D d5 = D.f5467n;
                try {
                    J5 = cVar.invoke(Long.valueOf(j5));
                } catch (Throwable th) {
                    J5 = e3.d.J(th);
                }
                interfaceC0401f.resumeWith(J5);
                return;
            default:
                try {
                    J4 = cVar.invoke(Long.valueOf(j5));
                } catch (Throwable th2) {
                    J4 = e3.d.J(th2);
                }
                interfaceC0401f.resumeWith(J4);
                return;
        }
    }

    public C(C0403h c0403h, C0361k0 c0361k0, B3.c cVar) {
        this.f5464o = c0403h;
        this.f5465p = cVar;
    }
}
