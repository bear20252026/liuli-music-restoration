package L2;

import Q3.InterfaceC0445f;
import o3.InterfaceC1230e;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements InterfaceC0445f, C3.h {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f4938n;

    public l(r rVar) {
        this.f4938n = rVar;
    }

    @Override // C3.h
    public final InterfaceC1230e b() {
        return new C3.a(2, 4, r.class, this.f4938n, "updateState", "updateState(Lcoil/compose/AsyncImagePainter$State;)V");
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC0445f) && (obj instanceof C3.h)) {
            return b().equals(((C3.h) obj).b());
        }
        return false;
    }

    @Override // Q3.InterfaceC0445f
    public final Object g(Object obj, InterfaceC1488d interfaceC1488d) {
        this.f4938n.k((i) obj);
        t3.a aVar = t3.a.f14864n;
        return o3.z.f13166a;
    }

    public final int hashCode() {
        return b().hashCode();
    }
}
