package e4;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import p3.AbstractC1291E;
import p3.C1315w;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public s f9502a;

    /* renamed from: d, reason: collision with root package name */
    public AbstractC0691c f9505d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedHashMap f9506e = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public String f9503b = "GET";

    /* renamed from: c, reason: collision with root package name */
    public L1.c f9504c = new L1.c(2);

    public final A a() {
        Map unmodifiableMap;
        s sVar = this.f9502a;
        if (sVar == null) {
            throw new IllegalStateException("url == null".toString());
        }
        String str = this.f9503b;
        q i5 = this.f9504c.i();
        AbstractC0691c abstractC0691c = this.f9505d;
        LinkedHashMap linkedHashMap = this.f9506e;
        byte[] bArr = f4.b.f9556a;
        C3.l.f(linkedHashMap, "<this>");
        if (linkedHashMap.isEmpty()) {
            unmodifiableMap = C1315w.f13648n;
        } else {
            unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            C3.l.e(unmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        }
        return new A(sVar, str, i5, abstractC0691c, unmodifiableMap);
    }

    public final void b(C0692d c0692d) {
        C3.l.f(c0692d, "cacheControl");
        String c0692d2 = c0692d.toString();
        if (c0692d2.length() == 0) {
            this.f9504c.u("Cache-Control");
        } else {
            c("Cache-Control", c0692d2);
        }
    }

    public final void c(String str, String str2) {
        C3.l.f(str, "name");
        C3.l.f(str2, "value");
        L1.c cVar = this.f9504c;
        cVar.getClass();
        AbstractC1291E.i(str);
        AbstractC1291E.j(str2, str);
        cVar.u(str);
        cVar.f(str, str2);
    }

    public final void d(String str, AbstractC0691c abstractC0691c) {
        C3.l.f(str, "method");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        }
        if (abstractC0691c == null) {
            if (!(!(str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")))) {
                throw new IllegalArgumentException(B1.s.i("method ", str, " must have a request body.").toString());
            }
        } else if (!e3.d.T(str)) {
            throw new IllegalArgumentException(B1.s.i("method ", str, " must not have a request body.").toString());
        }
        this.f9503b = str;
        this.f9505d = abstractC0691c;
    }

    public final void e(String str) {
        C3.l.f(str, "url");
        if (K3.v.g0(true, str, "ws:")) {
            String substring = str.substring(3);
            C3.l.e(substring, "this as java.lang.String).substring(startIndex)");
            str = "http:".concat(substring);
        } else if (K3.v.g0(true, str, "wss:")) {
            String substring2 = str.substring(4);
            C3.l.e(substring2, "this as java.lang.String).substring(startIndex)");
            str = "https:".concat(substring2);
        }
        C3.l.f(str, "<this>");
        r rVar = new r();
        rVar.d(null, str);
        this.f9502a = rVar.a();
    }
}
