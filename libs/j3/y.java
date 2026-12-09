package j3;

import D1.AbstractC0120e;
import D1.J;
import F1.C0152f;
import F1.V;
import F1.W;
import F1.Y;
import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final Context f10515a;

    /* renamed from: b, reason: collision with root package name */
    public final I1.h f10516b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0850A f10517c;

    public y(C0850A c0850a, Context context) {
        this.f10517c = c0850a;
        this.f10515a = context;
        this.f10516b = new I1.h(context, 0);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [F1.L, java.lang.Object] */
    public final AbstractC0120e[] a(Handler handler, J j5, J j6, J j7, J j8) {
        ArrayList arrayList = new ArrayList();
        I1.v vVar = I1.v.f3234o;
        arrayList.add(new O1.l(this.f10515a, this.f10516b, vVar, 5000L, handler, j5));
        Context context = this.f10515a;
        C3.l.f(context, "context");
        ?? obj = new Object();
        obj.f2282d = context;
        obj.f2283e = C0152f.f2423c;
        obj.f2285g = W.f2379a;
        obj.f2284f = new B2.C(new C0861h[]{this.f10517c.f10387d});
        obj.f2279a = false;
        obj.f2280b = false;
        x1.c.i(!obj.f2281c);
        obj.f2281c = true;
        if (((B2.C) obj.f2284f) == null) {
            obj.f2284f = new B2.C(new v1.d[0]);
        }
        if (((E.v) obj.f2286h) == null) {
            obj.f2286h = new E.v(context, 12);
        }
        arrayList.add(new Y(this.f10515a, this.f10516b, vVar, handler, j6, new V(obj)));
        arrayList.add(new L1.e(j7, handler.getLooper()));
        arrayList.add(new J1.b(j8, handler.getLooper()));
        arrayList.add(new P1.a());
        arrayList.add(new H1.h(H1.c.f2997b));
        return (AbstractC0120e[]) arrayList.toArray(new AbstractC0120e[0]);
    }
}
