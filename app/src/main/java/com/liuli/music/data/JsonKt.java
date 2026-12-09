/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.JsonKt
 */
package com.liuli.music.data;

import C3.l;
import K3.o;
import K3.u;
import K3.v;
import b4.AbstractC0551c;
import b4.C;
import b4.C0550b;
import b4.EnumC0549a;
import b4.k;
import b4.m;
import b4.x;
import d.F;
import java.util.Iterator;
import o3.z;

/* loaded from: classes.dex */
public final class JsonKt {
    private static final AbstractC0551c AppJson;

    /* JADX WARN: Type inference failed for: r1v1, types: [b4.i, java.lang.Object] */
    static {
        C0550b c0550b = AbstractC0551c.f8696d;
        l.f(c0550b, "from");
        ?? obj = new Object();
        k kVar = c0550b.f8697a;
        obj.f8707a = kVar.f8724a;
        obj.f8708b = kVar.f8729f;
        obj.f8709c = kVar.f8725b;
        obj.f8710d = kVar.f8726c;
        boolean z4 = kVar.f8728e;
        obj.f8711e = z4;
        String str = kVar.f8730g;
        obj.f8712f = str;
        obj.f8713g = kVar.f8731h;
        String str2 = kVar.f8733j;
        obj.f8714h = str2;
        EnumC0549a enumC0549a = kVar.f8739p;
        obj.f8715i = enumC0549a;
        obj.f8716j = kVar.f8735l;
        obj.f8717k = kVar.f8736m;
        obj.f8718l = kVar.f8737n;
        obj.f8719m = kVar.f8738o;
        obj.f8720n = kVar.f8734k;
        obj.f8721o = kVar.f8727d;
        boolean z5 = kVar.f8732i;
        obj.f8722p = z5;
        obj.f8723q = c0550b.f8698b;
        AppJson$lambda$0(obj);
        if (z5) {
            if (!l.a(str2, "type")) {
                throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified".toString());
            }
            if (enumC0549a != EnumC0549a.f8694o) {
                throw new IllegalArgumentException("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.".toString());
            }
        }
        if (z4) {
            if (!l.a(str, "    ")) {
                for (int i5 = 0; i5 < str.length(); i5++) {
                    char charAt = str.charAt(i5);
                    if (charAt != ' ' && charAt != '\t' && charAt != '\r' && charAt != '\n') {
                        throw new IllegalArgumentException("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ".concat(str).toString());
                    }
                }
            }
        } else if (!l.a(str, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used".toString());
        }
        k kVar2 = new k(obj.f8707a, obj.f8709c, obj.f8710d, obj.f8721o, obj.f8711e, obj.f8708b, obj.f8712f, obj.f8713g, obj.f8722p, obj.f8714h, obj.f8720n, obj.f8716j, obj.f8717k, obj.f8718l, obj.f8719m, obj.f8715i);
        F f5 = obj.f8723q;
        l.f(f5, "module");
        AppJson = new AbstractC0551c(kVar2, f5);
    }

    private static final z AppJson$lambda$0(b4.i iVar) {
        l.f(iVar, "$this$Json");
        iVar.f8709c = true;
        iVar.f8710d = true;
        iVar.f8708b = false;
        iVar.f8713g = true;
        iVar.f8707a = true;
        return z.f13166a;
    }

    public static final b4.e a(m mVar, String str) {
        l.f(str, "key");
        x xVar = mVar instanceof x ? (x) mVar : null;
        m mVar2 = xVar != null ? (m) xVar.get(str) : null;
        if (mVar2 instanceof b4.e) {
            return (b4.e) mVar2;
        }
        return null;
    }

    public static final AbstractC0551c getAppJson() {
        return AppJson;
    }

    public static final Integer i(m mVar, String str) {
        l.f(str, "key");
        Long l5 = l(mVar, str);
        if (l5 != null) {
            return Integer.valueOf((int) l5.longValue());
        }
        return null;
    }

    public static final Long l(m mVar, String str) {
        Double X3;
        l.f(str, "key");
        String s5 = s(mVar, str);
        if (s5 == null || (X3 = u.X(s5)) == null) {
            return null;
        }
        return Long.valueOf((long) X3.doubleValue());
    }

    public static final x o(m mVar, String str) {
        l.f(str, "key");
        x xVar = mVar instanceof x ? (x) mVar : null;
        m mVar2 = xVar != null ? (m) xVar.get(str) : null;
        if (mVar2 instanceof x) {
            return (x) mVar2;
        }
        return null;
    }

    public static final m parseJson(String str) {
        l.f(str, "text");
        AbstractC0551c abstractC0551c = AppJson;
        String stripJsonp = stripJsonp(o.N0(str).toString());
        abstractC0551c.getClass();
        l.f(stripJsonp, "string");
        return (m) abstractC0551c.a(stripJsonp, b4.o.f8741a);
    }

    public static final m path(m mVar, String... strArr) {
        l.f(strArr, "keys");
        for (String str : strArr) {
            x xVar = mVar instanceof x ? (x) mVar : null;
            if (xVar == null || (mVar = (m) xVar.get(str)) == null) {
                return null;
            }
        }
        return mVar;
    }

    public static final String s(m mVar, String str) {
        l.f(str, "key");
        x xVar = mVar instanceof x ? (x) mVar : null;
        m mVar2 = xVar != null ? (m) xVar.get(str) : null;
        C c5 = mVar2 instanceof C ? (C) mVar2 : null;
        if (c5 == null || (c5 instanceof b4.u)) {
            return null;
        }
        String a5 = c5.a();
        if (a5.length() > 0) {
            return a5;
        }
        return null;
    }

    public static final String stripJsonp(String str) {
        l.f(str, "text");
        if (v.g0(false, str, "{") || v.g0(false, str, "[")) {
            return str;
        }
        int r02 = o.r0(str, '(', 0, false, 6);
        int w02 = o.w0(str, ')', 0, 6);
        if (r02 < 0 || r02 >= w02) {
            return str;
        }
        String substring = str.substring(r02 + 1, w02);
        l.e(substring, "substring(...)");
        return substring;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void walkObjects(m mVar, B3.c cVar) {
        l.f(mVar, "<this>");
        l.f(cVar, "visit");
        if (mVar instanceof x) {
            cVar.invoke(mVar);
            Iterator it = ((x) mVar).f8751n.values().iterator();
            while (it.hasNext()) {
                walkObjects((m) it.next(), cVar);
            }
            return;
        }
        if (mVar instanceof b4.e) {
            Iterator it2 = ((Iterable) mVar).iterator();
            while (it2.hasNext()) {
                walkObjects((m) it2.next(), cVar);
            }
        }
    }
}
