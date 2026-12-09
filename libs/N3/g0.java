package N3;

import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class g0 extends m0 {

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC1488d f6068q;

    public g0(InterfaceC1493i interfaceC1493i, B3.e eVar) {
        super(interfaceC1493i, false);
        this.f6068q = e4.l.v(eVar, this, this);
    }

    @Override // N3.f0
    public final void b0() {
        try {
            S3.a.j(o3.z.f13166a, e4.l.F(this.f6068q));
        } catch (Throwable th) {
            resumeWith(e3.d.J(th));
            throw th;
        }
    }
}
