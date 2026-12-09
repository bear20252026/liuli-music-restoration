package t2;

import B1.s;
import C.T0;
import H0.p;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n2.C1151f;
import n2.InterfaceC1149d;
import n2.l;
import n2.m;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import v.AbstractC1557c;
import x1.y;

/* renamed from: t2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1506e implements m {

    /* renamed from: o, reason: collision with root package name */
    public static final Pattern f14826o = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: p, reason: collision with root package name */
    public static final Pattern f14827p = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: q, reason: collision with root package name */
    public static final Pattern f14828q = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: r, reason: collision with root package name */
    public static final Pattern f14829r = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: s, reason: collision with root package name */
    public static final Pattern f14830s = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f14831t = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* renamed from: u, reason: collision with root package name */
    public static final Pattern f14832u = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: v, reason: collision with root package name */
    public static final C1505d f14833v = new C1505d(30.0f, 1, 1);

    /* renamed from: n, reason: collision with root package name */
    public final XmlPullParserFactory f14834n;

    public C1506e() {
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.f14834n = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e5) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e5);
        }
    }

    public static C1508g b(C1508g c1508g) {
        return c1508g == null ? new C1508g() : c1508g;
    }

    public static boolean c(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static int d(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = f14832u.matcher(attributeValue);
        if (!matcher.matches()) {
            x1.c.x("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
        boolean z4 = true;
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            int parseInt2 = Integer.parseInt(group2);
            if (parseInt == 0 || parseInt2 == 0) {
                z4 = false;
            }
            x1.c.c("Invalid cell resolution " + parseInt + " " + parseInt2, z4);
            return parseInt2;
        } catch (NumberFormatException unused) {
            x1.c.x("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    public static void e(String str, C1508g c1508g) {
        Matcher matcher;
        char c5 = 65535;
        int i5 = y.f16720a;
        String[] split = str.split("\\s+", -1);
        int length = split.length;
        Pattern pattern = f14828q;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (split.length != 2) {
                throw new Exception("Invalid number of entries for fontSize: " + split.length + ".");
            }
            matcher = pattern.matcher(split[1]);
            x1.c.x("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new Exception(s.i("Invalid expression for fontSize: '", str, "'."));
        }
        String group = matcher.group(3);
        group.getClass();
        switch (group.hashCode()) {
            case 37:
                if (group.equals("%")) {
                    c5 = 0;
                    break;
                }
                break;
            case 3240:
                if (group.equals("em")) {
                    c5 = 1;
                    break;
                }
                break;
            case 3592:
                if (group.equals("px")) {
                    c5 = 2;
                    break;
                }
                break;
        }
        switch (c5) {
            case 0:
                c1508g.f14854j = 3;
                break;
            case 1:
                c1508g.f14854j = 2;
                break;
            case 2:
                c1508g.f14854j = 1;
                break;
            default:
                throw new Exception(s.i("Invalid unit for fontSize: '", group, "'."));
        }
        String group2 = matcher.group(1);
        group2.getClass();
        c1508g.f14855k = Float.parseFloat(group2);
    }

    public static C1505d f(XmlPullParser xmlPullParser) {
        float f5;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i5 = y.f16720a;
            x1.c.c("frameRateMultiplier doesn't have 2 parts", attributeValue2.split(" ", -1).length == 2);
            f5 = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f5 = 1.0f;
        }
        C1505d c1505d = f14833v;
        int i6 = c1505d.f14824b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i6 = Integer.parseInt(attributeValue3);
        }
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        return new C1505d(parseInt * f5, i6, attributeValue4 != null ? Integer.parseInt(attributeValue4) : c1505d.f14825c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x021f, code lost:
    
        if (x1.c.t(r20, "metadata") != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0221, code lost:
    
        r20.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x022a, code lost:
    
        if (x1.c.t(r20, "image") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x022c, code lost:
    
        r7 = x1.c.q(r20, "id");
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0230, code lost:
    
        if (r7 == null) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0232, code lost:
    
        r25.put(r7, r20.nextText());
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0242, code lost:
    
        if (x1.c.s(r20, "metadata") == false) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x024d A[LOOP:0: B:2:0x000a->B:21:0x024d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x024c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void g(org.xmlpull.v1.XmlPullParser r20, java.util.HashMap r21, int r22, C.T0 r23, java.util.HashMap r24, java.util.HashMap r25) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t2.C1506e.g(org.xmlpull.v1.XmlPullParser, java.util.HashMap, int, C.T0, java.util.HashMap, java.util.HashMap):void");
    }

    public static C1504c i(XmlPullParser xmlPullParser, C1504c c1504c, HashMap hashMap, C1505d c1505d) {
        long j5;
        long j6;
        char c5;
        String[] split;
        int attributeCount = xmlPullParser.getAttributeCount();
        C1508g j7 = j(xmlPullParser, null);
        String[] strArr = null;
        String str = null;
        String str2 = "";
        long j8 = -9223372036854775807L;
        long j9 = -9223372036854775807L;
        long j10 = -9223372036854775807L;
        for (int i5 = 0; i5 < attributeCount; i5++) {
            String attributeName = xmlPullParser.getAttributeName(i5);
            String attributeValue = xmlPullParser.getAttributeValue(i5);
            attributeName.getClass();
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals("region")) {
                        c5 = 0;
                        break;
                    }
                    break;
                case 99841:
                    if (attributeName.equals("dur")) {
                        c5 = 1;
                        break;
                    }
                    break;
                case 100571:
                    if (attributeName.equals("end")) {
                        c5 = 2;
                        break;
                    }
                    break;
                case 93616297:
                    if (attributeName.equals("begin")) {
                        c5 = 3;
                        break;
                    }
                    break;
                case 109780401:
                    if (attributeName.equals("style")) {
                        c5 = 4;
                        break;
                    }
                    break;
                case 1292595405:
                    if (attributeName.equals("backgroundImage")) {
                        c5 = 5;
                        break;
                    }
                    break;
            }
            c5 = 65535;
            switch (c5) {
                case 0:
                    if (!hashMap.containsKey(attributeValue)) {
                        break;
                    } else {
                        str2 = attributeValue;
                        continue;
                    }
                case 1:
                    j10 = l(attributeValue, c1505d);
                    break;
                case 2:
                    j9 = l(attributeValue, c1505d);
                    break;
                case 3:
                    j8 = l(attributeValue, c1505d);
                    break;
                case 4:
                    String trim = attributeValue.trim();
                    if (trim.isEmpty()) {
                        split = new String[0];
                    } else {
                        int i6 = y.f16720a;
                        split = trim.split("\\s+", -1);
                    }
                    if (split.length > 0) {
                        strArr = split;
                        break;
                    }
                    break;
                case AbstractC1557c.f15657f /* 5 */:
                    if (attributeValue.startsWith("#")) {
                        str = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
        }
        if (c1504c != null) {
            long j11 = c1504c.f14813d;
            j5 = -9223372036854775807L;
            if (j11 != -9223372036854775807L) {
                if (j8 != -9223372036854775807L) {
                    j8 += j11;
                }
                if (j9 != -9223372036854775807L) {
                    j9 += j11;
                }
            }
        } else {
            j5 = -9223372036854775807L;
        }
        if (j9 == j5) {
            if (j10 != j5) {
                j6 = j8 + j10;
            } else if (c1504c != null) {
                long j12 = c1504c.f14814e;
                if (j12 != j5) {
                    j6 = j12;
                }
            }
            return new C1504c(xmlPullParser.getName(), null, j8, j6, j7, strArr, str2, str, c1504c);
        }
        j6 = j9;
        return new C1504c(xmlPullParser.getName(), null, j8, j6, j7, strArr, str2, str, c1504c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0140, code lost:
    
        r0.f14860p = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x051d, code lost:
    
        r0.f14859o = r16;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x00eb. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0258  */
    /* JADX WARN: Type inference failed for: r11v87, types: [t2.b] */
    /* JADX WARN: Type inference failed for: r12v51, types: [t2.b] */
    /* JADX WARN: Type inference failed for: r12v59, types: [t2.b] */
    /* JADX WARN: Type inference failed for: r1v50, types: [t2.b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static t2.C1508g j(org.xmlpull.v1.XmlPullParser r19, t2.C1508g r20) {
        /*
            Method dump skipped, instructions count: 1592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t2.C1506e.j(org.xmlpull.v1.XmlPullParser, t2.g):t2.g");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a9, code lost:
    
        if (r13.equals("ms") == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long l(java.lang.String r13, t2.C1505d r14) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t2.C1506e.l(java.lang.String, t2.d):long");
    }

    public static T0 n(XmlPullParser xmlPullParser) {
        String q5 = x1.c.q(xmlPullParser, "extent");
        if (q5 == null) {
            return null;
        }
        Matcher matcher = f14831t.matcher(q5);
        if (!matcher.matches()) {
            x1.c.x("TtmlParser", "Ignoring non-pixel tts extent: ".concat(q5));
            return null;
        }
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            return new T0(parseInt, Integer.parseInt(group2));
        } catch (NumberFormatException unused) {
            x1.c.x("TtmlParser", "Ignoring malformed tts extent: ".concat(q5));
            return null;
        }
    }

    @Override // n2.m
    public final InterfaceC1149d h(byte[] bArr, int i5, int i6) {
        C1505d c1505d;
        try {
            XmlPullParser newPullParser = this.f14834n.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new C1507f("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            T0 t02 = null;
            newPullParser.setInput(new ByteArrayInputStream(bArr, i5, i6), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            C1505d c1505d2 = f14833v;
            int i7 = 15;
            p pVar = null;
            int i8 = 0;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                C1504c c1504c = (C1504c) arrayDeque.peek();
                if (i8 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            c1505d2 = f(newPullParser);
                            i7 = d(newPullParser);
                            t02 = n(newPullParser);
                        }
                        T0 t03 = t02;
                        C1505d c1505d3 = c1505d2;
                        int i9 = i7;
                        if (c(name)) {
                            if ("head".equals(name)) {
                                c1505d = c1505d3;
                                g(newPullParser, hashMap, i9, t03, hashMap2, hashMap3);
                            } else {
                                c1505d = c1505d3;
                                try {
                                    C1504c i10 = i(newPullParser, c1504c, hashMap2, c1505d);
                                    arrayDeque.push(i10);
                                    if (c1504c != null) {
                                        if (c1504c.f14822m == null) {
                                            c1504c.f14822m = new ArrayList();
                                        }
                                        c1504c.f14822m.add(i10);
                                    }
                                } catch (C1151f e5) {
                                    x1.c.y("TtmlParser", "Suppressing parser error", e5);
                                    i8++;
                                }
                            }
                            c1505d2 = c1505d;
                        } else {
                            x1.c.r("TtmlParser", "Ignoring unsupported tag: " + newPullParser.getName());
                            i8++;
                            c1505d2 = c1505d3;
                        }
                        t02 = t03;
                        i7 = i9;
                    } else if (eventType == 4) {
                        c1504c.getClass();
                        C1504c a5 = C1504c.a(newPullParser.getText());
                        if (c1504c.f14822m == null) {
                            c1504c.f14822m = new ArrayList();
                        }
                        c1504c.f14822m.add(a5);
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals("tt")) {
                            C1504c c1504c2 = (C1504c) arrayDeque.peek();
                            c1504c2.getClass();
                            pVar = new p(c1504c2, hashMap, hashMap2, hashMap3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i8++;
                } else if (eventType == 3) {
                    i8--;
                }
                newPullParser.next();
            }
            pVar.getClass();
            return pVar;
        } catch (IOException e6) {
            throw new IllegalStateException("Unexpected error when reading input.", e6);
        } catch (XmlPullParserException e7) {
            throw new IllegalStateException("Unable to decode source", e7);
        }
    }

    @Override // n2.m
    public final void k(byte[] bArr, int i5, int i6, l lVar, x1.e eVar) {
        e3.f.F(h(bArr, i5, i6), lVar, eVar);
    }

    @Override // n2.m
    public final int m() {
        return 1;
    }
}
