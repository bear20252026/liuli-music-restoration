package Q3;

import N3.C0403h;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class D implements N3.H {

    /* renamed from: n, reason: collision with root package name */
    public final F f6759n;

    /* renamed from: o, reason: collision with root package name */
    public final long f6760o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f6761p;

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC1488d f6762q;

    public D(F f5, long j5, Object obj, C0403h c0403h) {
        this.f6759n = f5;
        this.f6760o = j5;
        this.f6761p = obj;
        this.f6762q = c0403h;
    }

    @Override // N3.H
    public final void a() {
        F f5 = this.f6759n;
        synchronized (f5) {
            if (this.f6760o < f5.q()) {
                return;
            }
            Object[] objArr = f5.f6773u;
            C3.l.c(objArr);
            long j5 = this.f6760o;
            if (objArr[((int) j5) & (objArr.length - 1)] != this) {
                return;
            }
            AbstractC0448i.d(objArr, j5, AbstractC0448i.f6835c);
            f5.l();
        }
    }
}
