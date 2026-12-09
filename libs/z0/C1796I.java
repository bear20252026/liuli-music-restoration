package z0;

import android.view.PointerIcon;
import android.view.View;
import s0.C1466a;
import s0.InterfaceC1478m;

/* renamed from: z0.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1796I {

    /* renamed from: a, reason: collision with root package name */
    public static final C1796I f17374a = new Object();

    public final void a(View view, InterfaceC1478m interfaceC1478m) {
        PointerIcon systemIcon = interfaceC1478m instanceof C1466a ? PointerIcon.getSystemIcon(view.getContext(), ((C1466a) interfaceC1478m).f14601b) : PointerIcon.getSystemIcon(view.getContext(), 1000);
        if (C3.l.a(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
