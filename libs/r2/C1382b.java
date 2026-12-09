package r2;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import b3.AbstractC0545d;
import f1.AbstractC0703a;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n2.C1146a;
import n2.l;
import n2.m;
import v.AbstractC1557c;
import w1.C1658b;
import x1.r;
import x1.y;

/* renamed from: r2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1382b implements m {

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f14074t = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* renamed from: n, reason: collision with root package name */
    public final boolean f14075n;

    /* renamed from: o, reason: collision with root package name */
    public final C1381a f14076o;

    /* renamed from: q, reason: collision with root package name */
    public LinkedHashMap f14078q;

    /* renamed from: r, reason: collision with root package name */
    public float f14079r = -3.4028235E38f;

    /* renamed from: s, reason: collision with root package name */
    public float f14080s = -3.4028235E38f;

    /* renamed from: p, reason: collision with root package name */
    public final r f14077p = new r();

    public C1382b(List list) {
        if (list == null || list.isEmpty()) {
            this.f14075n = false;
            this.f14076o = null;
            return;
        }
        this.f14075n = true;
        String m2 = y.m((byte[]) list.get(0));
        x1.c.d(m2.startsWith("Format:"));
        C1381a a5 = C1381a.a(m2);
        a5.getClass();
        this.f14076o = a5;
        c(new r((byte[]) list.get(1)), AbstractC0545d.f8670c);
    }

    public static int b(long j5, ArrayList arrayList, ArrayList arrayList2) {
        int i5;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i5 = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j5) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j5) {
                i5 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i5, Long.valueOf(j5));
        arrayList2.add(i5, i5 == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i5 - 1)));
        return i5;
    }

    public static long d(String str) {
        Matcher matcher = f14074t.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String group = matcher.group(1);
        int i5 = y.f16720a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(group) * 3600000000L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x02aa, code lost:
    
        if (r4 != 3) goto L160;
     */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0035 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0019 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(x1.r r38, java.nio.charset.Charset r39) {
        /*
            Method dump skipped, instructions count: 848
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.C1382b.c(x1.r, java.nio.charset.Charset):void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:92:0x0226. Please report as an issue. */
    @Override // n2.m
    public final void k(byte[] bArr, int i5, int i6, l lVar, x1.e eVar) {
        Charset charset;
        C1381a c1381a;
        r rVar;
        int i7;
        float f5;
        int i8;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        int i9;
        PointF pointF;
        int i10;
        int i11;
        float f6;
        float f7;
        float f8;
        float f9;
        int i12;
        int i13;
        float f10;
        int i14;
        int i15;
        Integer num;
        int i16;
        int i17;
        C1382b c1382b = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        r rVar2 = c1382b.f14077p;
        rVar2.E(bArr, i5 + i6);
        rVar2.G(i5);
        Charset C4 = rVar2.C();
        if (C4 == null) {
            C4 = AbstractC0545d.f8670c;
        }
        boolean z4 = c1382b.f14075n;
        if (!z4) {
            c1382b.c(rVar2, C4);
        }
        C1381a c1381a2 = z4 ? c1382b.f14076o : null;
        while (true) {
            String h5 = rVar2.h(C4);
            if (h5 == null) {
                long j5 = lVar.f12745a;
                ArrayList arrayList3 = (j5 == -9223372036854775807L || !lVar.f12746b) ? null : new ArrayList();
                for (int i18 = 0; i18 < arrayList.size(); i18++) {
                    List list = (List) arrayList.get(i18);
                    if (!list.isEmpty() || i18 == 0) {
                        if (i18 == arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long longValue = ((Long) arrayList2.get(i18)).longValue();
                        long longValue2 = ((Long) arrayList2.get(i18 + 1)).longValue() - ((Long) arrayList2.get(i18)).longValue();
                        if (j5 == -9223372036854775807L || longValue >= j5) {
                            eVar.b(new C1146a(list, longValue, longValue2));
                        } else if (arrayList3 != null) {
                            arrayList3.add(new C1146a(list, longValue, longValue2));
                        }
                    }
                }
                if (arrayList3 != null) {
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        eVar.b((C1146a) it.next());
                    }
                    return;
                }
                return;
            }
            if (h5.startsWith("Format:")) {
                c1381a2 = C1381a.a(h5);
            } else {
                if (h5.startsWith("Dialogue:")) {
                    if (c1381a2 == null) {
                        x1.c.x("SsaParser", "Skipping dialogue line before complete format: ".concat(h5));
                    } else {
                        x1.c.d(h5.startsWith("Dialogue:"));
                        String substring = h5.substring(9);
                        int i19 = c1381a2.f14073e;
                        String[] split = substring.split(",", i19);
                        if (split.length != i19) {
                            x1.c.x("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(h5));
                        } else {
                            r rVar3 = rVar2;
                            long d5 = d(split[c1381a2.f14069a]);
                            if (d5 == -9223372036854775807L) {
                                x1.c.x("SsaParser", "Skipping invalid timing: ".concat(h5));
                            } else {
                                long d6 = d(split[c1381a2.f14070b]);
                                if (d6 == -9223372036854775807L) {
                                    x1.c.x("SsaParser", "Skipping invalid timing: ".concat(h5));
                                } else {
                                    LinkedHashMap linkedHashMap = c1382b.f14078q;
                                    charset = C4;
                                    e eVar2 = (linkedHashMap == null || (i17 = c1381a2.f14071c) == -1) ? null : (e) linkedHashMap.get(split[i17].trim());
                                    String str = split[c1381a2.f14072d];
                                    Matcher matcher = d.f14092a.matcher(str);
                                    int i20 = -1;
                                    PointF pointF2 = null;
                                    while (matcher.find()) {
                                        C1381a c1381a3 = c1381a2;
                                        String group = matcher.group(1);
                                        group.getClass();
                                        try {
                                            PointF a5 = d.a(group);
                                            if (a5 != null) {
                                                pointF2 = a5;
                                            }
                                        } catch (RuntimeException unused) {
                                        }
                                        try {
                                            Matcher matcher2 = d.f14095d.matcher(group);
                                            if (matcher2.find()) {
                                                String group2 = matcher2.group(1);
                                                group2.getClass();
                                                i16 = e.a(group2);
                                            } else {
                                                i16 = -1;
                                            }
                                            if (i16 != -1) {
                                                i20 = i16;
                                            }
                                        } catch (RuntimeException unused2) {
                                        }
                                        c1381a2 = c1381a3;
                                    }
                                    c1381a = c1381a2;
                                    String replace = d.f14092a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f11 = c1382b.f14079r;
                                    float f12 = c1382b.f14080s;
                                    SpannableString spannableString = new SpannableString(replace);
                                    if (eVar2 != null) {
                                        Integer num2 = eVar2.f14098c;
                                        if (num2 != null) {
                                            rVar = rVar3;
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        } else {
                                            rVar = rVar3;
                                        }
                                        if (eVar2.f14105j == 3 && (num = eVar2.f14099d) != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                        }
                                        float f13 = eVar2.f14100e;
                                        if (f13 == -3.4028235E38f || f12 == -3.4028235E38f) {
                                            f9 = -3.4028235E38f;
                                            i12 = Integer.MIN_VALUE;
                                        } else {
                                            f9 = f13 / f12;
                                            i12 = 1;
                                        }
                                        boolean z5 = eVar2.f14102g;
                                        boolean z6 = eVar2.f14101f;
                                        if (z6 && z5) {
                                            i13 = i12;
                                            f10 = f9;
                                            i14 = 0;
                                            i15 = 33;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            i13 = i12;
                                            f10 = f9;
                                            i14 = 0;
                                            i15 = 33;
                                            if (z6) {
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else if (z5) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        }
                                        if (eVar2.f14103h) {
                                            spannableString.setSpan(new UnderlineSpan(), i14, spannableString.length(), i15);
                                        }
                                        if (eVar2.f14104i) {
                                            spannableString.setSpan(new StrikethroughSpan(), i14, spannableString.length(), i15);
                                        }
                                        i7 = i20;
                                        f5 = f10;
                                        i8 = i13;
                                    } else {
                                        rVar = rVar3;
                                        i7 = i20;
                                        f5 = -3.4028235E38f;
                                        i8 = Integer.MIN_VALUE;
                                    }
                                    int i21 = -1;
                                    if (i7 != -1) {
                                        i21 = i7;
                                    } else if (eVar2 != null) {
                                        i21 = eVar2.f14097b;
                                    }
                                    switch (i21) {
                                        case 0:
                                        default:
                                            AbstractC0703a.q("Unknown alignment: ", i21, "SsaParser");
                                        case -1:
                                            alignment2 = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            alignment2 = alignment;
                                            break;
                                        case 2:
                                        case AbstractC1557c.f15657f /* 5 */:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            alignment2 = alignment;
                                            break;
                                        case 3:
                                        case AbstractC1557c.f15655d /* 6 */:
                                        case AbstractC1557c.f15654c /* 9 */:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            alignment2 = alignment;
                                            break;
                                    }
                                    int i22 = Integer.MIN_VALUE;
                                    switch (i21) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            AbstractC0703a.q("Unknown alignment: ", i21, "SsaParser");
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i9 = 0;
                                            break;
                                        case 2:
                                        case AbstractC1557c.f15657f /* 5 */:
                                        case 8:
                                            i9 = 1;
                                            break;
                                        case 3:
                                        case AbstractC1557c.f15655d /* 6 */:
                                        case AbstractC1557c.f15654c /* 9 */:
                                            i9 = 2;
                                            break;
                                    }
                                    i9 = Integer.MIN_VALUE;
                                    switch (i21) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            AbstractC0703a.q("Unknown alignment: ", i21, "SsaParser");
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            pointF = pointF2;
                                            i22 = 2;
                                            break;
                                        case 4:
                                        case AbstractC1557c.f15657f /* 5 */:
                                        case AbstractC1557c.f15655d /* 6 */:
                                            pointF = pointF2;
                                            i22 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case AbstractC1557c.f15654c /* 9 */:
                                            pointF = pointF2;
                                            i22 = 0;
                                            break;
                                    }
                                    pointF = pointF2;
                                    if (pointF == null || f12 == -3.4028235E38f || f11 == -3.4028235E38f) {
                                        float f14 = 0.95f;
                                        if (i9 != 0) {
                                            i10 = 1;
                                            if (i9 != 1) {
                                                i11 = 2;
                                                f6 = i9 != 2 ? -3.4028235E38f : 0.95f;
                                            } else {
                                                i11 = 2;
                                                f6 = 0.5f;
                                            }
                                        } else {
                                            i10 = 1;
                                            i11 = 2;
                                            f6 = 0.05f;
                                        }
                                        if (i22 == 0) {
                                            f14 = 0.05f;
                                        } else if (i22 == i10) {
                                            f14 = 0.5f;
                                        } else if (i22 != i11) {
                                            f14 = -3.4028235E38f;
                                        }
                                        f7 = f14;
                                        f8 = f6;
                                    } else {
                                        float f15 = pointF.x / f11;
                                        f7 = pointF.y / f12;
                                        f8 = f15;
                                    }
                                    C1658b c1658b = new C1658b(spannableString, alignment2, null, null, f7, 0, i22, f8, i9, i8, f5, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
                                    int b5 = b(d6, arrayList2, arrayList);
                                    for (int b6 = b(d5, arrayList2, arrayList); b6 < b5; b6++) {
                                        ((List) arrayList.get(b6)).add(c1658b);
                                    }
                                    c1382b = this;
                                    C4 = charset;
                                    c1381a2 = c1381a;
                                    rVar2 = rVar;
                                }
                            }
                            charset = C4;
                            c1381a = c1381a2;
                            rVar = rVar3;
                            c1382b = this;
                            C4 = charset;
                            c1381a2 = c1381a;
                            rVar2 = rVar;
                        }
                    }
                }
                charset = C4;
                c1381a = c1381a2;
                rVar = rVar2;
                c1382b = this;
                C4 = charset;
                c1381a2 = c1381a;
                rVar2 = rVar;
            }
        }
    }

    @Override // n2.m
    public final int m() {
        return 1;
    }
}
