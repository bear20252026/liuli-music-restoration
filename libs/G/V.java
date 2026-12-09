package G;

import N.InterfaceC0341a0;
import android.os.Build;
import androidx.compose.foundation.MagnifierElement;
import q.A0;
import q.AbstractC1336g0;
import q.y0;

/* loaded from: classes.dex */
public final class V extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2585o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ T0.b f2586p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f2587q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ V(T0.b bVar, InterfaceC0341a0 interfaceC0341a0, int i5) {
        super(1);
        this.f2585o = i5;
        this.f2586p = bVar;
        this.f2587q = interfaceC0341a0;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f2585o) {
            case 0:
                long j5 = ((T0.g) obj).f7197a;
                float b5 = T0.g.b(j5);
                T0.b bVar = this.f2586p;
                this.f2587q.setValue(new T0.j(q0.c.d(bVar.Q(b5), bVar.Q(T0.g.a(j5)))));
                return o3.z.f13166a;
            default:
                Z.l lVar = Z.l.f7932b;
                F0.r rVar = new F0.r((B3.a) obj, 1);
                V v4 = new V(this.f2586p, this.f2587q, 0);
                if (AbstractC1336g0.a()) {
                    return AbstractC1336g0.a() ? new MagnifierElement(rVar, null, v4, Float.NaN, true, 9205357640488583168L, Float.NaN, Float.NaN, true, Build.VERSION.SDK_INT == 28 ? y0.f13928a : A0.f13654a) : lVar;
                }
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
    }
}
