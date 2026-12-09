package s2;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import b3.AbstractC0545d;
import c3.AbstractC0582K;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n2.C1146a;
import n2.l;
import n2.m;
import w1.C1658b;
import x1.c;
import x1.e;
import x1.r;

/* renamed from: s2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1484a implements m {

    /* renamed from: q, reason: collision with root package name */
    public static final Pattern f14684q = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* renamed from: r, reason: collision with root package name */
    public static final Pattern f14685r = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: n, reason: collision with root package name */
    public final StringBuilder f14686n = new StringBuilder();

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f14687o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public final r f14688p = new r();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static C1658b b(Spanned spanned, String str) {
        char c5;
        char c6;
        float f5;
        if (str == null) {
            return new C1658b(spanned, null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
        }
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c5 = 0;
                    break;
                }
                c5 = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c5 = 6;
                    break;
                }
                c5 = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c5 = 3;
                    break;
                }
                c5 = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c5 = 1;
                    break;
                }
                c5 = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c5 = 7;
                    break;
                }
                c5 = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c5 = 4;
                    break;
                }
                c5 = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c5 = 2;
                    break;
                }
                c5 = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c5 = '\b';
                    break;
                }
                c5 = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c5 = 5;
                    break;
                }
                c5 = 65535;
                break;
            default:
                c5 = 65535;
                break;
        }
        int i5 = (c5 == 0 || c5 == 1 || c5 == 2) ? 0 : (c5 == 3 || c5 == 4 || c5 == 5) ? 2 : 1;
        switch (str.hashCode()) {
            case -685620710:
                if (str.equals("{\\an1}")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    c6 = 7;
                    break;
                }
                c6 = 65535;
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    c6 = '\b';
                    break;
                }
                c6 = 65535;
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        int i6 = (c6 == 0 || c6 == 1 || c6 == 2) ? 2 : (c6 == 3 || c6 == 4 || c6 == 5) ? 0 : 1;
        float f6 = 0.92f;
        if (i5 == 0) {
            f5 = 0.08f;
        } else if (i5 == 1) {
            f5 = 0.5f;
        } else {
            if (i5 != 2) {
                throw new IllegalArgumentException();
            }
            f5 = 0.92f;
        }
        if (i6 == 0) {
            f6 = 0.08f;
        } else if (i6 == 1) {
            f6 = 0.5f;
        } else if (i6 != 2) {
            throw new IllegalArgumentException();
        }
        return new C1658b(spanned, null, null, null, f6, 0, i6, f5, i5, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
    }

    public static long c(Matcher matcher, int i5) {
        String group = matcher.group(i5 + 1);
        long parseLong = group != null ? Long.parseLong(group) * 3600000 : 0L;
        String group2 = matcher.group(i5 + 2);
        group2.getClass();
        long parseLong2 = (Long.parseLong(group2) * 60000) + parseLong;
        String group3 = matcher.group(i5 + 3);
        group3.getClass();
        long parseLong3 = (Long.parseLong(group3) * 1000) + parseLong2;
        String group4 = matcher.group(i5 + 4);
        if (group4 != null) {
            parseLong3 += Long.parseLong(group4);
        }
        return parseLong3 * 1000;
    }

    @Override // n2.m
    public final void k(byte[] bArr, int i5, int i6, l lVar, e eVar) {
        e eVar2;
        String h5;
        String str;
        e eVar3;
        C1484a c1484a = this;
        e eVar4 = eVar;
        String str2 = "SubripParser";
        r rVar = c1484a.f14688p;
        rVar.E(bArr, i5 + i6);
        rVar.G(i5);
        Charset C4 = rVar.C();
        if (C4 == null) {
            C4 = AbstractC0545d.f8670c;
        }
        long j5 = lVar.f12745a;
        ArrayList arrayList = (j5 == -9223372036854775807L || !lVar.f12746b) ? null : new ArrayList();
        while (true) {
            String h6 = rVar.h(C4);
            if (h6 == null) {
                break;
            }
            if (h6.length() != 0) {
                try {
                    Integer.parseInt(h6);
                    h5 = rVar.h(C4);
                } catch (NumberFormatException unused) {
                    eVar2 = eVar4;
                    c.x(str2, "Skipping invalid index: ".concat(h6));
                }
                if (h5 == null) {
                    c.x(str2, "Unexpected end");
                    break;
                }
                Matcher matcher = f14684q.matcher(h5);
                if (matcher.matches()) {
                    long c5 = c(matcher, 1);
                    long c6 = c(matcher, 6);
                    StringBuilder sb = c1484a.f14686n;
                    sb.setLength(0);
                    ArrayList arrayList2 = c1484a.f14687o;
                    arrayList2.clear();
                    String h7 = rVar.h(C4);
                    while (!TextUtils.isEmpty(h7)) {
                        if (sb.length() > 0) {
                            sb.append("<br>");
                        }
                        String trim = h7.trim();
                        StringBuilder sb2 = new StringBuilder(trim);
                        Matcher matcher2 = f14685r.matcher(trim);
                        int i7 = 0;
                        while (matcher2.find()) {
                            String group = matcher2.group();
                            arrayList2.add(group);
                            Matcher matcher3 = matcher2;
                            int start = matcher2.start() - i7;
                            int length = group.length();
                            sb2.replace(start, start + length, "");
                            i7 += length;
                            matcher2 = matcher3;
                            str2 = str2;
                        }
                        sb.append(sb2.toString());
                        h7 = rVar.h(C4);
                        str2 = str2;
                    }
                    String str3 = str2;
                    Spanned fromHtml = Html.fromHtml(sb.toString());
                    int i8 = 0;
                    while (true) {
                        if (i8 >= arrayList2.size()) {
                            str = null;
                            break;
                        }
                        str = (String) arrayList2.get(i8);
                        if (str.matches("\\{\\\\an[1-9]\\}")) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                    if (j5 == -9223372036854775807L || c5 >= j5) {
                        C1146a c1146a = new C1146a(AbstractC0582K.p(b(fromHtml, str)), c5, c6 - c5);
                        eVar3 = eVar;
                        eVar3.b(c1146a);
                    } else {
                        if (arrayList != null) {
                            arrayList.add(new C1146a(AbstractC0582K.p(b(fromHtml, str)), c5, c6 - c5));
                        }
                        eVar3 = eVar;
                    }
                    eVar4 = eVar3;
                    str2 = str3;
                    c1484a = this;
                } else {
                    eVar2 = eVar4;
                    c.x(str2, "Skipping invalid timing: ".concat(h5));
                    eVar4 = eVar2;
                    c1484a = this;
                }
            }
        }
        e eVar5 = eVar4;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                eVar5.b((C1146a) it.next());
            }
        }
    }

    @Override // n2.m
    public final int m() {
        return 1;
    }
}
