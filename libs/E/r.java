package E;

import C.C0081j0;
import G.P;
import H0.I;
import N3.Y;
import android.os.CancellationSignal;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements CancellationSignal.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1829a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1830b;

    public /* synthetic */ r(int i5, Object obj) {
        this.f1829a = i5;
        this.f1830b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        switch (this.f1829a) {
            case 0:
                P p4 = (P) this.f1830b;
                if (p4 != null) {
                    C0081j0 c0081j0 = p4.f2557d;
                    if (c0081j0 != null) {
                        c0081j0.f(I.f2846b);
                    }
                    C0081j0 c0081j02 = p4.f2557d;
                    if (c0081j02 == null) {
                        return;
                    }
                    c0081j02.g(I.f2846b);
                    return;
                }
                return;
            default:
                ((Y) this.f1830b).c(null);
                return;
        }
    }
}
