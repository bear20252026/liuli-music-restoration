package P3;

import N3.AbstractC0396a;
import N3.AbstractC0419y;
import N3.C0411p;
import N3.Z;
import N3.e0;
import N3.f0;
import java.util.concurrent.CancellationException;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class s extends AbstractC0396a implements t, k {

    /* renamed from: q, reason: collision with root package name */
    public final k f6505q;

    public s(InterfaceC1493i interfaceC1493i, g gVar) {
        super(interfaceC1493i, true);
        this.f6505q = gVar;
    }

    @Override // P3.v
    public final Object a(InterfaceC1488d interfaceC1488d) {
        return this.f6505q.a(interfaceC1488d);
    }

    @Override // N3.f0, N3.Y
    public final void c(CancellationException cancellationException) {
        Object obj = f0.f6064n.get(this);
        if (obj instanceof C0411p) {
            return;
        }
        if ((obj instanceof e0) && ((e0) obj).e()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new Z(E(), null, this);
        }
        y(cancellationException);
    }

    @Override // P3.w
    public final boolean d(Throwable th) {
        return this.f6505q.d(th);
    }

    @Override // N3.AbstractC0396a
    public final void i0(Throwable th, boolean z4) {
        if (this.f6505q.d(th) || z4) {
            return;
        }
        AbstractC0419y.n(th, this.f6046p);
    }

    @Override // P3.v
    public final c iterator() {
        return this.f6505q.iterator();
    }

    @Override // N3.AbstractC0396a
    public final void j0(Object obj) {
        this.f6505q.d(null);
    }

    @Override // P3.v
    public final Object l(InterfaceC1488d interfaceC1488d) {
        Object l5 = this.f6505q.l(interfaceC1488d);
        t3.a aVar = t3.a.f14864n;
        return l5;
    }

    @Override // P3.v
    public final Object n() {
        return this.f6505q.n();
    }

    @Override // P3.w
    public final Object p(Object obj) {
        return this.f6505q.p(obj);
    }

    @Override // P3.w
    public final Object r(Object obj, InterfaceC1488d interfaceC1488d) {
        return this.f6505q.r(obj, interfaceC1488d);
    }

    @Override // N3.f0
    public final void y(CancellationException cancellationException) {
        this.f6505q.c(cancellationException);
        w(cancellationException);
    }
}
