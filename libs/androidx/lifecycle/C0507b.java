package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0507b {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f8565a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f8566b;

    public C0507b(HashMap hashMap) {
        this.f8566b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            EnumC0519n enumC0519n = (EnumC0519n) entry.getValue();
            List list = (List) this.f8565a.get(enumC0519n);
            if (list == null) {
                list = new ArrayList();
                this.f8565a.put(enumC0519n, list);
            }
            list.add((C0508c) entry.getKey());
        }
    }

    public static void a(List list, InterfaceC0524t interfaceC0524t, EnumC0519n enumC0519n, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0508c c0508c = (C0508c) list.get(size);
                c0508c.getClass();
                try {
                    int i5 = c0508c.f8567a;
                    Method method = c0508c.f8568b;
                    if (i5 == 0) {
                        method.invoke(obj, null);
                    } else if (i5 == 1) {
                        method.invoke(obj, interfaceC0524t);
                    } else if (i5 == 2) {
                        method.invoke(obj, interfaceC0524t, enumC0519n);
                    }
                } catch (IllegalAccessException e5) {
                    throw new RuntimeException(e5);
                } catch (InvocationTargetException e6) {
                    throw new RuntimeException("Failed to call observer method", e6.getCause());
                }
            }
        }
    }
}
