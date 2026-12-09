package V3;

import S3.r;
import java.util.concurrent.atomic.AtomicReferenceArray;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class k extends r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f7515e;

    public k(long j5, k kVar, int i5) {
        super(j5, kVar, i5);
        this.f7515e = new AtomicReferenceArray(j.f7514f);
    }

    @Override // S3.r
    public final int f() {
        return j.f7514f;
    }

    @Override // S3.r
    public final void g(int i5, InterfaceC1493i interfaceC1493i) {
        this.f7515e.set(i5, j.f7513e);
        h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f7176c + ", hashCode=" + hashCode() + ']';
    }
}
