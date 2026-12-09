package z0;

import N.C0388y0;
import N3.InterfaceC0417w;
import Q3.AbstractC0448i;
import android.view.View;
import com.liuli.music.R;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class X0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f17468n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0388y0 f17469o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ View f17470p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X0(C0388y0 c0388y0, View view, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f17469o = c0388y0;
        this.f17470p = view;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new X0(this.f17469o, this.f17470p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((X0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [B3.e, u3.i] */
    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f17468n;
        o3.z zVar = o3.z.f13166a;
        C0388y0 c0388y0 = this.f17469o;
        View view = this.f17470p;
        try {
            if (i5 == 0) {
                e3.d.a0(obj);
                this.f17468n = 1;
                Object h5 = AbstractC0448i.h(c0388y0.f5810r, new AbstractC1548i(2, null), this);
                if (h5 != aVar) {
                    h5 = zVar;
                }
                if (h5 == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e3.d.a0(obj);
            }
            if (g1.b(view) == c0388y0) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            return zVar;
        } finally {
            if (g1.b(view) == c0388y0) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
        }
    }
}
