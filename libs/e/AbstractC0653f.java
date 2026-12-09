package e;

import C3.l;
import J3.m;
import N.C0372q;
import N.C0389z;
import N.V;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import d.C0627E;
import d.InterfaceC0626D;

/* renamed from: e.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0653f {

    /* renamed from: a, reason: collision with root package name */
    public static final C0389z f9184a = new C0389z(C0649b.f9179r, V.f5595s);

    public static InterfaceC0626D a(C0372q c0372q) {
        c0372q.Y(-2068013981);
        InterfaceC0626D interfaceC0626D = (InterfaceC0626D) c0372q.l(f9184a);
        c0372q.Y(1680121597);
        if (interfaceC0626D == null) {
            View view = (View) c0372q.l(AndroidCompositionLocals_androidKt.f8494f);
            l.f(view, "<this>");
            interfaceC0626D = (InterfaceC0626D) m.u0(m.w0(m.v0(view, C0627E.f9065q), C0627E.f9066r));
        }
        c0372q.q(false);
        if (interfaceC0626D == null) {
            Object obj = (Context) c0372q.l(AndroidCompositionLocals_androidKt.f8490b);
            while (true) {
                if (!(obj instanceof ContextWrapper)) {
                    obj = null;
                    break;
                }
                if (obj instanceof InterfaceC0626D) {
                    break;
                }
                obj = ((ContextWrapper) obj).getBaseContext();
            }
            interfaceC0626D = (InterfaceC0626D) obj;
        }
        c0372q.q(false);
        return interfaceC0626D;
    }
}
