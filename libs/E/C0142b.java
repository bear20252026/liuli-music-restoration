package E;

import N3.AbstractC0419y;
import Q3.InterfaceC0445f;
import R3.C0461a;
import android.os.Build;
import android.view.View;
import androidx.lifecycle.J;
import j3.C0860g;
import k3.w0;
import m3.B1;
import m3.D1;
import s3.InterfaceC1488d;
import z0.C1847u0;

/* renamed from: E.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0142b implements InterfaceC0445f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1799n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f1800o;

    public /* synthetic */ C0142b(int i5, Object obj) {
        this.f1799n = i5;
        this.f1800o = obj;
    }

    @Override // Q3.InterfaceC0445f
    public final Object g(Object obj, InterfaceC1488d interfaceC1488d) {
        switch (this.f1799n) {
            case 0:
                v vVar = (v) this.f1800o;
                if (Build.VERSION.SDK_INT >= 34) {
                    i.f1820a.a(vVar.t(), (View) vVar.f1834o);
                } else {
                    vVar.getClass();
                }
                return o3.z.f13166a;
            case 1:
                ((C3.w) this.f1800o).f1301n = obj;
                throw new C0461a(this);
            case 2:
                C0860g.a((C0860g) this.f1800o);
                return o3.z.f13166a;
            case 3:
                ((w0) this.f1800o).e((String) obj);
                return o3.z.f13166a;
            case 4:
                ((Number) obj).intValue();
                D1 d12 = (D1) this.f1800o;
                if (!((Boolean) d12.f11947i.getValue()).booleanValue() && d12.e()) {
                    d12.i(true);
                    AbstractC0419y.s(J.l(d12), null, null, new B1(d12, null), 3);
                }
                return o3.z.f13166a;
            default:
                ((C1847u0) this.f1800o).f17701n.k(((Number) obj).floatValue());
                return o3.z.f13166a;
        }
    }
}
