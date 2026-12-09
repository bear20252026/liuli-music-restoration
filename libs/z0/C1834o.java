package z0;

import N3.InterfaceC0417w;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import e0.AbstractC0661d;
import e0.C0659b;
import e0.InterfaceC0664g;
import f0.C0700d;
import p3.AbstractC1291E;
import q0.C1357a;

/* renamed from: z0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1834o extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f17590o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1842s f17591p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1834o(C1842s c1842s, int i5) {
        super(1);
        this.f17590o = i5;
        this.f17591p = c1842s;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        C0659b c0659b;
        switch (this.f17590o) {
            case 0:
                KeyEvent keyEvent = ((q0.b) obj).f13946a;
                C1842s c1842s = this.f17591p;
                c1842s.getClass();
                long B4 = q0.c.B(keyEvent);
                if (C1357a.a(B4, C1357a.f13938h)) {
                    c0659b = new C0659b(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (C1357a.a(B4, C1357a.f13936f)) {
                    c0659b = new C0659b(4);
                } else if (C1357a.a(B4, C1357a.f13935e)) {
                    c0659b = new C0659b(3);
                } else {
                    c0659b = C1357a.a(B4, C1357a.f13933c) ? true : C1357a.a(B4, C1357a.f13941k) ? new C0659b(5) : C1357a.a(B4, C1357a.f13934d) ? true : C1357a.a(B4, C1357a.f13942l) ? new C0659b(6) : C1357a.a(B4, C1357a.f13937g) ? true : C1357a.a(B4, C1357a.f13939i) ? true : C1357a.a(B4, C1357a.f13943m) ? new C0659b(7) : C1357a.a(B4, C1357a.f13932b) ? true : C1357a.a(B4, C1357a.f13940j) ? new C0659b(8) : null;
                }
                if (c0659b == null || !AbstractC1291E.p(q0.c.M(keyEvent), 2)) {
                    return Boolean.FALSE;
                }
                C0700d y2 = c1842s.y();
                InterfaceC0664g focusOwner = c1842s.getFocusOwner();
                C1832n c1832n = new C1832n(c0659b, 1);
                int i5 = c0659b.f9198a;
                Boolean d5 = ((androidx.compose.ui.focus.b) focusOwner).d(i5, y2, c1832n);
                if (d5 != null ? d5.booleanValue() : true) {
                    return Boolean.TRUE;
                }
                if (!(C0659b.a(i5, 1) ? true : C0659b.a(i5, 2))) {
                    return Boolean.FALSE;
                }
                Integer J4 = AbstractC0661d.J(i5);
                if (J4 == null) {
                    throw new IllegalStateException("Invalid focus direction".toString());
                }
                int intValue = J4.intValue();
                Rect D4 = y2 != null ? g0.L.D(y2) : null;
                if (D4 == null) {
                    throw new IllegalStateException("Invalid rect".toString());
                }
                View view = c1842s;
                while (true) {
                    if (view != null) {
                        FocusFinder focusFinder = FocusFinder.getInstance();
                        View rootView = c1842s.getRootView();
                        C3.l.d(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                        view = focusFinder.findNextFocus((ViewGroup) rootView, view, intValue);
                        if (view != null) {
                            if (!view.equals(c1842s)) {
                                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                                    if (parent == c1842s) {
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        view = null;
                    }
                }
                if (!(!C3.l.a(view, c1842s))) {
                    view = null;
                }
                if ((view == null || !AbstractC0661d.E(view, Integer.valueOf(intValue), D4)) && ((androidx.compose.ui.focus.b) c1842s.getFocusOwner()).b(i5, false, false)) {
                    Boolean d6 = ((androidx.compose.ui.focus.b) c1842s.getFocusOwner()).d(i5, null, new C1832n(c0659b, 0));
                    return Boolean.valueOf(d6 != null ? d6.booleanValue() : true);
                }
                return Boolean.TRUE;
            case 1:
                B3.a aVar = (B3.a) obj;
                C1842s c1842s2 = this.f17591p;
                Handler handler = c1842s2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    aVar.a();
                } else {
                    Handler handler2 = c1842s2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new W0.s(aVar, 1));
                    }
                }
                return o3.z.f13166a;
            default:
                C1842s c1842s3 = this.f17591p;
                return new C1804Q(c1842s3, c1842s3.getTextInputService(), (InterfaceC0417w) obj);
        }
    }
}
