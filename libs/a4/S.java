package a4;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class S {

    /* renamed from: a, reason: collision with root package name */
    public static final Y3.g[] f8086a = new Y3.g[0];

    /* renamed from: b, reason: collision with root package name */
    public static final W3.a[] f8087b = new W3.a[0];

    public static final B a(String str, W3.a aVar) {
        return new B(str, new C(aVar));
    }

    public static final Set b(Y3.g gVar) {
        C3.l.f(gVar, "<this>");
        if (gVar instanceof InterfaceC0490j) {
            return ((InterfaceC0490j) gVar).h();
        }
        HashSet hashSet = new HashSet(gVar.e());
        int e5 = gVar.e();
        for (int i5 = 0; i5 < e5; i5++) {
            hashSet.add(gVar.f(i5));
        }
        return hashSet;
    }

    public static final Y3.g[] c(List list) {
        Y3.g[] gVarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (gVarArr = (Y3.g[]) list.toArray(new Y3.g[0])) == null) ? f8086a : gVarArr;
    }

    public static final C0502w d(String str, Enum[] enumArr) {
        C3.l.f(enumArr, "values");
        return new C0502w(str, enumArr);
    }

    public static final int e(Y3.g gVar, Y3.g[] gVarArr) {
        C3.l.f(gVar, "<this>");
        C3.l.f(gVarArr, "typeParams");
        int hashCode = (gVar.b().hashCode() * 31) + Arrays.hashCode(gVarArr);
        Y3.i iVar = new Y3.i(gVar, 0);
        int i5 = 1;
        int i6 = 1;
        while (true) {
            int i7 = 0;
            if (!iVar.hasNext()) {
                break;
            }
            int i8 = i6 * 31;
            String b5 = ((Y3.g) iVar.next()).b();
            if (b5 != null) {
                i7 = b5.hashCode();
            }
            i6 = i8 + i7;
        }
        Y3.i iVar2 = new Y3.i(gVar, 0);
        while (iVar2.hasNext()) {
            int i9 = i5 * 31;
            m4.l c5 = ((Y3.g) iVar2.next()).c();
            i5 = i9 + (c5 != null ? c5.hashCode() : 0);
        }
        return (((hashCode * 31) + i6) * 31) + i5;
    }

    public static final W3.a f(Object obj, W3.a... aVarArr) {
        Class[] clsArr;
        try {
            if (aVarArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = aVarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i5 = 0; i5 < length; i5++) {
                    clsArr2[i5] = W3.a.class;
                }
                clsArr = clsArr2;
            }
            Object invoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(aVarArr, aVarArr.length));
            if (invoke instanceof W3.a) {
                return (W3.a) invoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e5) {
            Throwable cause = e5.getCause();
            if (cause == null) {
                throw e5;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e5.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    public static final void g(int i5, int i6, Y3.g gVar) {
        C3.l.f(gVar, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i7 = (~i5) & i6;
        for (int i8 = 0; i8 < 32; i8++) {
            if ((i7 & 1) != 0) {
                arrayList.add(gVar.f(i8));
            }
            i7 >>>= 1;
        }
        String b5 = gVar.b();
        C3.l.f(b5, "serialName");
        throw new W3.b(arrayList, arrayList.size() == 1 ? "Field '" + ((String) arrayList.get(0)) + "' is required for type with serial name '" + b5 + "', but it was missing" : "Fields " + arrayList + " are required for type with serial name '" + b5 + "', but they were missing", null);
    }

    public static final void h(String str, I3.b bVar) {
        String str2;
        C3.l.f(bVar, "baseClass");
        StringBuilder sb = new StringBuilder("in the polymorphic scope of '");
        C3.f fVar = (C3.f) bVar;
        sb.append(fVar.b());
        sb.append('\'');
        String sb2 = sb.toString();
        if (str == null) {
            str2 = "Class discriminator was missing and no default serializers were registered " + sb2 + '.';
        } else {
            str2 = "Serializer for subclass '" + str + "' is not found " + sb2 + ".\nCheck if class with serial name '" + str + "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '" + str + "' has to be '@Serializable', and the base class '" + fVar.b() + "' has to be sealed and '@Serializable'.";
        }
        throw new IllegalArgumentException(str2);
    }
}
