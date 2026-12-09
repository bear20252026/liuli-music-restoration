package B2;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.C0526v;
import androidx.lifecycle.EnumC0520o;
import androidx.lifecycle.InterfaceC0515j;
import androidx.lifecycle.InterfaceC0524t;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import p3.AbstractC1291E;

/* renamed from: B2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0049m implements InterfaceC0524t, androidx.lifecycle.V, InterfaceC0515j, F2.f {

    /* renamed from: n, reason: collision with root package name */
    public final Context f596n;

    /* renamed from: o, reason: collision with root package name */
    public F f597o;

    /* renamed from: p, reason: collision with root package name */
    public final Bundle f598p;

    /* renamed from: q, reason: collision with root package name */
    public EnumC0520o f599q;

    /* renamed from: r, reason: collision with root package name */
    public final C0059x f600r;

    /* renamed from: s, reason: collision with root package name */
    public final String f601s;

    /* renamed from: t, reason: collision with root package name */
    public final Bundle f602t;

    /* renamed from: u, reason: collision with root package name */
    public final C0526v f603u = new C0526v(this);

    /* renamed from: v, reason: collision with root package name */
    public final C0042f f604v = new C0042f(this);

    /* renamed from: w, reason: collision with root package name */
    public boolean f605w;

    /* renamed from: x, reason: collision with root package name */
    public EnumC0520o f606x;

    /* renamed from: y, reason: collision with root package name */
    public final androidx.lifecycle.M f607y;

    public C0049m(Context context, F f5, Bundle bundle, EnumC0520o enumC0520o, C0059x c0059x, String str, Bundle bundle2) {
        this.f596n = context;
        this.f597o = f5;
        this.f598p = bundle;
        this.f599q = enumC0520o;
        this.f600r = c0059x;
        this.f601s = str;
        this.f602t = bundle2;
        o3.o u4 = AbstractC1291E.u(new C0048l(this, 0));
        AbstractC1291E.u(new C0048l(this, 1));
        this.f606x = EnumC0520o.f8578o;
        this.f607y = (androidx.lifecycle.M) u4.getValue();
    }

    @Override // F2.f
    public final F2.e b() {
        return (F2.e) this.f604v.f583q;
    }

    @Override // androidx.lifecycle.InterfaceC0515j
    public final androidx.lifecycle.Q c() {
        return this.f607y;
    }

    @Override // androidx.lifecycle.InterfaceC0515j
    public final r1.d d() {
        r1.d dVar = new r1.d();
        Context context = this.f596n;
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        LinkedHashMap linkedHashMap = dVar.f14065a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.P.f8556d, application);
        }
        linkedHashMap.put(androidx.lifecycle.J.f8538a, this);
        linkedHashMap.put(androidx.lifecycle.J.f8539b, this);
        Bundle g5 = g();
        if (g5 != null) {
            linkedHashMap.put(androidx.lifecycle.J.f8540c, g5);
        }
        return dVar;
    }

    @Override // androidx.lifecycle.V
    public final androidx.lifecycle.U e() {
        if (!this.f605w) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
        }
        if (this.f603u.f8588g == EnumC0520o.f8577n) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.".toString());
        }
        C0059x c0059x = this.f600r;
        if (c0059x == null) {
            throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.".toString());
        }
        String str = this.f601s;
        C3.l.f(str, "backStackEntryId");
        LinkedHashMap linkedHashMap = c0059x.f646b;
        androidx.lifecycle.U u4 = (androidx.lifecycle.U) linkedHashMap.get(str);
        if (u4 != null) {
            return u4;
        }
        androidx.lifecycle.U u5 = new androidx.lifecycle.U();
        linkedHashMap.put(str, u5);
        return u5;
    }

    public final boolean equals(Object obj) {
        Set<String> keySet;
        if (obj == null || !(obj instanceof C0049m)) {
            return false;
        }
        C0049m c0049m = (C0049m) obj;
        if (!C3.l.a(this.f601s, c0049m.f601s) || !C3.l.a(this.f597o, c0049m.f597o) || !C3.l.a(this.f603u, c0049m.f603u) || !C3.l.a((F2.e) this.f604v.f583q, (F2.e) c0049m.f604v.f583q)) {
            return false;
        }
        Bundle bundle = this.f598p;
        Bundle bundle2 = c0049m.f598p;
        if (!C3.l.a(bundle, bundle2)) {
            if (bundle == null || (keySet = bundle.keySet()) == null) {
                return false;
            }
            Set<String> set = keySet;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                for (String str : set) {
                    if (!C3.l.a(bundle.get(str), bundle2 != null ? bundle2.get(str) : null)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // androidx.lifecycle.InterfaceC0524t
    public final androidx.lifecycle.J f() {
        return this.f603u;
    }

    public final Bundle g() {
        Bundle bundle = this.f598p;
        if (bundle == null) {
            return null;
        }
        return new Bundle(bundle);
    }

    public final void h(EnumC0520o enumC0520o) {
        C3.l.f(enumC0520o, "maxState");
        this.f606x = enumC0520o;
        i();
    }

    public final int hashCode() {
        Set<String> keySet;
        int hashCode = this.f597o.hashCode() + (this.f601s.hashCode() * 31);
        Bundle bundle = this.f598p;
        if (bundle != null && (keySet = bundle.keySet()) != null) {
            Iterator<T> it = keySet.iterator();
            while (it.hasNext()) {
                int i5 = hashCode * 31;
                Object obj = bundle.get((String) it.next());
                hashCode = i5 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return ((F2.e) this.f604v.f583q).hashCode() + ((this.f603u.hashCode() + (hashCode * 31)) * 31);
    }

    public final void i() {
        if (!this.f605w) {
            C0042f c0042f = this.f604v;
            c0042f.l();
            this.f605w = true;
            if (this.f600r != null) {
                androidx.lifecycle.J.g(this);
            }
            c0042f.m(this.f602t);
        }
        int ordinal = this.f599q.ordinal();
        int ordinal2 = this.f606x.ordinal();
        C0526v c0526v = this.f603u;
        if (ordinal < ordinal2) {
            c0526v.v(this.f599q);
        } else {
            c0526v.v(this.f606x);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C0049m.class.getSimpleName());
        sb.append("(" + this.f601s + ')');
        sb.append(" destination=");
        sb.append(this.f597o);
        String sb2 = sb.toString();
        C3.l.e(sb2, "sb.toString()");
        return sb2;
    }
}
