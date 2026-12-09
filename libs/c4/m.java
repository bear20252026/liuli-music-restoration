package c4;

import A2.C0032v;
import I1.A;
import a4.C0501v;
import b4.AbstractC0551c;
import d.F;
import java.lang.annotation.Annotation;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p3.AbstractC1288B;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final n f8950a = new Object();

    public static final j a(Number number, String str) {
        return new j("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) j(str, -1)), 1);
    }

    public static final j b(String str, CharSequence charSequence, int i5) {
        C3.l.f(str, "message");
        C3.l.f(charSequence, "input");
        String str2 = str + "\nJSON input: " + ((Object) j(charSequence, i5));
        C3.l.f(str2, "message");
        if (i5 >= 0) {
            str2 = "Unexpected JSON token at offset " + i5 + ": " + str2;
        }
        return new j(str2, 0);
    }

    public static final void c(LinkedHashMap linkedHashMap, Y3.g gVar, String str, int i5) {
        String str2 = C3.l.a(gVar.c(), Y3.j.f7897n) ? "enum value" : "property";
        if (!linkedHashMap.containsKey(str)) {
            linkedHashMap.put(str, Integer.valueOf(i5));
            return;
        }
        String str3 = "The suggested name '" + str + "' for " + str2 + ' ' + gVar.f(i5) + " is already one of the names for " + str2 + ' ' + gVar.f(((Number) AbstractC1288B.E(str, linkedHashMap)).intValue()) + " in " + gVar;
        C3.l.f(str3, "message");
        throw new IllegalArgumentException(str3);
    }

    public static final Y3.g d(Y3.g gVar, F f5) {
        C3.l.f(gVar, "<this>");
        C3.l.f(f5, "module");
        if (!C3.l.a(gVar.c(), Y3.j.f7896m)) {
            return gVar.g() ? d(gVar.k(0), f5) : gVar;
        }
        android.support.v4.media.session.b.q(gVar);
        return gVar;
    }

    public static final byte e(char c5) {
        if (c5 < '~') {
            return d.f8938b[c5];
        }
        return (byte) 0;
    }

    public static final String f(Y3.g gVar, AbstractC0551c abstractC0551c) {
        C3.l.f(gVar, "<this>");
        C3.l.f(abstractC0551c, "json");
        for (Annotation annotation : gVar.d()) {
            if (annotation instanceof b4.j) {
                return ((b4.j) annotation).discriminator();
            }
        }
        return abstractC0551c.f8697a.f8733j;
    }

    public static final void g(AbstractC0551c abstractC0551c, A a5, W3.a aVar, Object obj) {
        C3.l.f(abstractC0551c, "json");
        C3.l.f(aVar, "serializer");
        new s(abstractC0551c.f8697a.f8728e ? new h(a5, abstractC0551c) : new e(a5), abstractC0551c, x.f8991p, new s[x.f8996u.a()]).e(aVar, obj);
    }

    public static final int h(Y3.g gVar, AbstractC0551c abstractC0551c, String str) {
        C3.l.f(gVar, "<this>");
        C3.l.f(abstractC0551c, "json");
        C3.l.f(str, "name");
        b4.k kVar = abstractC0551c.f8697a;
        boolean z4 = kVar.f8736m;
        n nVar = f8950a;
        C0032v c0032v = abstractC0551c.f8699c;
        if (z4 && C3.l.a(gVar.c(), Y3.j.f7897n)) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            C3.l.e(lowerCase, "toLowerCase(...)");
            C0501v c0501v = new C0501v(gVar, 2, abstractC0551c);
            c0032v.getClass();
            Object p4 = c0032v.p(gVar, nVar);
            if (p4 == null) {
                p4 = c0501v.a();
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c0032v.f311n;
                Object obj = concurrentHashMap.get(gVar);
                if (obj == null) {
                    obj = new ConcurrentHashMap(2);
                    concurrentHashMap.put(gVar, obj);
                }
                ((Map) obj).put(nVar, p4);
            }
            Integer num = (Integer) ((Map) p4).get(lowerCase);
            if (num != null) {
                return num.intValue();
            }
            return -3;
        }
        k(gVar, abstractC0551c);
        int a5 = gVar.a(str);
        if (a5 != -3 || !kVar.f8735l) {
            return a5;
        }
        C0501v c0501v2 = new C0501v(gVar, 2, abstractC0551c);
        c0032v.getClass();
        Object p5 = c0032v.p(gVar, nVar);
        if (p5 == null) {
            p5 = c0501v2.a();
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) c0032v.f311n;
            Object obj2 = concurrentHashMap2.get(gVar);
            if (obj2 == null) {
                obj2 = new ConcurrentHashMap(2);
                concurrentHashMap2.put(gVar, obj2);
            }
            ((Map) obj2).put(nVar, p5);
        }
        Integer num2 = (Integer) ((Map) p5).get(str);
        if (num2 != null) {
            return num2.intValue();
        }
        return -3;
    }

    public static final void i(u uVar, String str) {
        C3.l.f(uVar, "<this>");
        C3.l.f(str, "entity");
        uVar.p("Trailing comma before the end of JSON ".concat(str), uVar.f8984o - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static final CharSequence j(CharSequence charSequence, int i5) {
        C3.l.f(charSequence, "<this>");
        if (charSequence.length() < 200) {
            return charSequence;
        }
        if (i5 == -1) {
            int length = charSequence.length() - 60;
            if (length <= 0) {
                return charSequence;
            }
            return "....." + charSequence.subSequence(length, charSequence.length()).toString();
        }
        int i6 = i5 - 30;
        int i7 = i5 + 30;
        String str = i6 <= 0 ? "" : ".....";
        String str2 = i7 >= charSequence.length() ? "" : ".....";
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (i6 < 0) {
            i6 = 0;
        }
        int length2 = charSequence.length();
        if (i7 > length2) {
            i7 = length2;
        }
        sb.append(charSequence.subSequence(i6, i7).toString());
        sb.append(str2);
        return sb.toString();
    }

    public static final void k(Y3.g gVar, AbstractC0551c abstractC0551c) {
        C3.l.f(gVar, "<this>");
        C3.l.f(abstractC0551c, "json");
        if (C3.l.a(gVar.c(), Y3.k.f7898m)) {
            abstractC0551c.f8697a.getClass();
        }
    }

    public static final x l(Y3.g gVar, AbstractC0551c abstractC0551c) {
        C3.l.f(abstractC0551c, "<this>");
        C3.l.f(gVar, "desc");
        m4.l c5 = gVar.c();
        if (c5 instanceof Y3.d) {
            return x.f8994s;
        }
        if (C3.l.a(c5, Y3.k.f7899n)) {
            return x.f8992q;
        }
        if (!C3.l.a(c5, Y3.k.f7900o)) {
            return x.f8991p;
        }
        Y3.g d5 = d(gVar.k(0), abstractC0551c.f8698b);
        m4.l c6 = d5.c();
        if ((c6 instanceof Y3.f) || C3.l.a(c6, Y3.j.f7897n)) {
            return x.f8993r;
        }
        if (abstractC0551c.f8697a.f8727d) {
            return x.f8992q;
        }
        throw new j("Value of type '" + d5.b() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + d5.c() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.", 1);
    }

    public static final void m(u uVar, Number number) {
        C3.l.f(uVar, "<this>");
        u.q(uVar, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
        throw null;
    }

    public static final String n(byte b5) {
        return b5 == 1 ? "quotation mark '\"'" : b5 == 2 ? "string escape sequence '\\'" : b5 == 4 ? "comma ','" : b5 == 5 ? "colon ':'" : b5 == 6 ? "start of the object '{'" : b5 == 7 ? "end of the object '}'" : b5 == 8 ? "start of the array '['" : b5 == 9 ? "end of the array ']'" : b5 == 10 ? "end of the input" : b5 == Byte.MAX_VALUE ? "invalid token" : "valid token";
    }
}
