package m4;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class i implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final List f12679a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12680b;

    /* renamed from: c, reason: collision with root package name */
    public String f12681c;

    public i(ArrayList arrayList) {
        this.f12679a = arrayList;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        C3.l.f(obj, "proxy");
        C3.l.f(method, "method");
        if (objArr == null) {
            objArr = new Object[0];
        }
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (C3.l.a(name, "supports") && C3.l.a(Boolean.TYPE, returnType)) {
            return Boolean.TRUE;
        }
        if (C3.l.a(name, "unsupported") && C3.l.a(Void.TYPE, returnType)) {
            this.f12680b = true;
            return null;
        }
        boolean a5 = C3.l.a(name, "protocols");
        List list = this.f12679a;
        if (a5 && objArr.length == 0) {
            return list;
        }
        if ((C3.l.a(name, "selectProtocol") || C3.l.a(name, "select")) && String.class.equals(returnType) && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof List) {
                C3.l.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                List list2 = (List) obj2;
                int size = list2.size();
                if (size >= 0) {
                    int i5 = 0;
                    while (true) {
                        Object obj3 = list2.get(i5);
                        C3.l.d(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj3;
                        if (!list.contains(str)) {
                            if (i5 == size) {
                                break;
                            }
                            i5++;
                        } else {
                            this.f12681c = str;
                            return str;
                        }
                    }
                }
                String str2 = (String) list.get(0);
                this.f12681c = str2;
                return str2;
            }
        }
        if ((!C3.l.a(name, "protocolSelected") && !C3.l.a(name, "selected")) || objArr.length != 1) {
            return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
        }
        Object obj4 = objArr[0];
        C3.l.d(obj4, "null cannot be cast to non-null type kotlin.String");
        this.f12681c = (String) obj4;
        return null;
    }
}
