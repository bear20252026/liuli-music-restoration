package W0;

import android.os.Handler;
import android.os.Looper;
import o3.z;
import w0.InterfaceC1650t;

/* loaded from: classes.dex */
public final class h extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f7574o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ u f7575p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(u uVar, int i5) {
        super(1);
        this.f7574o = i5;
        this.f7575p = uVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f7574o) {
            case 0:
                InterfaceC1650t i5 = ((InterfaceC1650t) obj).i();
                C3.l.c(i5);
                this.f7575p.m(i5);
                return z.f13166a;
            case 1:
                T0.j jVar = new T0.j(((T0.j) obj).f7204a);
                u uVar = this.f7575p;
                uVar.m1setPopupContentSizefhxjrPA(jVar);
                uVar.n();
                return z.f13166a;
            default:
                B3.a aVar = (B3.a) obj;
                u uVar2 = this.f7575p;
                Handler handler = uVar2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    aVar.a();
                } else {
                    Handler handler2 = uVar2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new s(aVar, 0));
                    }
                }
                return z.f13166a;
        }
    }
}
