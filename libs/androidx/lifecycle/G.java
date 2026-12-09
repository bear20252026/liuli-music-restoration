package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import e1.AbstractC0672c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p3.AbstractC1288B;

/* loaded from: classes.dex */
public final class G {

    /* renamed from: f, reason: collision with root package name */
    public static final Class[] f8529f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f8530a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f8531b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f8532c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f8533d;

    /* renamed from: e, reason: collision with root package name */
    public final F2.d f8534e;

    public G(HashMap hashMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f8530a = linkedHashMap;
        this.f8531b = new LinkedHashMap();
        this.f8532c = new LinkedHashMap();
        this.f8533d = new LinkedHashMap();
        this.f8534e = new F(0, this);
        linkedHashMap.putAll(hashMap);
    }

    public static Bundle a(G g5) {
        C3.l.f(g5, "this$0");
        for (Map.Entry entry : AbstractC1288B.L(g5.f8531b).entrySet()) {
            g5.b(((F2.d) entry.getValue()).a(), (String) entry.getKey());
        }
        LinkedHashMap linkedHashMap = g5.f8530a;
        Set<String> keySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : keySet) {
            arrayList.add(str);
            arrayList2.add(linkedHashMap.get(str));
        }
        return AbstractC0672c.m(new o3.j("keys", arrayList), new o3.j("values", arrayList2));
    }

    public final void b(Object obj, String str) {
        C3.l.f(str, "key");
        if (obj != null) {
            Class[] clsArr = f8529f;
            for (int i5 = 0; i5 < 29; i5++) {
                Class cls = clsArr[i5];
                C3.l.c(cls);
                if (!cls.isInstance(obj)) {
                }
            }
            throw new IllegalArgumentException("Can't put value with type " + obj.getClass() + " into saved state");
        }
        this.f8532c.get(str);
        this.f8530a.put(str, obj);
        Q3.z zVar = (Q3.z) this.f8533d.get(str);
        if (zVar == null) {
            return;
        }
        ((Q3.T) zVar).l(obj);
    }

    public G() {
        this.f8530a = new LinkedHashMap();
        this.f8531b = new LinkedHashMap();
        this.f8532c = new LinkedHashMap();
        this.f8533d = new LinkedHashMap();
        this.f8534e = new F(0, this);
    }
}
