package g0;

import android.os.Build;
import android.view.ViewGroup;
import com.liuli.music.R;
import i0.C0809b;
import j0.C0839b;
import j0.C0842e;
import j0.C0844g;
import j0.InterfaceC0841d;
import k0.AbstractC0875a;
import k0.C0876b;

/* renamed from: g0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0729f implements InterfaceC0723A {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f9660d = true;

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f9661a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9662b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public C0876b f9663c;

    public C0729f(ViewGroup viewGroup) {
        this.f9661a = viewGroup;
    }

    @Override // g0.InterfaceC0723A
    public final void a(C0839b c0839b) {
        synchronized (this.f9662b) {
            if (!c0839b.f10240r) {
                c0839b.f10240r = true;
                c0839b.b();
            }
        }
    }

    @Override // g0.InterfaceC0723A
    public final C0839b b() {
        InterfaceC0841d iVar;
        C0839b c0839b;
        synchronized (this.f9662b) {
            try {
                ViewGroup viewGroup = this.f9661a;
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 29) {
                    AbstractC0728e.a(viewGroup);
                }
                if (i5 >= 29) {
                    iVar = new C0844g();
                } else if (f9660d) {
                    try {
                        iVar = new C0842e(this.f9661a, new C0741s(), new C0809b());
                    } catch (Throwable unused) {
                        f9660d = false;
                        iVar = new j0.i(c(this.f9661a));
                    }
                } else {
                    iVar = new j0.i(c(this.f9661a));
                }
                c0839b = new C0839b(iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0839b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [k0.b, android.view.View, k0.a, android.view.ViewGroup] */
    public final AbstractC0875a c(ViewGroup viewGroup) {
        C0876b c0876b = this.f9663c;
        if (c0876b != null) {
            return c0876b;
        }
        ?? viewGroup2 = new ViewGroup(viewGroup.getContext());
        viewGroup2.setClipChildren(false);
        viewGroup2.setClipToPadding(false);
        viewGroup2.setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
        viewGroup.addView(viewGroup2);
        this.f9663c = viewGroup2;
        return viewGroup2;
    }
}
