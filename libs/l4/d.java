package l4;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import r4.C1395k;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0985b[] f11419a;

    /* renamed from: b, reason: collision with root package name */
    public static final Map f11420b;

    static {
        C0985b c0985b = new C0985b(C0985b.f11406i, "");
        C1395k c1395k = C0985b.f11403f;
        C0985b c0985b2 = new C0985b(c1395k, "GET");
        C0985b c0985b3 = new C0985b(c1395k, "POST");
        C1395k c1395k2 = C0985b.f11404g;
        C0985b c0985b4 = new C0985b(c1395k2, "/");
        C0985b c0985b5 = new C0985b(c1395k2, "/index.html");
        C1395k c1395k3 = C0985b.f11405h;
        C0985b c0985b6 = new C0985b(c1395k3, "http");
        C0985b c0985b7 = new C0985b(c1395k3, "https");
        C1395k c1395k4 = C0985b.f11402e;
        C0985b[] c0985bArr = {c0985b, c0985b2, c0985b3, c0985b4, c0985b5, c0985b6, c0985b7, new C0985b(c1395k4, "200"), new C0985b(c1395k4, "204"), new C0985b(c1395k4, "206"), new C0985b(c1395k4, "304"), new C0985b(c1395k4, "400"), new C0985b(c1395k4, "404"), new C0985b(c1395k4, "500"), new C0985b("accept-charset", ""), new C0985b("accept-encoding", "gzip, deflate"), new C0985b("accept-language", ""), new C0985b("accept-ranges", ""), new C0985b("accept", ""), new C0985b("access-control-allow-origin", ""), new C0985b("age", ""), new C0985b("allow", ""), new C0985b("authorization", ""), new C0985b("cache-control", ""), new C0985b("content-disposition", ""), new C0985b("content-encoding", ""), new C0985b("content-language", ""), new C0985b("content-length", ""), new C0985b("content-location", ""), new C0985b("content-range", ""), new C0985b("content-type", ""), new C0985b("cookie", ""), new C0985b("date", ""), new C0985b("etag", ""), new C0985b("expect", ""), new C0985b("expires", ""), new C0985b("from", ""), new C0985b("host", ""), new C0985b("if-match", ""), new C0985b("if-modified-since", ""), new C0985b("if-none-match", ""), new C0985b("if-range", ""), new C0985b("if-unmodified-since", ""), new C0985b("last-modified", ""), new C0985b("link", ""), new C0985b("location", ""), new C0985b("max-forwards", ""), new C0985b("proxy-authenticate", ""), new C0985b("proxy-authorization", ""), new C0985b("range", ""), new C0985b("referer", ""), new C0985b("refresh", ""), new C0985b("retry-after", ""), new C0985b("server", ""), new C0985b("set-cookie", ""), new C0985b("strict-transport-security", ""), new C0985b("transfer-encoding", ""), new C0985b("user-agent", ""), new C0985b("vary", ""), new C0985b("via", ""), new C0985b("www-authenticate", "")};
        f11419a = c0985bArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i5 = 0; i5 < 61; i5++) {
            if (!linkedHashMap.containsKey(c0985bArr[i5].f11407a)) {
                linkedHashMap.put(c0985bArr[i5].f11407a, Integer.valueOf(i5));
            }
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C3.l.e(unmodifiableMap, "unmodifiableMap(result)");
        f11420b = unmodifiableMap;
    }

    public static void a(C1395k c1395k) {
        C3.l.f(c1395k, "name");
        int d5 = c1395k.d();
        for (int i5 = 0; i5 < d5; i5++) {
            byte i6 = c1395k.i(i5);
            if (65 <= i6 && i6 < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(c1395k.q()));
            }
        }
    }
}
