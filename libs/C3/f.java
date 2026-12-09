package C3;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p3.AbstractC1288B;
import p3.AbstractC1307o;
import p3.AbstractC1308p;

/* loaded from: classes.dex */
public final class f implements I3.b, e {

    /* renamed from: b, reason: collision with root package name */
    public static final Map f1287b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f1288c;

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f1289d;

    /* renamed from: a, reason: collision with root package name */
    public final Class f1290a;

    static {
        List W4 = AbstractC1307o.W(B3.a.class, B3.c.class, B3.e.class, B3.f.class, B3.g.class, V.a.class, V.a.class, V.a.class, V.a.class, V.a.class, V.a.class, V.a.class, B3.b.class, V.a.class, V.a.class, V.a.class, V.a.class, V.a.class, V.a.class, V.a.class, V.a.class, V.a.class, B3.d.class);
        ArrayList arrayList = new ArrayList(AbstractC1308p.c0(W4, 10));
        int i5 = 0;
        for (Object obj : W4) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                AbstractC1307o.b0();
                throw null;
            }
            arrayList.add(new o3.j((Class) obj, Integer.valueOf(i5)));
            i5 = i6;
        }
        f1287b = AbstractC1288B.K(arrayList);
        HashMap hashMap = new HashMap();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        HashMap hashMap3 = new HashMap();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        l.e(values, "<get-values>(...)");
        for (String str : values) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            l.c(str);
            sb.append(K3.o.I0(str, '.', str));
            sb.append("CompanionObject");
            hashMap3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f1287b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int intValue = ((Number) entry.getValue()).intValue();
            hashMap3.put(cls.getName(), "kotlin.Function" + intValue);
        }
        f1288c = hashMap3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1288B.F(hashMap3.size()));
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            linkedHashMap.put(key, K3.o.I0(str2, '.', str2));
        }
        f1289d = linkedHashMap;
    }

    public f(Class cls) {
        l.f(cls, "jClass");
        this.f1290a = cls;
    }

    @Override // C3.e
    public final Class a() {
        return this.f1290a;
    }

    public final String b() {
        String str;
        Class cls = this.f1290a;
        l.f(cls, "jClass");
        String str2 = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            boolean isArray = cls.isArray();
            LinkedHashMap linkedHashMap = f1289d;
            if (!isArray) {
                String str3 = (String) linkedHashMap.get(cls.getName());
                return str3 == null ? cls.getSimpleName() : str3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                str2 = str.concat("Array");
            }
            return str2 == null ? "Array" : str2;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return K3.o.H0(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return K3.o.G0(simpleName, '$', simpleName);
        }
        return K3.o.H0(simpleName, enclosingConstructor.getName() + '$');
    }

    public final boolean c(Object obj) {
        Class cls = this.f1290a;
        l.f(cls, "jClass");
        Map map = f1287b;
        l.d(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return z.e(num.intValue(), obj);
        }
        if (cls.isPrimitive()) {
            cls = m4.l.v(x.a(cls));
        }
        return cls.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f) && m4.l.v(this).equals(m4.l.v((I3.b) obj));
    }

    public final int hashCode() {
        return m4.l.v(this).hashCode();
    }

    public final String toString() {
        return this.f1290a.toString() + " (Kotlin reflection is not available)";
    }
}
