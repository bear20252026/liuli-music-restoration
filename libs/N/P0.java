package N;

import Q3.InterfaceC0445f;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class P0 implements InterfaceC0445f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f5562n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0369o0 f5563o;

    public /* synthetic */ P0(C0369o0 c0369o0, int i5) {
        this.f5562n = i5;
        this.f5563o = c0369o0;
    }

    @Override // Q3.InterfaceC0445f
    public final Object g(Object obj, InterfaceC1488d interfaceC1488d) {
        switch (this.f5562n) {
            case 0:
                this.f5563o.setValue(obj);
                return o3.z.f13166a;
            default:
                this.f5563o.setValue(obj);
                return o3.z.f13166a;
        }
    }
}
