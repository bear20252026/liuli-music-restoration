package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import p3.AbstractC1304l;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public abstract class N {

    /* renamed from: a, reason: collision with root package name */
    public static final List f8552a = AbstractC1307o.W(Application.class, G.class);

    /* renamed from: b, reason: collision with root package name */
    public static final List f8553b = e4.l.G(G.class);

    public static final Constructor a(Class cls, List list) {
        C3.l.f(list, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        C3.l.e(constructors, "modelClass.constructors");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            C3.l.e(parameterTypes, "constructor.parameterTypes");
            List U4 = AbstractC1304l.U(parameterTypes);
            if (list.equals(U4)) {
                return constructor;
            }
            if (list.size() == U4.size() && U4.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final O b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (O) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e5) {
            throw new RuntimeException("Failed to access " + cls, e5);
        } catch (InstantiationException e6) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e7.getCause());
        }
    }
}
