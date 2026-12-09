package e4;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: j, reason: collision with root package name */
    public static final char[] f9435j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    public final String f9436a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9437b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9438c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9439d;

    /* renamed from: e, reason: collision with root package name */
    public final int f9440e;

    /* renamed from: f, reason: collision with root package name */
    public final List f9441f;

    /* renamed from: g, reason: collision with root package name */
    public final String f9442g;

    /* renamed from: h, reason: collision with root package name */
    public final String f9443h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f9444i;

    public s(String str, String str2, String str3, String str4, int i5, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        C3.l.f(str, "scheme");
        C3.l.f(str4, "host");
        this.f9436a = str;
        this.f9437b = str2;
        this.f9438c = str3;
        this.f9439d = str4;
        this.f9440e = i5;
        this.f9441f = arrayList2;
        this.f9442g = str5;
        this.f9443h = str6;
        this.f9444i = str.equals("https");
    }

    public final String a() {
        if (this.f9438c.length() == 0) {
            return "";
        }
        int length = this.f9436a.length() + 3;
        String str = this.f9443h;
        String substring = str.substring(K3.o.r0(str, ':', length, false, 4) + 1, K3.o.r0(str, '@', 0, false, 6));
        C3.l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final String b() {
        int length = this.f9436a.length() + 3;
        String str = this.f9443h;
        int r02 = K3.o.r0(str, '/', length, false, 4);
        String substring = str.substring(r02, f4.b.f(r02, str.length(), str, "?#"));
        C3.l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final ArrayList c() {
        int length = this.f9436a.length() + 3;
        String str = this.f9443h;
        int r02 = K3.o.r0(str, '/', length, false, 4);
        int f5 = f4.b.f(r02, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (r02 < f5) {
            int i5 = r02 + 1;
            int g5 = f4.b.g(str, '/', i5, f5);
            String substring = str.substring(i5, g5);
            C3.l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(substring);
            r02 = g5;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f9441f == null) {
            return null;
        }
        String str = this.f9443h;
        int r02 = K3.o.r0(str, '?', 0, false, 6) + 1;
        String substring = str.substring(r02, f4.b.g(str, '#', r02, str.length()));
        C3.l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final String e() {
        if (this.f9437b.length() == 0) {
            return "";
        }
        int length = this.f9436a.length() + 3;
        String str = this.f9443h;
        String substring = str.substring(length, f4.b.f(length, str.length(), str, ":@"));
        C3.l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof s) && C3.l.a(((s) obj).f9443h, this.f9443h);
    }

    public final String f() {
        r rVar;
        try {
            rVar = new r();
            rVar.d(this, "/...");
        } catch (IllegalArgumentException unused) {
            rVar = null;
        }
        C3.l.c(rVar);
        rVar.f9430e = C0690b.b("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
        rVar.f9431f = C0690b.b("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
        return rVar.a().f9443h;
    }

    public final URI g() {
        String substring;
        String str;
        r rVar = new r();
        String str2 = this.f9436a;
        rVar.f9429d = str2;
        rVar.f9430e = e();
        rVar.f9431f = a();
        rVar.f9432g = this.f9439d;
        C3.l.f(str2, "scheme");
        int i5 = str2.equals("http") ? 80 : str2.equals("https") ? 443 : -1;
        int i6 = this.f9440e;
        rVar.f9427b = i6 != i5 ? i6 : -1;
        ArrayList arrayList = rVar.f9428c;
        arrayList.clear();
        arrayList.addAll(c());
        String d5 = d();
        rVar.f9434i = d5 != null ? C0690b.g(C0690b.b(d5, 0, 0, " \"'<>#", true, false, true, false, null, 211)) : null;
        if (this.f9442g == null) {
            substring = null;
        } else {
            String str3 = this.f9443h;
            substring = str3.substring(K3.o.r0(str3, '#', 0, false, 6) + 1);
            C3.l.e(substring, "this as java.lang.String).substring(startIndex)");
        }
        rVar.f9433h = substring;
        String str4 = (String) rVar.f9432g;
        if (str4 != null) {
            Pattern compile = Pattern.compile("[\"<>^`{|}]");
            C3.l.e(compile, "compile(...)");
            str = compile.matcher(str4).replaceAll("");
            C3.l.e(str, "replaceAll(...)");
        } else {
            str = null;
        }
        rVar.f9432g = str;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            arrayList.set(i7, C0690b.b((String) arrayList.get(i7), 0, 0, "[]", true, true, false, false, null, 227));
        }
        ArrayList arrayList2 = (ArrayList) rVar.f9434i;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i8 = 0; i8 < size2; i8++) {
                String str5 = (String) arrayList2.get(i8);
                arrayList2.set(i8, str5 != null ? C0690b.b(str5, 0, 0, "\\^`{|}", true, true, true, false, null, 195) : null);
            }
        }
        String str6 = (String) rVar.f9433h;
        rVar.f9433h = str6 != null ? C0690b.b(str6, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163) : null;
        String rVar2 = rVar.toString();
        try {
            return new URI(rVar2);
        } catch (URISyntaxException e5) {
            try {
                Pattern compile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                C3.l.e(compile2, "compile(...)");
                String replaceAll = compile2.matcher(rVar2).replaceAll("");
                C3.l.e(replaceAll, "replaceAll(...)");
                URI create = URI.create(replaceAll);
                C3.l.e(create, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e5);
            }
        }
    }

    public final int hashCode() {
        return this.f9443h.hashCode();
    }

    public final String toString() {
        return this.f9443h;
    }
}
