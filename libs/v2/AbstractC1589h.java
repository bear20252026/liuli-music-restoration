package v2;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import b3.AbstractC0545d;
import e4.l;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import v.AbstractC1557c;
import x1.r;
import x1.y;

/* renamed from: v2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1589h {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f15821a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f15822b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c, reason: collision with root package name */
    public static final Map f15823c;

    /* renamed from: d, reason: collision with root package name */
    public static final Map f15824d;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f15823c = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f15824d = Collections.unmodifiableMap(hashMap2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void a(String str, C1586e c1586e, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        char c5;
        int i5;
        int i6 = c1586e.f15805b;
        int length = spannableStringBuilder.length();
        String str2 = c1586e.f15804a;
        str2.getClass();
        int i7 = -1;
        switch (str2.hashCode()) {
            case 0:
                if (str2.equals("")) {
                    c5 = 0;
                    break;
                }
                c5 = 65535;
                break;
            case 98:
                if (str2.equals("b")) {
                    c5 = 1;
                    break;
                }
                c5 = 65535;
                break;
            case 99:
                if (str2.equals("c")) {
                    c5 = 2;
                    break;
                }
                c5 = 65535;
                break;
            case 105:
                if (str2.equals("i")) {
                    c5 = 3;
                    break;
                }
                c5 = 65535;
                break;
            case 117:
                if (str2.equals("u")) {
                    c5 = 4;
                    break;
                }
                c5 = 65535;
                break;
            case 118:
                if (str2.equals("v")) {
                    c5 = 5;
                    break;
                }
                c5 = 65535;
                break;
            case 3314158:
                if (str2.equals("lang")) {
                    c5 = 6;
                    break;
                }
                c5 = 65535;
                break;
            case 3511770:
                if (str2.equals("ruby")) {
                    c5 = 7;
                    break;
                }
                c5 = 65535;
                break;
            default:
                c5 = 65535;
                break;
        }
        switch (c5) {
            case 0:
            case AbstractC1557c.f15657f /* 5 */:
            case AbstractC1557c.f15655d /* 6 */:
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(1), i6, length, 33);
                break;
            case 2:
                for (String str3 : c1586e.f15807d) {
                    Map map = f15823c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i6, length, 33);
                    } else {
                        Map map2 = f15824d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i6, length, 33);
                        }
                    }
                }
                break;
            case 3:
                spannableStringBuilder.setSpan(new StyleSpan(2), i6, length, 33);
                break;
            case 4:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i6, length, 33);
                break;
            case 7:
                int c6 = c(list2, str, c1586e);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, C1585d.f15801c);
                int i8 = c1586e.f15805b;
                int i9 = 0;
                int i10 = 0;
                while (i9 < arrayList.size()) {
                    if ("rt".equals(((C1585d) arrayList.get(i9)).f15802a.f15804a)) {
                        C1585d c1585d = (C1585d) arrayList.get(i9);
                        int c7 = c(list2, str, c1585d.f15802a);
                        if (c7 == i7) {
                            c7 = c6 != i7 ? c6 : 1;
                        }
                        int i11 = c1585d.f15802a.f15805b - i10;
                        int i12 = c1585d.f15803b - i10;
                        CharSequence subSequence = spannableStringBuilder.subSequence(i11, i12);
                        spannableStringBuilder.delete(i11, i12);
                        spannableStringBuilder.setSpan(new w1.f(subSequence.toString(), c7), i8, i11, 33);
                        i10 = subSequence.length() + i10;
                        i8 = i11;
                    }
                    i9++;
                    i7 = -1;
                }
                break;
            default:
                return;
        }
        ArrayList b5 = b(list2, str, c1586e);
        for (int i13 = 0; i13 < b5.size(); i13++) {
            C1583b c1583b = ((C1587f) b5.get(i13)).f15809o;
            if (c1583b != null) {
                int i14 = c1583b.f15792l;
                if (i14 == -1 && c1583b.f15793m == -1) {
                    i5 = -1;
                } else {
                    i5 = (c1583b.f15793m == 1 ? (char) 2 : (char) 0) | (i14 == 1 ? (char) 1 : (char) 0);
                }
                if (i5 != -1) {
                    int i15 = c1583b.f15792l;
                    l.o(spannableStringBuilder, new StyleSpan((i15 == -1 && c1583b.f15793m == -1) ? -1 : (i15 == 1 ? 1 : 0) | (c1583b.f15793m == 1 ? 2 : 0)), i6, length);
                }
                if (c1583b.f15790j == 1) {
                    spannableStringBuilder.setSpan(new StrikethroughSpan(), i6, length, 33);
                }
                if (c1583b.f15791k == 1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i6, length, 33);
                }
                if (c1583b.f15787g) {
                    if (!c1583b.f15787g) {
                        throw new IllegalStateException("Font color not defined");
                    }
                    l.o(spannableStringBuilder, new ForegroundColorSpan(c1583b.f15786f), i6, length);
                }
                if (c1583b.f15789i) {
                    if (!c1583b.f15789i) {
                        throw new IllegalStateException("Background color not defined.");
                    }
                    l.o(spannableStringBuilder, new BackgroundColorSpan(c1583b.f15788h), i6, length);
                }
                if (c1583b.f15785e != null) {
                    l.o(spannableStringBuilder, new TypefaceSpan(c1583b.f15785e), i6, length);
                }
                int i16 = c1583b.f15794n;
                if (i16 == 1) {
                    l.o(spannableStringBuilder, new AbsoluteSizeSpan((int) c1583b.f15795o, true), i6, length);
                } else if (i16 == 2) {
                    l.o(spannableStringBuilder, new RelativeSizeSpan(c1583b.f15795o), i6, length);
                } else if (i16 == 3) {
                    l.o(spannableStringBuilder, new RelativeSizeSpan(c1583b.f15795o / 100.0f), i6, length);
                }
                if (c1583b.f15797q) {
                    spannableStringBuilder.setSpan(new Object(), i6, length, 33);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList b(List list, String str, C1586e c1586e) {
        int i5;
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            C1583b c1583b = (C1583b) list.get(i6);
            String str2 = c1586e.f15804a;
            if (c1583b.f15781a.isEmpty() && c1583b.f15782b.isEmpty() && c1583b.f15783c.isEmpty() && c1583b.f15784d.isEmpty()) {
                i5 = TextUtils.isEmpty(str2);
            } else {
                int a5 = C1583b.a(C1583b.a(C1583b.a(0, 1073741824, c1583b.f15781a, str), 2, c1583b.f15782b, str2), 4, c1583b.f15784d, c1586e.f15806c);
                if (a5 != -1) {
                    if (c1586e.f15807d.containsAll(c1583b.f15783c)) {
                        i5 = a5 + (c1583b.f15783c.size() * 4);
                    }
                }
                i5 = 0;
            }
            if (i5 > 0) {
                arrayList.add(new C1587f(i5, c1583b));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static int c(List list, String str, C1586e c1586e) {
        ArrayList b5 = b(list, str, c1586e);
        for (int i5 = 0; i5 < b5.size(); i5++) {
            int i6 = ((C1587f) b5.get(i5)).f15809o.f15796p;
            if (i6 != -1) {
                return i6;
            }
        }
        return -1;
    }

    public static C1584c d(String str, Matcher matcher, r rVar, ArrayList arrayList) {
        C1588g c1588g = new C1588g();
        try {
            String group = matcher.group(1);
            group.getClass();
            c1588g.f15810a = AbstractC1590i.b(group);
            String group2 = matcher.group(2);
            group2.getClass();
            c1588g.f15811b = AbstractC1590i.b(group2);
            String group3 = matcher.group(3);
            group3.getClass();
            e(group3, c1588g);
            StringBuilder sb = new StringBuilder();
            rVar.getClass();
            String h5 = rVar.h(AbstractC0545d.f8670c);
            while (!TextUtils.isEmpty(h5)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(h5.trim());
                h5 = rVar.h(AbstractC0545d.f8670c);
            }
            c1588g.f15812c = f(str, arrayList, sb.toString());
            return new C1584c(c1588g.a().a(), c1588g.f15810a, c1588g.f15811b);
        } catch (NumberFormatException unused) {
            x1.c.x("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    public static void e(String str, C1588g c1588g) {
        char c5;
        int i5;
        char c6;
        int i6;
        int i7;
        Matcher matcher = f15822b.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            group.getClass();
            String group2 = matcher.group(2);
            group2.getClass();
            try {
                if ("line".equals(group)) {
                    g(group2, c1588g);
                } else if ("align".equals(group)) {
                    switch (group2.hashCode()) {
                        case -1364013995:
                            if (group2.equals("center")) {
                                c5 = 0;
                                break;
                            }
                            break;
                        case -1074341483:
                            if (group2.equals("middle")) {
                                c5 = 1;
                                break;
                            }
                            break;
                        case 100571:
                            if (group2.equals("end")) {
                                c5 = 2;
                                break;
                            }
                            break;
                        case 3317767:
                            if (group2.equals("left")) {
                                c5 = 3;
                                break;
                            }
                            break;
                        case 108511772:
                            if (group2.equals("right")) {
                                c5 = 4;
                                break;
                            }
                            break;
                        case 109757538:
                            if (group2.equals("start")) {
                                c5 = 5;
                                break;
                            }
                            break;
                    }
                    c5 = 65535;
                    switch (c5) {
                        case 0:
                        case 1:
                            break;
                        case 2:
                            i5 = 3;
                            break;
                        case 3:
                            i5 = 4;
                            break;
                        case 4:
                            i5 = 5;
                            break;
                        case AbstractC1557c.f15657f /* 5 */:
                            i5 = 1;
                            break;
                        default:
                            x1.c.x("WebvttCueParser", "Invalid alignment value: ".concat(group2));
                            break;
                    }
                    i5 = 2;
                    c1588g.f15813d = i5;
                } else if ("position".equals(group)) {
                    int indexOf = group2.indexOf(44);
                    if (indexOf != -1) {
                        String substring = group2.substring(indexOf + 1);
                        substring.getClass();
                        switch (substring.hashCode()) {
                            case -1842484672:
                                if (substring.equals("line-left")) {
                                    c6 = 0;
                                    break;
                                }
                                break;
                            case -1364013995:
                                if (substring.equals("center")) {
                                    c6 = 1;
                                    break;
                                }
                                break;
                            case -1276788989:
                                if (substring.equals("line-right")) {
                                    c6 = 2;
                                    break;
                                }
                                break;
                            case -1074341483:
                                if (substring.equals("middle")) {
                                    c6 = 3;
                                    break;
                                }
                                break;
                            case 100571:
                                if (substring.equals("end")) {
                                    c6 = 4;
                                    break;
                                }
                                break;
                            case 109757538:
                                if (substring.equals("start")) {
                                    c6 = 5;
                                    break;
                                }
                                break;
                        }
                        c6 = 65535;
                        switch (c6) {
                            case 0:
                            case AbstractC1557c.f15657f /* 5 */:
                                i6 = 0;
                                break;
                            case 1:
                            case 3:
                                i6 = 1;
                                break;
                            case 2:
                            case 4:
                                i6 = 2;
                                break;
                            default:
                                x1.c.x("WebvttCueParser", "Invalid anchor value: ".concat(substring));
                                i6 = Integer.MIN_VALUE;
                                break;
                        }
                        c1588g.f15818i = i6;
                        group2 = group2.substring(0, indexOf);
                    }
                    c1588g.f15817h = AbstractC1590i.a(group2);
                } else if ("size".equals(group)) {
                    c1588g.f15819j = AbstractC1590i.a(group2);
                } else if ("vertical".equals(group)) {
                    if (group2.equals("lr")) {
                        i7 = 2;
                    } else if (group2.equals("rl")) {
                        i7 = 1;
                    } else {
                        x1.c.x("WebvttCueParser", "Invalid 'vertical' value: ".concat(group2));
                        i7 = Integer.MIN_VALUE;
                    }
                    c1588g.f15820k = i7;
                } else {
                    x1.c.x("WebvttCueParser", "Unknown cue setting " + group + ":" + group2);
                }
            } catch (NumberFormatException unused) {
                x1.c.x("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x00fb. Please report as an issue. */
    public static SpannedString f(String str, List list, String str2) {
        int i5;
        int i6;
        char c5;
        int i7;
        char c6;
        int i8 = -1;
        int i9 = 2;
        int i10 = 1;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (true) {
            String str3 = "";
            if (i11 >= str2.length()) {
                while (!arrayDeque.isEmpty()) {
                    a(str, (C1586e) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
                }
                a(str, new C1586e("", 0, "", Collections.emptySet()), Collections.emptyList(), spannableStringBuilder, list);
                return SpannedString.valueOf(spannableStringBuilder);
            }
            char charAt = str2.charAt(i11);
            if (charAt != '&') {
                if (charAt != '<') {
                    spannableStringBuilder.append(charAt);
                    i11 += i10;
                } else {
                    int i12 = i11 + 1;
                    if (i12 >= str2.length()) {
                        i11 = i12;
                    } else {
                        int i13 = str2.charAt(i12) == '/' ? i10 : 0;
                        int indexOf = str2.indexOf(62, i12);
                        int length = indexOf == i8 ? str2.length() : indexOf + i10;
                        int i14 = length - 2;
                        int i15 = str2.charAt(i14) == '/' ? i10 : 0;
                        int i16 = i11 + (i13 != 0 ? i9 : i10);
                        if (i15 == 0) {
                            i14 = length - 1;
                        }
                        String substring = str2.substring(i16, i14);
                        if (!substring.trim().isEmpty()) {
                            String trim = substring.trim();
                            x1.c.d(trim.isEmpty() ^ i10);
                            int i17 = y.f16720a;
                            String str4 = trim.split("[ \\.]", i9)[0];
                            str4.getClass();
                            switch (str4.hashCode()) {
                                case 98:
                                    if (str4.equals("b")) {
                                        i7 = 0;
                                        break;
                                    }
                                    break;
                                case 99:
                                    if (str4.equals("c")) {
                                        i7 = i10;
                                        break;
                                    }
                                    break;
                                case 105:
                                    if (str4.equals("i")) {
                                        i7 = i9;
                                        break;
                                    }
                                    break;
                                case 117:
                                    if (str4.equals("u")) {
                                        i7 = 3;
                                        break;
                                    }
                                    break;
                                case 118:
                                    if (str4.equals("v")) {
                                        i7 = 4;
                                        break;
                                    }
                                    break;
                                case 3650:
                                    if (str4.equals("rt")) {
                                        i7 = 5;
                                        break;
                                    }
                                    break;
                                case 3314158:
                                    if (str4.equals("lang")) {
                                        i7 = 6;
                                        break;
                                    }
                                    break;
                                case 3511770:
                                    if (str4.equals("ruby")) {
                                        i7 = 7;
                                        break;
                                    }
                                    break;
                            }
                            i7 = -1;
                            switch (i7) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case AbstractC1557c.f15657f /* 5 */:
                                case AbstractC1557c.f15655d /* 6 */:
                                case 7:
                                    if (i13 == 0) {
                                        if (i15 == 0) {
                                            int length2 = spannableStringBuilder.length();
                                            String trim2 = substring.trim();
                                            x1.c.d(trim2.isEmpty() ^ i10);
                                            int indexOf2 = trim2.indexOf(" ");
                                            if (indexOf2 == -1) {
                                                c6 = 0;
                                            } else {
                                                str3 = trim2.substring(indexOf2).trim();
                                                c6 = 0;
                                                trim2 = trim2.substring(0, indexOf2);
                                            }
                                            String[] split = trim2.split("\\.", -1);
                                            String str5 = split[c6];
                                            HashSet hashSet = new HashSet();
                                            for (int i18 = i10; i18 < split.length; i18 += i10) {
                                                hashSet.add(split[i18]);
                                            }
                                            arrayDeque.push(new C1586e(str5, length2, str3, hashSet));
                                        }
                                        i11 = length;
                                        i6 = i10;
                                        i5 = -1;
                                        break;
                                    }
                                    while (!arrayDeque.isEmpty()) {
                                        C1586e c1586e = (C1586e) arrayDeque.pop();
                                        a(str, c1586e, arrayList, spannableStringBuilder, list);
                                        if (arrayDeque.isEmpty()) {
                                            arrayList.clear();
                                        } else {
                                            arrayList.add(new C1585d(c1586e, spannableStringBuilder.length()));
                                        }
                                        if (c1586e.f15804a.equals(str4)) {
                                            i11 = length;
                                            i6 = i10;
                                            i5 = -1;
                                        }
                                    }
                                    i11 = length;
                                    i6 = i10;
                                    i5 = -1;
                            }
                        }
                        i11 = length;
                        i8 = -1;
                    }
                }
                i6 = i10;
                i5 = i8;
            } else {
                i11 += i10;
                int indexOf3 = str2.indexOf(59, i11);
                int indexOf4 = str2.indexOf(32, i11);
                i5 = -1;
                if (indexOf3 == -1) {
                    indexOf3 = indexOf4;
                } else if (indexOf4 != -1) {
                    indexOf3 = Math.min(indexOf3, indexOf4);
                }
                if (indexOf3 != -1) {
                    String substring2 = str2.substring(i11, indexOf3);
                    substring2.getClass();
                    switch (substring2.hashCode()) {
                        case 3309:
                            if (substring2.equals("gt")) {
                                c5 = 0;
                                break;
                            }
                            break;
                        case 3464:
                            if (substring2.equals("lt")) {
                                c5 = 1;
                                break;
                            }
                            break;
                        case 96708:
                            if (substring2.equals("amp")) {
                                c5 = 2;
                                break;
                            }
                            break;
                        case 3374865:
                            if (substring2.equals("nbsp")) {
                                c5 = 3;
                                break;
                            }
                            break;
                    }
                    c5 = 65535;
                    switch (c5) {
                        case 0:
                            spannableStringBuilder.append('>');
                            break;
                        case 1:
                            spannableStringBuilder.append('<');
                            break;
                        case 2:
                            spannableStringBuilder.append('&');
                            break;
                        case 3:
                            spannableStringBuilder.append(' ');
                            break;
                        default:
                            x1.c.x("WebvttCueParser", "ignoring unsupported entity: '&" + substring2 + ";'");
                            break;
                    }
                    if (indexOf3 == indexOf4) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i6 = 1;
                    i11 = indexOf3 + 1;
                } else {
                    i6 = 1;
                    spannableStringBuilder.append(charAt);
                }
            }
            i8 = i5;
            i9 = 2;
            i10 = i6;
        }
    }

    public static void g(String str, C1588g c1588g) {
        int i5 = 2;
        int indexOf = str.indexOf(44);
        char c5 = 65535;
        if (indexOf != -1) {
            String substring = str.substring(indexOf + 1);
            substring.getClass();
            switch (substring.hashCode()) {
                case -1364013995:
                    if (substring.equals("center")) {
                        c5 = 0;
                        break;
                    }
                    break;
                case -1074341483:
                    if (substring.equals("middle")) {
                        c5 = 1;
                        break;
                    }
                    break;
                case 100571:
                    if (substring.equals("end")) {
                        c5 = 2;
                        break;
                    }
                    break;
                case 109757538:
                    if (substring.equals("start")) {
                        c5 = 3;
                        break;
                    }
                    break;
            }
            switch (c5) {
                case 0:
                case 1:
                    i5 = 1;
                    break;
                case 2:
                    break;
                case 3:
                    i5 = 0;
                    break;
                default:
                    x1.c.x("WebvttCueParser", "Invalid anchor value: ".concat(substring));
                    i5 = Integer.MIN_VALUE;
                    break;
            }
            c1588g.f15816g = i5;
            str = str.substring(0, indexOf);
        }
        if (str.endsWith("%")) {
            c1588g.f15814e = AbstractC1590i.a(str);
            c1588g.f15815f = 0;
        } else {
            c1588g.f15814e = Integer.parseInt(str);
            c1588g.f15815f = 1;
        }
    }
}
