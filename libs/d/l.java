package d;

import B2.C0042f;
import B2.C0045i;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.C0526v;
import androidx.lifecycle.EnumC0519n;
import androidx.lifecycle.EnumC0520o;
import androidx.lifecycle.InterfaceC0515j;
import androidx.lifecycle.InterfaceC0524t;
import androidx.lifecycle.J;
import androidx.lifecycle.P;
import androidx.lifecycle.Q;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import com.liuli.music.R;
import f.C0696a;
import f1.AbstractC0703a;
import g.InterfaceC0720h;
import g1.InterfaceC0748a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import p3.AbstractC1291E;

/* loaded from: classes.dex */
public abstract class l extends Activity implements V, InterfaceC0515j, F2.f, InterfaceC0626D, InterfaceC0720h, InterfaceC0524t {

    /* renamed from: G */
    public static final /* synthetic */ int f9098G = 0;

    /* renamed from: A */
    public final CopyOnWriteArrayList f9099A;

    /* renamed from: B */
    public final CopyOnWriteArrayList f9100B;

    /* renamed from: C */
    public boolean f9101C;

    /* renamed from: D */
    public boolean f9102D;

    /* renamed from: E */
    public final o3.o f9103E;

    /* renamed from: F */
    public final o3.o f9104F;

    /* renamed from: n */
    public final C0526v f9105n = new C0526v(this);

    /* renamed from: o */
    public final C0696a f9106o;

    /* renamed from: p */
    public final N1.c f9107p;

    /* renamed from: q */
    public final C0042f f9108q;

    /* renamed from: r */
    public U f9109r;

    /* renamed from: s */
    public final i f9110s;

    /* renamed from: t */
    public final o3.o f9111t;

    /* renamed from: u */
    public final AtomicInteger f9112u;

    /* renamed from: v */
    public final j f9113v;

    /* renamed from: w */
    public final CopyOnWriteArrayList f9114w;

    /* renamed from: x */
    public final CopyOnWriteArrayList f9115x;

    /* renamed from: y */
    public final CopyOnWriteArrayList f9116y;

    /* renamed from: z */
    public final CopyOnWriteArrayList f9117z;

    public l() {
        C0696a c0696a = new C0696a();
        this.f9106o = c0696a;
        this.f9107p = new N1.c(1);
        C0042f c0042f = new C0042f((F2.f) this);
        this.f9108q = c0042f;
        this.f9110s = new i(this);
        this.f9111t = AbstractC1291E.u(new k(this, 2));
        this.f9112u = new AtomicInteger();
        this.f9113v = new j(this);
        this.f9114w = new CopyOnWriteArrayList();
        this.f9115x = new CopyOnWriteArrayList();
        this.f9116y = new CopyOnWriteArrayList();
        this.f9117z = new CopyOnWriteArrayList();
        this.f9099A = new CopyOnWriteArrayList();
        this.f9100B = new CopyOnWriteArrayList();
        C0526v c0526v = this.f9105n;
        if (c0526v == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.".toString());
        }
        final int i5 = 0;
        c0526v.a(new androidx.lifecycle.r(this) { // from class: d.d

            /* renamed from: o, reason: collision with root package name */
            public final /* synthetic */ l f9078o;

            {
                this.f9078o = this;
            }

            @Override // androidx.lifecycle.r
            public final void f(InterfaceC0524t interfaceC0524t, EnumC0519n enumC0519n) {
                Window window;
                View peekDecorView;
                switch (i5) {
                    case 0:
                        l lVar = this.f9078o;
                        C3.l.f(lVar, "this$0");
                        if (enumC0519n != EnumC0519n.ON_STOP || (window = lVar.getWindow()) == null || (peekDecorView = window.peekDecorView()) == null) {
                            return;
                        }
                        peekDecorView.cancelPendingInputEvents();
                        return;
                    default:
                        l lVar2 = this.f9078o;
                        C3.l.f(lVar2, "this$0");
                        if (enumC0519n == EnumC0519n.ON_DESTROY) {
                            lVar2.f9106o.f9508b = null;
                            if (!lVar2.isChangingConfigurations()) {
                                lVar2.e().a();
                            }
                            i iVar = lVar2.f9110s;
                            l lVar3 = iVar.f9087q;
                            lVar3.getWindow().getDecorView().removeCallbacks(iVar);
                            lVar3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(iVar);
                            return;
                        }
                        return;
                }
            }
        });
        final int i6 = 1;
        this.f9105n.a(new androidx.lifecycle.r(this) { // from class: d.d

            /* renamed from: o, reason: collision with root package name */
            public final /* synthetic */ l f9078o;

            {
                this.f9078o = this;
            }

            @Override // androidx.lifecycle.r
            public final void f(InterfaceC0524t interfaceC0524t, EnumC0519n enumC0519n) {
                Window window;
                View peekDecorView;
                switch (i6) {
                    case 0:
                        l lVar = this.f9078o;
                        C3.l.f(lVar, "this$0");
                        if (enumC0519n != EnumC0519n.ON_STOP || (window = lVar.getWindow()) == null || (peekDecorView = window.peekDecorView()) == null) {
                            return;
                        }
                        peekDecorView.cancelPendingInputEvents();
                        return;
                    default:
                        l lVar2 = this.f9078o;
                        C3.l.f(lVar2, "this$0");
                        if (enumC0519n == EnumC0519n.ON_DESTROY) {
                            lVar2.f9106o.f9508b = null;
                            if (!lVar2.isChangingConfigurations()) {
                                lVar2.e().a();
                            }
                            i iVar = lVar2.f9110s;
                            l lVar3 = iVar.f9087q;
                            lVar3.getWindow().getDecorView().removeCallbacks(iVar);
                            lVar3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(iVar);
                            return;
                        }
                        return;
                }
            }
        });
        this.f9105n.a(new F2.b(3, this));
        c0042f.l();
        J.g(this);
        ((F2.e) c0042f.f583q).c("android:support:activity-result", new androidx.lifecycle.F(1, this));
        C0632e c0632e = new C0632e(this);
        Context context = (Context) c0696a.f9508b;
        if (context != null) {
            c0632e.a(context);
        }
        ((CopyOnWriteArraySet) c0696a.f9507a).add(c0632e);
        this.f9103E = AbstractC1291E.u(new k(this, 0));
        this.f9104F = AbstractC1291E.u(new k(this, 3));
    }

