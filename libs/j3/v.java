package j3;

import N3.InterfaceC0417w;
import android.net.Uri;
import java.util.Collections;
import s3.InterfaceC1488d;
import u1.G;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class v extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ x f10475n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ G f10476o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, G g5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10475n = xVar;
        this.f10476o = g5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new v(this.f10475n, this.f10476o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        v vVar = (v) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2);
        o3.z zVar = o3.z.f13166a;
        vVar.invokeSuspend(zVar);
        return zVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        Uri uri;
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        C0850A c0850a = this.f10475n.f10490b;
        c0850a.getClass();
        G g5 = this.f10476o;
        C3.l.f(g5, "item");
        u1.B b5 = g5.f14964b;
        if (b5 != null && (uri = b5.f14919a) != null && C3.l.a(uri.getScheme(), "lmusic")) {
            try {
                new B1.j(c0850a.f10388e.l(), new A1.o(uri, 0L, 1, null, Collections.emptyMap(), 0L, 1500000L, b5.f14924f, 0, null)).a();
            } catch (Throwable th) {
                e3.d.J(th);
            }
        }
        return o3.z.f13166a;
    }
}
