package Q3;

import R3.AbstractC0462b;
import R3.AbstractC0463c;
import R3.AbstractC0464d;
import java.util.concurrent.atomic.AtomicReference;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class U extends AbstractC0464d {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f6810a = new AtomicReference(null);

    @Override // R3.AbstractC0464d
    public final boolean a(AbstractC0462b abstractC0462b) {
        AtomicReference atomicReference = this.f6810a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(AbstractC0448i.f6836d);
        return true;
    }

    @Override // R3.AbstractC0464d
    public final InterfaceC1488d[] b(AbstractC0462b abstractC0462b) {
        this.f6810a.set(null);
        return AbstractC0463c.f6958a;
    }
}
