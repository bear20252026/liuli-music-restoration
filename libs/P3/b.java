package P3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o3.z;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f6452n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f6453o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f6454p;

    public /* synthetic */ b(Object obj, int i5, Object obj2) {
        this.f6452n = i5;
        this.f6453o = obj;
        this.f6454p = obj2;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f6452n) {
            case 0:
                S3.a.a((B3.c) this.f6453o, this.f6454p, (InterfaceC1493i) obj3);
                return z.f13166a;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V3.c.f7498h;
                V3.b bVar = (V3.b) this.f6454p;
                Object obj4 = bVar.f7496o;
                V3.c cVar = (V3.c) this.f6453o;
                atomicReferenceFieldUpdater.set(cVar, obj4);
                cVar.f(bVar.f7496o);
                return z.f13166a;
        }
    }
}
