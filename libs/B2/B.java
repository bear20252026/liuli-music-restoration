package B2;

import android.net.Uri;
import android.os.Bundle;
import e1.AbstractC0672c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p3.AbstractC1291E;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import p3.AbstractC1308p;
import p3.AbstractC1312t;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: m, reason: collision with root package name */
    public static final Pattern f435m = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");

    /* renamed from: n, reason: collision with root package name */
    public static final Pattern f436n = Pattern.compile("\\{(.+?)\\}");

    /* renamed from: a, reason: collision with root package name */
    public final String f437a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f438b;

    /* renamed from: c, reason: collision with root package name */
    public final String f439c;

    /* renamed from: d, reason: collision with root package name */
    public final o3.o f440d;

    /* renamed from: e, reason: collision with root package name */
    public final o3.o f441e;

    /* renamed from: f, reason: collision with root package name */
    public final o3.g f442f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f443g;

    /* renamed from: h, reason: collision with root package name */
    public final o3.g f444h;

    /* renamed from: i, reason: collision with root package name */
    public final o3.g f445i;

    /* renamed from: j, reason: collision with root package name */
    public final o3.g f446j;

    /* renamed from: k, reason: collision with root package name */
    public final o3.o f447k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f448l;

    public B(String str) {
        this.f437a = str;
        ArrayList arrayList = new ArrayList();
        this.f438b = arrayList;
        this.f440d = AbstractC1291E.u(new C0061z(this, 6));
        this.f441e = AbstractC1291E.u(new C0061z(this, 4));
        o3.h hVar = o3.h.f13143o;
        this.f442f = AbstractC1291E.t(hVar, new C0061z(this, 7));
        this.f444h = AbstractC1291E.t(hVar, new C0061z(this, 1));
        this.f445i = AbstractC1291E.t(hVar, new C0061z(this, 0));
        this.f446j = AbstractC1291E.t(hVar, new C0061z(this, 3));
        this.f447k = AbstractC1291E.u(new C0061z(this, 2));
        AbstractC1291E.u(new C0061z(this, 5));
        StringBuilder sb = new StringBuilder("^");
        if (!f435m.matcher(str).find()) {
            sb.append("http[s]?://");
        }
        Matcher matcher = Pattern.compile("(\\?|\\#|$)").matcher(str);
        matcher.find();
        boolean z4 = false;
        String substring = str.substring(0, matcher.start());
        C3.l.e(substring, "substring(...)");
        a(substring, arrayList, sb);
        if (!K3.o.l0(sb, ".*") && !K3.o.l0(sb, "([^/]+?)")) {
            z4 = true;
        }
        this.f448l = z4;
        sb.append("($|(\\?(.)*)|(\\#(.)*))");
        String sb2 = sb.toString();
        C3.l.e(sb2, "uriRegex.toString()");
        this.f439c = K3.v.e0(sb2, ".*", "\\E.*\\Q");
    }

    public static void a(String str, ArrayList arrayList, StringBuilder sb) {
        Matcher matcher = f436n.matcher(str);
        int i5 = 0;
        while (matcher.find()) {
            String group = matcher.group(1);
            C3.l.d(group, "null cannot be cast to non-null type kotlin.String");
            arrayList.add(group);
            if (matcher.start() > i5) {
                String substring = str.substring(i5, matcher.start());
                C3.l.e(substring, "substring(...)");
                sb.append(Pattern.quote(substring));
            }
            sb.append("([^/]*?|)");
            i5 = matcher.end();
        }
        if (i5 < str.length()) {
            String substring2 = str.substring(i5);
            C3.l.e(substring2, "substring(...)");
            sb.append(Pattern.quote(substring2));
        }
    }

    public static void g(Bundle bundle, String str, String str2, C0043g c0043g) {
        if (c0043g == null) {
            bundle.putString(str, str2);
            return;
        }
        Z z4 = c0043g.f584a;
        z4.getClass();
        C3.l.f(str, "key");
        z4.e(bundle, str, z4.d(str2));
    }

    public final int b(Uri uri) {
        String str;
        if (uri == null || (str = this.f437a) == null) {
            return 0;
        }
        List<String> pathSegments = uri.getPathSegments();
        List<String> pathSegments2 = Uri.parse(str).getPathSegments();
        C3.l.e(pathSegments, "requestedPathSegments");
        C3.l.e(pathSegments2, "uriPathSegments");
        Set I02 = AbstractC1306n.I0(pathSegments);
        I02.retainAll(pathSegments2);
        return I02.size();
    }

    public final ArrayList c() {
        ArrayList arrayList = this.f438b;
        Collection values = ((Map) this.f442f.getValue()).values();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = values.iterator();
        while (it.hasNext()) {
            AbstractC1312t.e0(arrayList2, ((C0060y) it.next()).f648b);
        }
        return AbstractC1306n.x0(AbstractC1306n.x0(arrayList, arrayList2), (List) this.f445i.getValue());
    }

    public final Bundle d(Uri uri, Map map) {
        C3.l.f(uri, "deepLink");
        C3.l.f(map, "arguments");
        Pattern pattern = (Pattern) this.f440d.getValue();
        Matcher matcher = pattern != null ? pattern.matcher(uri.toString()) : null;
        if (matcher == null || !matcher.matches()) {
            return null;
        }
        Bundle bundle = new Bundle();
        if (!e(matcher, bundle, map)) {
            return null;
        }
        if (((Boolean) this.f441e.getValue()).booleanValue() && !f(uri, bundle, map)) {
            return null;
        }
        String fragment = uri.getFragment();
        Pattern pattern2 = (Pattern) this.f447k.getValue();
        Matcher matcher2 = pattern2 != null ? pattern2.matcher(String.valueOf(fragment)) : null;
        if (matcher2 != null && matcher2.matches()) {
            List list = (List) this.f445i.getValue();
            ArrayList arrayList = new ArrayList(AbstractC1308p.c0(list, 10));
            int i5 = 0;
            for (Object obj : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    AbstractC1307o.b0();
                    throw null;
                }
                String str = (String) obj;
                String decode = Uri.decode(matcher2.group(i6));
                C0043g c0043g = (C0043g) map.get(str);
                try {
                    C3.l.e(decode, "value");
                    g(bundle, str, decode, c0043g);
                    arrayList.add(o3.z.f13166a);
                    i5 = i6;
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        if (!E3.a.c0(map, new A(0, bundle)).isEmpty()) {
            return null;
        }
        return bundle;
    }

    public final boolean e(Matcher matcher, Bundle bundle, Map map) {
        ArrayList arrayList = this.f438b;
        ArrayList arrayList2 = new ArrayList(AbstractC1308p.c0(arrayList, 10));
        Iterator it = arrayList.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i6 = i5 + 1;
            if (i5 < 0) {
                AbstractC1307o.b0();
                throw null;
            }
            String str = (String) next;
            String decode = Uri.decode(matcher.group(i6));
            C0043g c0043g = (C0043g) map.get(str);
            try {
                C3.l.e(decode, "value");
                g(bundle, str, decode, c0043g);
                arrayList2.add(o3.z.f13166a);
                i5 = i6;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof B)) {
            return false;
        }
        return C3.l.a(this.f437a, ((B) obj).f437a) && C3.l.a(null, null) && C3.l.a(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean f(Uri uri, Bundle bundle, Map map) {
        Object obj;
        boolean z4;
        String query;
        loop0: for (Map.Entry entry : ((Map) this.f442f.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            C0060y c0060y = (C0060y) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (this.f443g && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = e4.l.G(query);
            }
            C3.l.e(queryParameters, "inputParams");
            o3.z zVar = o3.z.f13166a;
            int i5 = 0;
            Bundle m2 = AbstractC0672c.m(new o3.j[0]);
            Iterator it = c0060y.f648b.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                C0043g c0043g = (C0043g) map.get(str2);
                Z z5 = c0043g != null ? c0043g.f584a : null;
                if ((z5 instanceof S) && !c0043g.f585b) {
                    z5.e(m2, str2, ((S) z5).h());
                }
            }
            for (String str3 : queryParameters) {
                String str4 = c0060y.f647a;
                Matcher matcher = str4 != null ? Pattern.compile(str4, 32).matcher(str3) : null;
                if (matcher == null || !matcher.matches()) {
                    return i5;
                }
                ArrayList arrayList = c0060y.f648b;
                ArrayList arrayList2 = new ArrayList(AbstractC1308p.c0(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                int i6 = i5;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        AbstractC1307o.b0();
                        throw null;
                    }
                    String str5 = (String) next;
                    String group = matcher.group(i7);
                    if (group == null) {
                        group = "";
                    }
                    C0043g c0043g2 = (C0043g) map.get(str5);
                    if (m2.containsKey(str5)) {
                        if (m2.containsKey(str5)) {
                            if (c0043g2 != null) {
                                Z z6 = c0043g2.f584a;
                                Object a5 = z6.a(str5, m2);
                                if (!m2.containsKey(str5)) {
                                    throw new IllegalArgumentException("There is no previous value in this bundle.");
                                    break loop0;
                                }
                                z6.e(m2, str5, z6.c(a5, group));
                            }
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        obj = Boolean.valueOf(z4);
                        arrayList2.add(obj);
                        i6 = i7;
                        i5 = 0;
                    } else {
                        g(m2, str5, group, c0043g2);
                        obj = zVar;
                        arrayList2.add(obj);
                        i6 = i7;
                        i5 = 0;
                    }
                }
            }
            bundle.putAll(m2);
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f437a;
        return (str != null ? str.hashCode() : 0) * 961;
    }
}
