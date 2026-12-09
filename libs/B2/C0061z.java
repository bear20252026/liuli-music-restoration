package B2;

import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p3.AbstractC1306n;
import v.AbstractC1557c;

/* renamed from: B2.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0061z extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f649o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B f650p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0061z(B b5, int i5) {
        super(0);
        this.f649o = i5;
        this.f650p = b5;
    }

    @Override // B3.a
    public final Object a() {
        List list;
        switch (this.f649o) {
            case 0:
                o3.j jVar = (o3.j) this.f650p.f444h.getValue();
                return (jVar == null || (list = (List) jVar.f13145n) == null) ? new ArrayList() : list;
            case 1:
                String str = this.f650p.f437a;
                if (str == null || Uri.parse(str).getFragment() == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                String fragment = Uri.parse(str).getFragment();
                StringBuilder sb = new StringBuilder();
                C3.l.c(fragment);
                B.a(fragment, arrayList, sb);
                String sb2 = sb.toString();
                C3.l.e(sb2, "fragRegex.toString()");
                return new o3.j(arrayList, sb2);
            case 2:
                String str2 = (String) this.f650p.f446j.getValue();
                if (str2 != null) {
                    return Pattern.compile(str2, 2);
                }
                return null;
            case 3:
                o3.j jVar2 = (o3.j) this.f650p.f444h.getValue();
                if (jVar2 != null) {
                    return (String) jVar2.f13146o;
                }
                return null;
            case 4:
                String str3 = this.f650p.f437a;
                return Boolean.valueOf((str3 == null || Uri.parse(str3).getQuery() == null) ? false : true);
            case AbstractC1557c.f15657f /* 5 */:
                this.f650p.getClass();
                return null;
            case AbstractC1557c.f15655d /* 6 */:
                String str4 = this.f650p.f439c;
                if (str4 != null) {
                    return Pattern.compile(str4, 2);
                }
                return null;
            default:
                B b5 = this.f650p;
                b5.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (((Boolean) b5.f441e.getValue()).booleanValue()) {
                    String str5 = b5.f437a;
                    Uri parse = Uri.parse(str5);
                    for (String str6 : parse.getQueryParameterNames()) {
                        StringBuilder sb3 = new StringBuilder();
                        List<String> queryParameters = parse.getQueryParameters(str6);
                        if (queryParameters.size() > 1) {
                            throw new IllegalArgumentException(("Query parameter " + str6 + " must only be present once in " + str5 + ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                        }
                        String str7 = (String) AbstractC1306n.n0(queryParameters);
                        if (str7 == null) {
                            b5.f443g = true;
                            str7 = str6;
                        }
                        Matcher matcher = B.f436n.matcher(str7);
                        C0060y c0060y = new C0060y();
                        int i5 = 0;
                        while (matcher.find()) {
                            String group = matcher.group(1);
                            C3.l.d(group, "null cannot be cast to non-null type kotlin.String");
                            c0060y.f648b.add(group);
                            C3.l.e(str7, "queryParam");
                            String substring = str7.substring(i5, matcher.start());
                            C3.l.e(substring, "substring(...)");
                            sb3.append(Pattern.quote(substring));
                            sb3.append("(.+?)?");
                            i5 = matcher.end();
                        }
                        if (i5 < str7.length()) {
                            String substring2 = str7.substring(i5);
                            C3.l.e(substring2, "substring(...)");
                            sb3.append(Pattern.quote(substring2));
                        }
                        String sb4 = sb3.toString();
                        C3.l.e(sb4, "argRegex.toString()");
                        c0060y.f647a = K3.v.e0(sb4, ".*", "\\E.*\\Q");
                        C3.l.e(str6, "paramName");
                        linkedHashMap.put(str6, c0060y);
                    }
                }
                return linkedHashMap;
        }
    }
}
