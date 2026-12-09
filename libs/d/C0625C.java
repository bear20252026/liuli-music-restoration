package d;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0520o;
import androidx.lifecycle.InterfaceC0524t;
import androidx.lifecycle.J;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p3.C1303k;

/* renamed from: d.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0625C {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f9057a;

    /* renamed from: b, reason: collision with root package name */
    public final C1303k f9058b = new C1303k();

    /* renamed from: c, reason: collision with root package name */
    public t f9059c;

    /* renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f9060d;

    /* renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f9061e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9062f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f9063g;

    public C0625C(Runnable runnable) {
        this.f9057a = runnable;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 33) {
            this.f9060d = i5 >= 34 ? y.f9138a.a(new u(this, 0), new u(this, 1), new v(this, 0), new v(this, 1)) : w.f9133a.a(new v(this, 2));
        }
    }

    public final void a(InterfaceC0524t interfaceC0524t, t tVar) {
        C3.l.f(interfaceC0524t, "owner");
        C3.l.f(tVar, "onBackPressedCallback");
        J f5 = interfaceC0524t.f();
        if (f5.j() == EnumC0520o.f8577n) {
            return;
        }
        tVar.f9127b.add(new z(this, f5, tVar));
        f();
        tVar.f9128c = new C0624B(0, this, C0625C.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0);
    }

    public final C0623A b(t tVar) {
        C3.l.f(tVar, "onBackPressedCallback");
        this.f9058b.g(tVar);
        C0623A c0623a = new C0623A(this, tVar);
        tVar.f9127b.add(c0623a);
        f();
        tVar.f9128c = new C0624B(0, this, C0625C.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 1);
        return c0623a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void c() {
        t tVar;
        t tVar2 = this.f9059c;
        if (tVar2 == null) {
            C1303k c1303k = this.f9058b;
            ListIterator listIterator = c1303k.listIterator(c1303k.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    tVar = 0;
                    break;
                } else {
                    tVar = listIterator.previous();
                    if (((t) tVar).f9126a) {
                        break;
                    }
                }
            }
            tVar2 = tVar;
        }
        this.f9059c = null;
        if (tVar2 != null) {
            tVar2.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void d() {
        t tVar;
        t tVar2 = this.f9059c;
        if (tVar2 == null) {
            C1303k c1303k = this.f9058b;
            ListIterator listIterator = c1303k.listIterator(c1303k.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    tVar = 0;
                    break;
                } else {
                    tVar = listIterator.previous();
                    if (((t) tVar).f9126a) {
                        break;
                    }
                }
            }
            tVar2 = tVar;
        }
        this.f9059c = null;
        if (tVar2 != null) {
            tVar2.b();
            return;
        }
        Runnable runnable = this.f9057a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void e(boolean z4) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f9061e;
        OnBackInvokedCallback onBackInvokedCallback = this.f9060d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        w wVar = w.f9133a;
        if (z4 && !this.f9062f) {
            wVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f9062f = true;
        } else {
            if (z4 || !this.f9062f) {
                return;
            }
            wVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f9062f = false;
        }
    }

    public final void f() {
        boolean z4 = this.f9063g;
        C1303k c1303k = this.f9058b;
        boolean z5 = false;
        if (!(c1303k instanceof Collection) || !c1303k.isEmpty()) {
            Iterator it = c1303k.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((t) it.next()).f9126a) {
                    z5 = true;
                    break;
                }
            }
        }
        this.f9063g = z5;
        if (z5 == z4 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        e(z5);
    }
}
