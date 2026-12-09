package K;

import android.window.OnBackInvokedCallback;

/* loaded from: classes.dex */
public final /* synthetic */ class Q implements OnBackInvokedCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3767a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B3.a f3768b;

    public /* synthetic */ Q(B3.a aVar, int i5) {
        this.f3767a = i5;
        this.f3768b = aVar;
    }

    public final void onBackInvoked() {
        switch (this.f3767a) {
            case 0:
                this.f3768b.a();
                return;
            case 1:
                B3.a aVar = this.f3768b;
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
            default:
                B3.a aVar2 = this.f3768b;
                C3.l.f(aVar2, "$onBackInvoked");
                aVar2.a();
                return;
        }
    }
}
