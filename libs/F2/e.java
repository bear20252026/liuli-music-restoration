package F2;

import C3.l;
import android.os.Bundle;
import androidx.lifecycle.C0516k;
import java.util.Iterator;
import java.util.Map;
import l.C0938b;
import l.C0939c;
import l.C0942f;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public boolean f2487b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f2488c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2489d;

    /* renamed from: e, reason: collision with root package name */
    public a f2490e;

    /* renamed from: a, reason: collision with root package name */
    public final C0942f f2486a = new C0942f();

    /* renamed from: f, reason: collision with root package name */
    public boolean f2491f = true;

    public final Bundle a(String str) {
        l.f(str, "key");
        if (!this.f2489d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = this.f2488c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.f2488c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f2488c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f2488c = null;
        }
        return bundle2;
    }

    public final d b() {
        String str;
        d dVar;
        Iterator it = this.f2486a.iterator();
        do {
            C0938b c0938b = (C0938b) it;
            if (!c0938b.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) c0938b.next();
            l.e(entry, "components");
            str = (String) entry.getKey();
            dVar = (d) entry.getValue();
        } while (!l.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return dVar;
    }

    public final void c(String str, d dVar) {
        Object obj;
        l.f(str, "key");
        l.f(dVar, "provider");
        C0942f c0942f = this.f2486a;
        C0939c a5 = c0942f.a(str);
        if (a5 != null) {
            obj = a5.f11004o;
        } else {
            C0939c c0939c = new C0939c(str, dVar);
            c0942f.f11013q++;
            C0939c c0939c2 = c0942f.f11011o;
            if (c0939c2 == null) {
                c0942f.f11010n = c0939c;
                c0942f.f11011o = c0939c;
            } else {
                c0939c2.f11005p = c0939c;
                c0939c.f11006q = c0939c2;
                c0942f.f11011o = c0939c;
            }
            obj = null;
        }
        if (((d) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public final void d() {
        if (!this.f2491f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        a aVar = this.f2490e;
        if (aVar == null) {
            aVar = new a(this);
        }
        this.f2490e = aVar;
        try {
            C0516k.class.getDeclaredConstructor(null);
            a aVar2 = this.f2490e;
            if (aVar2 != null) {
                aVar2.f2483a.add(C0516k.class.getName());
            }
        } catch (NoSuchMethodException e5) {
            throw new IllegalArgumentException("Class " + C0516k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e5);
        }
    }
}
