package p3;

import e1.AbstractC0672c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import q3.C1365e;

/* renamed from: p3.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1288B extends AbstractC0672c {
    public static C1365e D(C1365e c1365e) {
        c1365e.b();
        c1365e.f13994z = true;
        if (c1365e.f13990v > 0) {
            return c1365e;
        }
        C1365e c1365e2 = C1365e.f13981A;
        C3.l.d(c1365e2, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return c1365e2;
    }

    public static Object E(Object obj, Map map) {
        C3.l.f(map, "<this>");
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static int F(int i5) {
        if (i5 < 0) {
            return i5;
        }
        if (i5 < 3) {
            return i5 + 1;
        }
        if (i5 < 1073741824) {
            return (int) ((i5 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map G(o3.j jVar) {
        C3.l.f(jVar, "pair");
        Map singletonMap = Collections.singletonMap(jVar.f13145n, jVar.f13146o);
        C3.l.e(singletonMap, "singletonMap(...)");
        return singletonMap;
    }

    public static Map H(o3.j... jVarArr) {
        C3.l.f(jVarArr, "pairs");
        if (jVarArr.length <= 0) {
            return C1315w.f13648n;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(F(jVarArr.length));
        J(linkedHashMap, jVarArr);
        return linkedHashMap;
    }

    public static Map I(Map map, o3.j jVar) {
        C3.l.f(map, "<this>");
        if (map.isEmpty()) {
            return G(jVar);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(jVar.f13145n, jVar.f13146o);
        return linkedHashMap;
    }

    public static final void J(HashMap hashMap, o3.j[] jVarArr) {
        C3.l.f(jVarArr, "pairs");
        for (o3.j jVar : jVarArr) {
            hashMap.put(jVar.f13145n, jVar.f13146o);
        }
    }

    public static Map K(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return C1315w.f13648n;
        }
        if (size == 1) {
            return G((o3.j) arrayList.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(F(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o3.j jVar = (o3.j) it.next();
            linkedHashMap.put(jVar.f13145n, jVar.f13146o);
        }
        return linkedHashMap;
    }

    public static Map L(Map map) {
        C3.l.f(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? M(map) : N(map) : C1315w.f13648n;
    }

    public static LinkedHashMap M(Map map) {
        C3.l.f(map, "<this>");
        return new LinkedHashMap(map);
    }

    public static final Map N(Map map) {
        C3.l.f(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        C3.l.e(singletonMap, "with(...)");
        return singletonMap;
    }
}
