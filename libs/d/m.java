package d;

import B2.C0042f;
import F1.I;
import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C0526v;
import androidx.lifecycle.EnumC0519n;
import androidx.lifecycle.InterfaceC0524t;
import androidx.lifecycle.J;
import com.liuli.music.R;

/* loaded from: classes.dex */
public abstract class m extends Dialog implements InterfaceC0524t, InterfaceC0626D, F2.f {

    /* renamed from: n, reason: collision with root package name */
    public C0526v f9118n;

    /* renamed from: o, reason: collision with root package name */
    public final C0042f f9119o;

    /* renamed from: p, reason: collision with root package name */
    public final C0625C f9120p;

    public m(ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper, 0);
        this.f9119o = new C0042f(this);
        this.f9120p = new C0625C(new I(11, this));
    }

    public static void c(m mVar) {
        C3.l.f(mVar, "this$0");
        super.onBackPressed();
    }

    @Override // d.InterfaceC0626D
    public final C0625C a() {
        return this.f9120p;
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        C3.l.f(view, "view");
        e();
        super.addContentView(view, layoutParams);
    }

    @Override // F2.f
    public final F2.e b() {
        return (F2.e) this.f9119o.f583q;
    }

    public final C0526v d() {
        C0526v c0526v = this.f9118n;
        if (c0526v != null) {
            return c0526v;
        }
        C0526v c0526v2 = new C0526v(this);
        this.f9118n = c0526v2;
        return c0526v2;
    }

    public final void e() {
        Window window = getWindow();
        C3.l.c(window);
        View decorView = window.getDecorView();
        C3.l.e(decorView, "window!!.decorView");
        J.o(decorView, this);
        Window window2 = getWindow();
        C3.l.c(window2);
        View decorView2 = window2.getDecorView();
        C3.l.e(decorView2, "window!!.decorView");
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        C3.l.c(window3);
        View decorView3 = window3.getDecorView();
        C3.l.e(decorView3, "window!!.decorView");
        E3.a.i0(decorView3, this);
    }

    @Override // androidx.lifecycle.InterfaceC0524t
    public final J f() {
        return d();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f9120p.d();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            C3.l.e(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            C0625C c0625c = this.f9120p;
            c0625c.getClass();
            c0625c.f9061e = onBackInvokedDispatcher;
            c0625c.e(c0625c.f9063g);
        }
        this.f9119o.m(bundle);
        d().t(EnumC0519n.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        C3.l.e(onSaveInstanceState, "super.onSaveInstanceState()");
        this.f9119o.n(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        d().t(EnumC0519n.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        d().t(EnumC0519n.ON_DESTROY);
        this.f9118n = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final void setContentView(int i5) {
        e();
        super.setContentView(i5);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        C3.l.f(view, "view");
        e();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        C3.l.f(view, "view");
        e();
        super.setContentView(view, layoutParams);
    }
}
