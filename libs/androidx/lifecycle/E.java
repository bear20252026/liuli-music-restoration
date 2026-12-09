package androidx.lifecycle;

import A2.C0032v;
import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;

/* loaded from: classes.dex */
public class E extends Fragment {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f8525o = 0;

    /* renamed from: n, reason: collision with root package name */
    public C0032v f8526n;

    public final void a(EnumC0519n enumC0519n) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            C3.l.e(activity, "activity");
            J.f(activity, enumC0519n);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(EnumC0519n.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(EnumC0519n.ON_DESTROY);
        this.f8526n = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(EnumC0519n.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        C0032v c0032v = this.f8526n;
        if (c0032v != null) {
            ((B) c0032v.f311n).c();
        }
        a(EnumC0519n.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        C0032v c0032v = this.f8526n;
        if (c0032v != null) {
            B b5 = (B) c0032v.f311n;
            int i5 = b5.f8517n + 1;
            b5.f8517n = i5;
            if (i5 == 1 && b5.f8520q) {
                b5.f8522s.t(EnumC0519n.ON_START);
                b5.f8520q = false;
            }
        }
        a(EnumC0519n.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(EnumC0519n.ON_STOP);
    }
}
