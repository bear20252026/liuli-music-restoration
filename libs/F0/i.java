package F0;

import f1.AbstractC0703a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import o3.InterfaceC1230e;
import z0.AbstractC1798K;

/* loaded from: classes.dex */
public final class i implements Iterable, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final LinkedHashMap f2153n = new LinkedHashMap();

    /* renamed from: o, reason: collision with root package name */
    public boolean f2154o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2155p;

    public final boolean a(t tVar) {
        return this.f2153n.containsKey(tVar);
    }

    public final Object d(t tVar) {
        Object obj = this.f2153n.get(tVar);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + tVar + " - consider getOrElse or getOrNull");
    }

    public final void e(t tVar, Object obj) {
        boolean z4 = obj instanceof a;
        LinkedHashMap linkedHashMap = this.f2153n;
        if (!z4 || !linkedHashMap.containsKey(tVar)) {
            linkedHashMap.put(tVar, obj);
            return;
        }
        Object obj2 = linkedHashMap.get(tVar);
        C3.l.d(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        a aVar = (a) obj2;
        a aVar2 = (a) obj;
        String str = aVar2.f2111a;
        if (str == null) {
            str = aVar.f2111a;
        }
        InterfaceC1230e interfaceC1230e = aVar2.f2112b;
        if (interfaceC1230e == null) {
            interfaceC1230e = aVar.f2112b;
        }
        linkedHashMap.put(tVar, new a(str, interfaceC1230e));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return C3.l.a(this.f2153n, iVar.f2153n) && this.f2154o == iVar.f2154o && this.f2155p == iVar.f2155p;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2155p) + AbstractC0703a.d(this.f2153n.hashCode() * 31, 31, this.f2154o);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f2153n.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f2154o) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f2155p) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.f2153n.entrySet()) {
            t tVar = (t) entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(tVar.f2219a);
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return AbstractC1798K.x(this) + "{ " + ((Object) sb) + " }";
    }
}
