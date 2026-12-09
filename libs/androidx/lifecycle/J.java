package androidx.lifecycle;

import B2.C0045i;
import N3.AbstractC0419y;
import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.liuli.music.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;
import r1.C1380a;
import s3.C1494j;
import s3.InterfaceC1493i;
import t1.C1501a;

/* loaded from: classes.dex */
public abstract class J {

    /* renamed from: a, reason: collision with root package name */
    public static final C0045i f8538a = new C0045i(27);

    /* renamed from: b, reason: collision with root package name */
    public static final C0045i f8539b = new C0045i(28);

    /* renamed from: c, reason: collision with root package name */
    public static final C0045i f8540c = new C0045i(26);

    /* renamed from: d, reason: collision with root package name */
    public static final t1.d f8541d = new Object();

    public J() {
        new AtomicReference(null);
    }

    public static final void b(O o5, F2.e eVar, J j5) {
        C3.l.f(eVar, "registry");
        C3.l.f(j5, "lifecycle");
        H h5 = (H) o5.c("androidx.lifecycle.savedstate.vm.tag");
        if (h5 == null || h5.f8537p) {
            return;
        }
        h5.j(eVar, j5);
        q(eVar, j5);
    }

    public static final H c(F2.e eVar, J j5, String str, Bundle bundle) {
        C3.l.f(eVar, "registry");
        C3.l.f(j5, "lifecycle");
        Bundle a5 = eVar.a(str);
        Class[] clsArr = G.f8529f;
        H h5 = new H(str, d(a5, bundle));
        h5.j(eVar, j5);
        q(eVar, j5);
        return h5;
    }

    public static G d(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new G();
            }
            HashMap hashMap = new HashMap();
            for (String str : bundle2.keySet()) {
                C3.l.e(str, "key");
                hashMap.put(str, bundle2.get(str));
            }
            return new G(hashMap);
        }
        ClassLoader classLoader = G.class.getClassLoader();
        C3.l.c(classLoader);
        bundle.setClassLoader(classLoader);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state".toString());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = parcelableArrayList.get(i5);
            C3.l.d(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i5));
        }
        return new G(linkedHashMap);
    }

    public static final G e(r1.d dVar) {
        C0045i c0045i = f8538a;
        LinkedHashMap linkedHashMap = dVar.f14065a;
        F2.f fVar = (F2.f) linkedHashMap.get(c0045i);
        if (fVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        V v4 = (V) linkedHashMap.get(f8539b);
        if (v4 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(f8540c);
        String str = (String) linkedHashMap.get(t1.d.f14801a);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        F2.d b5 = fVar.b().b();
        K k5 = b5 instanceof K ? (K) b5 : null;
        if (k5 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = k(v4).f8546b;
        G g5 = (G) linkedHashMap2.get(str);
        if (g5 != null) {
            return g5;
        }
        Class[] clsArr = G.f8529f;
        k5.b();
        Bundle bundle2 = k5.f8544c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = k5.f8544c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = k5.f8544c;
        if (bundle5 != null && bundle5.isEmpty()) {
            k5.f8544c = null;
        }
        G d5 = d(bundle3, bundle);
        linkedHashMap2.put(str, d5);
        return d5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void f(Activity activity, EnumC0519n enumC0519n) {
        C3.l.f(activity, "activity");
        C3.l.f(enumC0519n, "event");
        if (activity instanceof InterfaceC0524t) {
            J f5 = ((InterfaceC0524t) activity).f();
            if (f5 instanceof C0526v) {
                ((C0526v) f5).t(enumC0519n);
            }
        }
    }

    public static final void g(F2.f fVar) {
        C3.l.f(fVar, "<this>");
        EnumC0520o j5 = fVar.f().j();
        if (j5 != EnumC0520o.f8578o && j5 != EnumC0520o.f8579p) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (fVar.b().b() == null) {
            K k5 = new K(fVar.b(), (V) fVar);
            fVar.b().c("androidx.lifecycle.internal.SavedStateHandlesProvider", k5);
            fVar.f().a(new F2.b(2, k5));
        }
    }

    public static final InterfaceC0524t h(View view) {
        C3.l.f(view, "<this>");
        return (InterfaceC0524t) J3.m.u0(J3.m.w0(J3.m.v0(view, W.f8560p), W.f8561q));
    }

    public static final V i(View view) {
        C3.l.f(view, "<this>");
        return (V) J3.m.u0(J3.m.w0(J3.m.v0(view, W.f8562r), W.f8563s));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.Q, java.lang.Object] */
    public static final L k(V v4) {
        C3.l.f(v4, "<this>");
        ?? obj = new Object();
        U e5 = v4.e();
        r1.b d5 = v4 instanceof InterfaceC0515j ? ((InterfaceC0515j) v4).d() : C1380a.f14064b;
        C3.l.f(d5, "defaultCreationExtras");
        return (L) new B2.C(e5, obj, d5).Q(C3.x.a(L.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static final C1501a l(O o5) {
        C1501a c1501a;
        C3.l.f(o5, "<this>");
        synchronized (f8541d) {
            c1501a = (C1501a) o5.c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (c1501a == null) {
                InterfaceC1493i interfaceC1493i = C1494j.f14697n;
                try {
                    U3.e eVar = N3.G.f6020a;
                    interfaceC1493i = S3.m.f7169a.f6357s;
                } catch (IllegalStateException | o3.i unused) {
                }
                C1501a c1501a2 = new C1501a(interfaceC1493i.g(AbstractC0419y.b()));
                o5.a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", c1501a2);
                c1501a = c1501a2;
            }
        }
        return c1501a;
    }

    public static void m(Activity activity) {
        C3.l.f(activity, "activity");
        if (Build.VERSION.SDK_INT >= 29) {
            D.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new D());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new E(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    public static final void o(View view, InterfaceC0524t interfaceC0524t) {
        C3.l.f(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, interfaceC0524t);
    }

    public static final void p(View view, V v4) {
        C3.l.f(view, "<this>");
        view.setTag(R.id.view_tree_view_model_store_owner, v4);
    }

    public static void q(F2.e eVar, J j5) {
        EnumC0520o j6 = j5.j();
        if (j6 == EnumC0520o.f8578o || j6.compareTo(EnumC0520o.f8580q) >= 0) {
            eVar.d();
        } else {
            j5.a(new C0512g(eVar, j5));
        }
    }

    public abstract void a(InterfaceC0523s interfaceC0523s);

    public abstract EnumC0520o j();

    public abstract void n(InterfaceC0523s interfaceC0523s);
}
