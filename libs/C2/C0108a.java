package C2;

import androidx.lifecycle.O;
import f1.AbstractC0703a;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.UUID;

/* renamed from: C2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0108a extends O {

    /* renamed from: b, reason: collision with root package name */
    public final String f1190b = "SaveableStateHolder_BackStackEntryKey";

    /* renamed from: c, reason: collision with root package name */
    public final UUID f1191c;

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f1192d;

    public C0108a(androidx.lifecycle.G g5) {
        Object obj;
        LinkedHashMap linkedHashMap = g5.f8530a;
        try {
            obj = linkedHashMap.get("SaveableStateHolder_BackStackEntryKey");
        } catch (ClassCastException unused) {
            linkedHashMap.remove("SaveableStateHolder_BackStackEntryKey");
            AbstractC0703a.p(g5.f8532c.remove("SaveableStateHolder_BackStackEntryKey"));
            g5.f8533d.remove("SaveableStateHolder_BackStackEntryKey");
            obj = null;
        }
        UUID uuid = (UUID) obj;
        if (uuid == null) {
            uuid = UUID.randomUUID();
            g5.b(uuid, this.f1190b);
        }
        this.f1191c = uuid;
    }

    @Override // androidx.lifecycle.O
    public final void d() {
        WeakReference weakReference = this.f1192d;
        if (weakReference == null) {
            C3.l.j("saveableStateHolderRef");
            throw null;
        }
        W.c cVar = (W.c) weakReference.get();
        if (cVar != null) {
            cVar.e(this.f1191c);
        }
        WeakReference weakReference2 = this.f1192d;
        if (weakReference2 != null) {
            weakReference2.clear();
        } else {
            C3.l.j("saveableStateHolderRef");
            throw null;
        }
    }
}
