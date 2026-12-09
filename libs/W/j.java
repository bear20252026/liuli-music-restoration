package W;

import B2.C;
import a.AbstractC0474a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p3.AbstractC1288B;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class j implements i {

    /* renamed from: a, reason: collision with root package name */
    public final B3.c f7545a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f7546b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f7547c;

    public j(Map map, B3.c cVar) {
        this.f7545a = cVar;
        this.f7546b = map != null ? AbstractC1288B.M(map) : new LinkedHashMap();
        this.f7547c = new LinkedHashMap();
    }

    @Override // W.i
    public final boolean b(Object obj) {
        return ((Boolean) this.f7545a.invoke(obj)).booleanValue();
    }

    @Override // W.i
    public final Map c() {
        LinkedHashMap M4 = AbstractC1288B.M(this.f7546b);
        for (Map.Entry entry : this.f7547c.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object a5 = ((B3.a) list.get(0)).a();
                if (a5 == null) {
                    continue;
                } else {
                    if (!b(a5)) {
                        throw new IllegalStateException(AbstractC0474a.t(a5).toString());
                    }
                    M4.put(str, AbstractC1307o.T(a5));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i5 = 0; i5 < size; i5++) {
                    Object a6 = ((B3.a) list.get(i5)).a();
                    if (a6 != null && !b(a6)) {
                        throw new IllegalStateException(AbstractC0474a.t(a6).toString());
                    }
                    arrayList.add(a6);
                }
                M4.put(str, arrayList);
            }
        }
        return M4;
    }

    @Override // W.i
    public final Object d(String str) {
        LinkedHashMap linkedHashMap = this.f7546b;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || !(!list.isEmpty())) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }

    @Override // W.i
    public final C f(String str, B3.a aVar) {
        int length = str.length();
        boolean z4 = false;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                z4 = true;
                break;
            }
            if (!android.support.v4.media.session.b.z(str.charAt(i5))) {
                break;
            }
            i5++;
        }
        if (!(!z4)) {
            throw new IllegalArgumentException("Registered key is empty or blank".toString());
        }
        LinkedHashMap linkedHashMap = this.f7547c;
        Object obj = linkedHashMap.get(str);
        if (obj == null) {
            obj = new ArrayList();
            linkedHashMap.put(str, obj);
        }
        ((List) obj).add(aVar);
        return new C(this, str, aVar, 11);
    }
}
