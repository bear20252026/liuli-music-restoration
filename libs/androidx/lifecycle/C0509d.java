package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0509d {

    /* renamed from: c, reason: collision with root package name */
    public static final C0509d f8569c = new C0509d();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f8570a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f8571b = new HashMap();

    public static void b(HashMap hashMap, C0508c c0508c, EnumC0519n enumC0519n, Class cls) {
        EnumC0519n enumC0519n2 = (EnumC0519n) hashMap.get(c0508c);
        if (enumC0519n2 == null || enumC0519n == enumC0519n2) {
            if (enumC0519n2 == null) {
                hashMap.put(c0508c, enumC0519n);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0508c.f8568b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC0519n2 + ", new value " + enumC0519n);
    }

    public final C0507b a(Class cls, Method[] methodArr) {
        int i5;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f8570a;
        if (superclass != null) {
            C0507b c0507b = (C0507b) hashMap2.get(superclass);
            if (c0507b == null) {
                c0507b = a(superclass, null);
            }
            hashMap.putAll(c0507b.f8566b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C0507b c0507b2 = (C0507b) hashMap2.get(cls2);
            if (c0507b2 == null) {
                c0507b2 = a(cls2, null);
            }
            for (Map.Entry entry : c0507b2.f8566b.entrySet()) {
                b(hashMap, (C0508c) entry.getKey(), (EnumC0519n) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e5) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e5);
            }
        }
        boolean z4 = false;
        for (Method method : methodArr) {
            x xVar = (x) method.getAnnotation(x.class);
            if (xVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i5 = 0;
                } else {
                    if (!InterfaceC0524t.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i5 = 1;
                }
                EnumC0519n value = xVar.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC0519n.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != EnumC0519n.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i5 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(hashMap, new C0508c(i5, method), value, cls);
                z4 = true;
            }
        }
        C0507b c0507b3 = new C0507b(hashMap);
        hashMap2.put(cls, c0507b3);
        this.f8571b.put(cls, Boolean.valueOf(z4));
        return c0507b3;
    }
}
