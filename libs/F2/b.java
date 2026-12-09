package F2;

import B1.s;
import C3.l;
import android.os.Bundle;
import androidx.lifecycle.EnumC0519n;
import androidx.lifecycle.InterfaceC0514i;
import androidx.lifecycle.InterfaceC0524t;
import androidx.lifecycle.J;
import androidx.lifecycle.K;
import androidx.lifecycle.O;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import androidx.lifecycle.r;
import d.h;
import f1.AbstractC0703a;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class b implements r {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2484n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f2485o;

    public /* synthetic */ b(int i5, Object obj) {
        this.f2484n = i5;
        this.f2485o = obj;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0524t interfaceC0524t, EnumC0519n enumC0519n) {
        switch (this.f2484n) {
            case 0:
                if (enumC0519n != EnumC0519n.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                interfaceC0524t.f().n(this);
                f fVar = (f) this.f2485o;
                Bundle a5 = fVar.b().a("androidx.savedstate.Restarter");
                if (a5 == null) {
                    return;
                }
                ArrayList<String> stringArrayList = a5.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> asSubclass = Class.forName(str, false, b.class.getClassLoader()).asSubclass(c.class);
                        l.e(asSubclass, "{\n                Class.…class.java)\n            }");
                        try {
                            Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object newInstance = declaredConstructor.newInstance(null);
                                l.e(newInstance, "{\n                constr…wInstance()\n            }");
                                if (!(fVar instanceof V)) {
                                    throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
                                }
                                U e5 = ((V) fVar).e();
                                e b5 = fVar.b();
                                LinkedHashMap linkedHashMap = e5.f8559a;
                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                while (it.hasNext()) {
                                    String str2 = (String) it.next();
                                    l.f(str2, "key");
                                    O o5 = (O) linkedHashMap.get(str2);
                                    l.c(o5);
                                    J.b(o5, b5, fVar.f());
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    b5.d();
                                }
                            } catch (Exception e6) {
                                throw new RuntimeException(AbstractC0703a.h("Failed to instantiate ", str), e6);
                            }
                        } catch (NoSuchMethodException e7) {
                            throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e7);
                        }
                    } catch (ClassNotFoundException e8) {
                        throw new RuntimeException(s.i("Class ", str, " wasn't found"), e8);
                    }
                }
                return;
            case 1:
                new HashMap();
                InterfaceC0514i[] interfaceC0514iArr = (InterfaceC0514i[]) this.f2485o;
                if (interfaceC0514iArr.length > 0) {
                    InterfaceC0514i interfaceC0514i = interfaceC0514iArr[0];
                    throw null;
                }
                if (interfaceC0514iArr.length <= 0) {
                    return;
                }
                InterfaceC0514i interfaceC0514i2 = interfaceC0514iArr[0];
                throw null;
            case 2:
                if (enumC0519n != EnumC0519n.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC0519n).toString());
                }
                interfaceC0524t.f().n(this);
                ((K) this.f2485o).b();
                return;
            default:
                d.l lVar = (d.l) this.f2485o;
                if (lVar.f9109r == null) {
                    h hVar = (h) lVar.getLastNonConfigurationInstance();
                    if (hVar != null) {
                        lVar.f9109r = hVar.f9083a;
                    }
                    if (lVar.f9109r == null) {
                        lVar.f9109r = new U();
                    }
                }
                lVar.f9105n.n(this);
                return;
        }
    }

    public b(f fVar) {
        this.f2484n = 0;
        l.f(fVar, "owner");
        this.f2485o = fVar;
    }
}