    @Override // d.InterfaceC0626D
    public final C0625C a() {
        return (C0625C) this.f9104F.getValue();
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        View decorView = getWindow().getDecorView();
        C3.l.e(decorView, "window.decorView");
        this.f9110s.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // F2.f
    public final F2.e b() {
        return (F2.e) this.f9108q.f583q;
    }

    @Override // androidx.lifecycle.InterfaceC0515j
    public final Q c() {
        return (Q) this.f9103E.getValue();
    }

    @Override // androidx.lifecycle.InterfaceC0515j
    public final r1.d d() {
        r1.d dVar = new r1.d();
        Application application = getApplication();
        LinkedHashMap linkedHashMap = dVar.f14065a;
        if (application != null) {
            C0045i c0045i = P.f8556d;
            Application application2 = getApplication();
            C3.l.e(application2, "application");
            linkedHashMap.put(c0045i, application2);
        }
        linkedHashMap.put(J.f8538a, this);
        linkedHashMap.put(J.f8539b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(J.f8540c, extras);
        }
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object, h1.s] */
    @Override // android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r12) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d.l.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        C3.l.f(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        C3.l.e(decorView, "window.decorView");
        if (AbstractC1291E.n(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // androidx.lifecycle.V
    public final U e() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.".toString());
        }
        if (this.f9109r == null) {
            h hVar = (h) getLastNonConfigurationInstance();
            if (hVar != null) {
                this.f9109r = hVar.f9083a;
            }
            if (this.f9109r == null) {
                this.f9109r = new U();
            }
        }
        U u4 = this.f9109r;
        C3.l.c(u4);
        return u4;
    }

    @Override // androidx.lifecycle.InterfaceC0524t
    public final J f() {
        return this.f9105n;
    }

    public final void h() {
        View decorView = getWindow().getDecorView();
        C3.l.e(decorView, "window.decorView");
        J.o(decorView, this);
        View decorView2 = getWindow().getDecorView();
        C3.l.e(decorView2, "window.decorView");
        J.p(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        C3.l.e(decorView3, "window.decorView");
        E3.a.i0(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        C3.l.e(decorView4, "window.decorView");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        C3.l.e(decorView5, "window.decorView");
        decorView5.setTag(R.id.report_drawn, this);
    }

    public final void i(Bundle bundle) {
        super.onCreate(bundle);
        int i5 = androidx.lifecycle.E.f8525o;
        J.m(this);
    }

    public final void j(Bundle bundle) {
        C3.l.f(bundle, "outState");
        this.f9105n.v(EnumC0520o.f8579p);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i5, int i6, Intent intent) {
        if (this.f9113v.a(i5, i6, intent)) {
            return;
        }
        super.onActivityResult(i5, i6, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        a().d();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        C3.l.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.f9114w.iterator();
        while (it.hasNext()) {
            ((InterfaceC0748a) it.next()).b(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f9108q.m(bundle);
        C0696a c0696a = this.f9106o;
        c0696a.getClass();
        c0696a.f9508b = this;
        Iterator it = ((CopyOnWriteArraySet) c0696a.f9507a).iterator();
        while (it.hasNext()) {
            ((C0632e) it.next()).a(this);
        }
        i(bundle);
        int i5 = androidx.lifecycle.E.f8525o;
        J.m(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i5, Menu menu) {
        C3.l.f(menu, "menu");
        if (i5 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i5, menu);
        getMenuInflater();
        Iterator it = this.f9107p.f5916a.iterator();
        if (!it.hasNext()) {
            return true;
        }
        AbstractC0703a.p(it.next());
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i5, MenuItem menuItem) {
        C3.l.f(menuItem, "item");
        if (super.onMenuItemSelected(i5, menuItem)) {
            return true;
        }
        if (i5 != 0) {
            return false;
        }
        Iterator it = this.f9107p.f5916a.iterator();
        if (!it.hasNext()) {
            return false;
        }
        AbstractC0703a.p(it.next());
        throw null;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z4) {
        if (this.f9101C) {
            return;
        }
        Iterator it = this.f9117z.iterator();
        while (it.hasNext()) {
            ((InterfaceC0748a) it.next()).b(new C0045i(24));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        C3.l.f(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.f9116y.iterator();
        while (it.hasNext()) {
            ((InterfaceC0748a) it.next()).b(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i5, Menu menu) {
        C3.l.f(menu, "menu");
        Iterator it = this.f9107p.f5916a.iterator();
        if (it.hasNext()) {
            AbstractC0703a.p(it.next());
            throw null;
        }
        super.onPanelClosed(i5, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z4) {
        if (this.f9102D) {
            return;
        }
        Iterator it = this.f9099A.iterator();
        while (it.hasNext()) {
            ((InterfaceC0748a) it.next()).b(new C0045i(25));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i5, View view, Menu menu) {
        C3.l.f(menu, "menu");
        if (i5 != 0) {
            return true;
        }
        super.onPreparePanel(i5, view, menu);
        Iterator it = this.f9107p.f5916a.iterator();
        if (!it.hasNext()) {
            return true;
        }
        AbstractC0703a.p(it.next());
        throw null;
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i5, String[] strArr, int[] iArr) {
        C3.l.f(strArr, "permissions");
        C3.l.f(iArr, "grantResults");
        if (this.f9113v.a(i5, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i5, strArr, iArr);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, d.h] */
    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        h hVar;
        U u4 = this.f9109r;
        if (u4 == null && (hVar = (h) getLastNonConfigurationInstance()) != null) {
            u4 = hVar.f9083a;
        }
        if (u4 == null) {
            return null;
        }
        ?? obj = new Object();
        obj.f9083a = u4;
        return obj;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        C3.l.f(bundle, "outState");
        C0526v c0526v = this.f9105n;
        if (c0526v instanceof C0526v) {
            C3.l.d(c0526v, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            c0526v.v(EnumC0520o.f8579p);
        }
        j(bundle);
        this.f9108q.n(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i5) {
        super.onTrimMemory(i5);
        Iterator it = this.f9115x.iterator();
        while (it.hasNext()) {
            ((InterfaceC0748a) it.next()).b(Integer.valueOf(i5));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f9100B.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (android.support.v4.media.session.b.y()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            s sVar = (s) this.f9111t.getValue();
            synchronized (sVar.f9123a) {
                try {
                    sVar.f9124b = true;
                    Iterator it = sVar.f9125c.iterator();
                    while (it.hasNext()) {
                        ((B3.a) it.next()).a();
                    }
                    sVar.f9125c.clear();
                } finally {
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i5) {
        h();
        View decorView = getWindow().getDecorView();
        C3.l.e(decorView, "window.decorView");
        this.f9110s.a(decorView);
        super.setContentView(i5);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i5) {
        C3.l.f(intent, "intent");
        super.startActivityForResult(intent, i5);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i5, Intent intent, int i6, int i7, int i8) {
        C3.l.f(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i5, intent, i6, i7, i8);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i5, Bundle bundle) {
        C3.l.f(intent, "intent");
        super.startActivityForResult(intent, i5, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i5, Intent intent, int i6, int i7, int i8, Bundle bundle) {
        C3.l.f(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i5, intent, i6, i7, i8, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        h();
        View decorView = getWindow().getDecorView();
        C3.l.e(decorView, "window.decorView");
        this.f9110s.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z4, Configuration configuration) {
        C3.l.f(configuration, "newConfig");
        this.f9101C = true;
        try {
            super.onMultiWindowModeChanged(z4, configuration);
            this.f9101C = false;
            Iterator it = this.f9117z.iterator();
            while (it.hasNext()) {
                ((InterfaceC0748a) it.next()).b(new C0045i(24));
            }
        } catch (Throwable th) {
            this.f9101C = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z4, Configuration configuration) {
        C3.l.f(configuration, "newConfig");
        this.f9102D = true;
        try {
            super.onPictureInPictureModeChanged(z4, configuration);
            this.f9102D = false;
            Iterator it = this.f9099A.iterator();
            while (it.hasNext()) {
                ((InterfaceC0748a) it.next()).b(new C0045i(25));
            }
        } catch (Throwable th) {
            this.f9102D = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        View decorView = getWindow().getDecorView();
        C3.l.e(decorView, "window.decorView");
        this.f9110s.a(decorView);
        super.setContentView(view, layoutParams);
    }
}
