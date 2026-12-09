package C3;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import o3.InterfaceC1230e;

/* loaded from: classes.dex */
public abstract class z {
    public static Collection a(Object obj) {
        if ((obj instanceof D3.a) && !(obj instanceof D3.b)) {
            f(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e5) {
            l.i(e5, z.class.getName());
            throw e5;
        }
    }

    public static List b(Object obj) {
        if ((obj instanceof D3.a) && !(obj instanceof D3.c)) {
            f(obj, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e5) {
            l.i(e5, z.class.getName());
            throw e5;
        }
    }

    public static Map c(Object obj) {
        if ((obj instanceof D3.a) && !(obj instanceof D3.e)) {
            f(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e5) {
            l.i(e5, z.class.getName());
            throw e5;
        }
    }

    public static void d(int i5, Object obj) {
        if (obj == null || e(i5, obj)) {
            return;
        }
        f(obj, "kotlin.jvm.functions.Function" + i5);
        throw null;
    }

    public static boolean e(int i5, Object obj) {
        int i6;
        if (!(obj instanceof InterfaceC1230e)) {
            return false;
        }
        if (obj instanceof i) {
            i6 = ((i) obj).getArity();
        } else if (obj instanceof B3.a) {
            i6 = 0;
        } else if (obj instanceof B3.c) {
            i6 = 1;
        } else if (obj instanceof B3.e) {
            i6 = 2;
        } else if (obj instanceof B3.f) {
            i6 = 3;
        } else if (obj instanceof B3.g) {
            i6 = 4;
        } else {
            boolean z4 = obj instanceof V.a;
            i6 = z4 ? 5 : z4 ? 6 : z4 ? 7 : z4 ? 8 : z4 ? 9 : z4 ? 10 : z4 ? 11 : z4 ? 13 : z4 ? 14 : z4 ? 15 : z4 ? 16 : z4 ? 17 : z4 ? 18 : z4 ? 19 : z4 ? 20 : z4 ? 21 : -1;
        }
        return i6 == i5;
    }

    public static void f(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(B1.s.t(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        l.i(classCastException, z.class.getName());
        throw classCastException;
    }
}
