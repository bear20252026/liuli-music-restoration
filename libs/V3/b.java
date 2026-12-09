package V3;

import N3.AbstractC0413s;
import N3.C0402g;
import N3.C0403h;
import N3.InterfaceC0401f;
import N3.x0;
import Q1.n;
import S3.r;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o3.z;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class b implements InterfaceC0401f, x0 {

    /* renamed from: n, reason: collision with root package name */
    public final C0403h f7495n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f7496o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ c f7497p;

    public b(c cVar, C0403h c0403h, Object obj) {
        this.f7497p = cVar;
        this.f7495n = c0403h;
        this.f7496o = obj;
    }

    @Override // N3.x0
    public final void a(r rVar, int i5) {
        this.f7495n.a(rVar, i5);
    }

    @Override // N3.InterfaceC0401f
    public final boolean b() {
        return this.f7495n.b();
    }

    @Override // N3.InterfaceC0401f
    public final void e(AbstractC0413s abstractC0413s) {
        this.f7495n.e(abstractC0413s);
    }

    @Override // s3.InterfaceC1488d
    public final InterfaceC1493i getContext() {
        return this.f7495n.f6073r;
    }

    @Override // N3.InterfaceC0401f
    public final n h(Object obj, B3.f fVar) {
        c cVar = this.f7497p;
        P3.b bVar = new P3.b(cVar, 1, this);
        n h5 = this.f7495n.h((z) obj, bVar);
        if (h5 != null) {
            c.f7498h.set(cVar, this.f7496o);
        }
        return h5;
    }

    @Override // N3.InterfaceC0401f
    public final void k(Object obj, B3.f fVar) {
        z zVar = z.f13166a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f7498h;
        Object obj2 = this.f7496o;
        c cVar = this.f7497p;
        atomicReferenceFieldUpdater.set(cVar, obj2);
        O3.d dVar = new O3.d(cVar, 1, this);
        C0403h c0403h = this.f7495n;
        c0403h.C(zVar, c0403h.f6019p, new C0402g(0, dVar));
    }

    @Override // N3.InterfaceC0401f
    public final boolean m(Throwable th) {
        return this.f7495n.m(th);
    }

    @Override // s3.InterfaceC1488d
    public final void resumeWith(Object obj) {
        this.f7495n.resumeWith(obj);
    }

    @Override // N3.InterfaceC0401f
    public final void v(Object obj) {
        this.f7495n.v(obj);
    }
}
