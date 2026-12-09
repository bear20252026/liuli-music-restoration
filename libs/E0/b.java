package E0;

import N3.InterfaceC0417w;
import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import g0.L;
import java.util.function.Consumer;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class b extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f1864n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ f f1865o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ ScrollCaptureSession f1866p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Rect f1867q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Consumer f1868r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1865o = fVar;
        this.f1866p = scrollCaptureSession;
        this.f1867q = rect;
        this.f1868r = consumer;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new b(this.f1865o, this.f1866p, this.f1867q, this.f1868r, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f1864n;
        if (i5 == 0) {
            e3.d.a0(obj);
            ScrollCaptureSession scrollCaptureSession = this.f1866p;
            Rect rect = this.f1867q;
            T0.i iVar = new T0.i(rect.left, rect.top, rect.right, rect.bottom);
            this.f1864n = 1;
            obj = f.a(this.f1865o, scrollCaptureSession, iVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        this.f1868r.accept(L.C((T0.i) obj));
        return z.f13166a;
    }
}
