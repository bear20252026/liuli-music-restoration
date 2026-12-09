package u3;

import C3.l;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import s3.InterfaceC1488d;

/* renamed from: u3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1540a implements InterfaceC1488d, InterfaceC1543d, Serializable {
    private final InterfaceC1488d completion;

    public AbstractC1540a(InterfaceC1488d interfaceC1488d) {
        this.completion = interfaceC1488d;
    }

    public InterfaceC1488d create(InterfaceC1488d interfaceC1488d) {
        l.f(interfaceC1488d, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public InterfaceC1543d getCallerFrame() {
        InterfaceC1488d interfaceC1488d = this.completion;
        if (interfaceC1488d instanceof InterfaceC1543d) {
            return (InterfaceC1543d) interfaceC1488d;
        }
        return null;
    }

    public final InterfaceC1488d getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i5;
        String str;
        InterfaceC1544e interfaceC1544e = (InterfaceC1544e) getClass().getAnnotation(InterfaceC1544e.class);
        String str2 = null;
        if (interfaceC1544e == null) {
            return null;
        }
        int v4 = interfaceC1544e.v();
        if (v4 > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v4 + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i5 = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i5 = -1;
        }
        int i6 = i5 >= 0 ? interfaceC1544e.l()[i5] : -1;
        n4.h hVar = AbstractC1545f.f15563b;
        n4.h hVar2 = AbstractC1545f.f15562a;
        if (hVar == null) {
            try {
                n4.h hVar3 = new n4.h(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                AbstractC1545f.f15563b = hVar3;
                hVar = hVar3;
            } catch (Exception unused2) {
                AbstractC1545f.f15563b = hVar2;
                hVar = hVar2;
            }
        }
        if (hVar != hVar2) {
            Method method = hVar.f12795a;
            Object invoke = method != null ? method.invoke(getClass(), null) : null;
            if (invoke != null) {
                Method method2 = hVar.f12796b;
                Object invoke2 = method2 != null ? method2.invoke(invoke, null) : null;
                if (invoke2 != null) {
                    Method method3 = hVar.f12797c;
                    Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
                    if (invoke3 instanceof String) {
                        str2 = (String) invoke3;
                    }
                }
            }
        }
        if (str2 == null) {
            str = interfaceC1544e.c();
        } else {
            str = str2 + '/' + interfaceC1544e.c();
        }
        return new StackTraceElement(str, interfaceC1544e.m(), interfaceC1544e.f(), i6);
    }

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    @Override // s3.InterfaceC1488d
    public final void resumeWith(Object obj) {
        InterfaceC1488d interfaceC1488d = this;
        while (true) {
            AbstractC1540a abstractC1540a = (AbstractC1540a) interfaceC1488d;
            InterfaceC1488d interfaceC1488d2 = abstractC1540a.completion;
            l.c(interfaceC1488d2);
            try {
                obj = abstractC1540a.invokeSuspend(obj);
                if (obj == t3.a.f14864n) {
                    return;
                }
            } catch (Throwable th) {
                obj = e3.d.J(th);
            }
            abstractC1540a.releaseIntercepted();
            if (!(interfaceC1488d2 instanceof AbstractC1540a)) {
                interfaceC1488d2.resumeWith(obj);
                return;
            }
            interfaceC1488d = interfaceC1488d2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        l.f(interfaceC1488d, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
