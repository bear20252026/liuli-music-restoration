package N;

import N3.AbstractC0419y;
import java.util.concurrent.CancellationException;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class S implements z0 {

    /* renamed from: n, reason: collision with root package name */
    public final B3.e f5575n;

    /* renamed from: o, reason: collision with root package name */
    public final S3.c f5576o;

    /* renamed from: p, reason: collision with root package name */
    public N3.m0 f5577p;

    public S(InterfaceC1493i interfaceC1493i, B3.e eVar) {
        this.f5575n = eVar;
        this.f5576o = AbstractC0419y.a(interfaceC1493i);
    }

    @Override // N.z0
    public final void a() {
        N3.m0 m0Var = this.f5577p;
        if (m0Var != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            m0Var.c(cancellationException);
        }
        this.f5577p = AbstractC0419y.s(this.f5576o, null, null, this.f5575n, 3);
    }

    @Override // N.z0
    public final void b() {
        N3.m0 m0Var = this.f5577p;
        if (m0Var != null) {
            m0Var.y(new U());
        }
        this.f5577p = null;
    }

    @Override // N.z0
    public final void d() {
        N3.m0 m0Var = this.f5577p;
        if (m0Var != null) {
            m0Var.y(new U());
        }
        this.f5577p = null;
    }
}
