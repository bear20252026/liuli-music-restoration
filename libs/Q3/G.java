package Q3;

import N3.C0403h;
import R3.AbstractC0462b;
import R3.AbstractC0464d;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class G extends AbstractC0464d {

    /* renamed from: a, reason: collision with root package name */
    public long f6778a;

    /* renamed from: b, reason: collision with root package name */
    public C0403h f6779b;

    @Override // R3.AbstractC0464d
    public final boolean a(AbstractC0462b abstractC0462b) {
        F f5 = (F) abstractC0462b;
        if (this.f6778a >= 0) {
            return false;
        }
        long j5 = f5.f6774v;
        if (j5 < f5.f6775w) {
            f5.f6775w = j5;
        }
        this.f6778a = j5;
        return true;
    }

    @Override // R3.AbstractC0464d
    public final InterfaceC1488d[] b(AbstractC0462b abstractC0462b) {
        long j5 = this.f6778a;
        this.f6778a = -1L;
        this.f6779b = null;
        return ((F) abstractC0462b).w(j5);
    }
}
