package H0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import n2.InterfaceC1149d;
import p3.AbstractC1291E;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import p3.C1314v;
import t2.C1502a;
import t2.C1504c;
import t2.C1507f;
import w1.C1657a;
import w1.C1658b;

/* loaded from: classes.dex */
public final class p implements s, InterfaceC1149d {

    /* renamed from: n, reason: collision with root package name */
    public final Object f2906n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f2907o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f2908p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f2909q;

    /* renamed from: r, reason: collision with root package name */
    public Object f2910r;

    public p(Layout layout) {
        this.f2907o = layout;
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        do {
            int r02 = K3.o.r0(((Layout) this.f2907o).getText(), '\n', i5, false, 4);
            i5 = r02 < 0 ? ((Layout) this.f2907o).getText().length() : r02 + 1;
            arrayList.add(Integer.valueOf(i5));
        } while (i5 < ((Layout) this.f2907o).getText().length());
        this.f2906n = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i6 = 0; i6 < size; i6++) {
            arrayList2.add(null);
        }
        this.f2908p = arrayList2;
        this.f2909q = new boolean[((ArrayList) this.f2906n).size()];
        ((ArrayList) this.f2906n).size();
    }

    @Override // H0.s
    public float a() {
        return ((Number) ((o3.g) this.f2909q).getValue()).floatValue();
    }

    @Override // H0.s
    public boolean b() {
        ArrayList arrayList = (ArrayList) this.f2906n;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (((r) arrayList.get(i5)).f2918a.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // H0.s
    public float c() {
        return ((Number) ((o3.g) this.f2910r).getValue()).floatValue();
    }

    public void d(P2.f fVar, Class cls) {
        ((ArrayList) this.f2909q).add(new o3.j(fVar, cls));
    }

    public void e(S2.a aVar, Class cls) {
        ((ArrayList) this.f2907o).add(new o3.j(aVar, cls));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0076, code lost:
    
        if (r1.getRunCount() == 1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.text.Bidi f(int r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.f2909q
            boolean[] r0 = (boolean[]) r0
            boolean r1 = r0[r15]
            java.lang.Object r2 = r14.f2908p
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r1 == 0) goto L13
            java.lang.Object r15 = r2.get(r15)
            java.text.Bidi r15 = (java.text.Bidi) r15
            return r15
        L13:
            java.lang.Object r1 = r14.f2906n
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r3 = 0
            if (r15 != 0) goto L1c
            r4 = r3
            goto L28
        L1c:
            int r4 = r15 + (-1)
            java.lang.Object r4 = r1.get(r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
        L28:
            java.lang.Object r1 = r1.get(r15)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r10 = r1 - r4
            java.lang.Object r5 = r14.f2910r
            char[] r5 = (char[]) r5
            if (r5 == 0) goto L40
            int r6 = r5.length
            if (r6 >= r10) goto L3e
            goto L40
        L3e:
            r12 = r5
            goto L43
        L40:
            char[] r5 = new char[r10]
            goto L3e
        L43:
            java.lang.Object r5 = r14.f2907o
            android.text.Layout r5 = (android.text.Layout) r5
            java.lang.CharSequence r6 = r5.getText()
            android.text.TextUtils.getChars(r6, r4, r1, r12, r3)
            boolean r1 = java.text.Bidi.requiresBidi(r12, r3, r10)
            r4 = 1
            r13 = 0
            if (r1 == 0) goto L78
            int r1 = r14.k(r15)
            int r1 = r5.getLineForOffset(r1)
            int r1 = r5.getParagraphDirection(r1)
            r5 = -1
            if (r1 != r5) goto L67
            r11 = r4
            goto L68
        L67:
            r11 = r3
        L68:
            java.text.Bidi r1 = new java.text.Bidi
            r9 = 0
            r7 = 0
            r8 = 0
            r5 = r1
            r6 = r12
            r5.<init>(r6, r7, r8, r9, r10, r11)
            int r3 = r1.getRunCount()
            if (r3 != r4) goto L79
        L78:
            r1 = r13
        L79:
            r2.set(r15, r1)
            r0[r15] = r4
            if (r1 == 0) goto L89
            java.lang.Object r15 = r14.f2910r
            char[] r15 = (char[]) r15
            if (r12 != r15) goto L88
            r12 = r13
            goto L89
        L88:
            r12 = r15
        L89:
            r14.f2910r = r12
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.p.f(int):java.text.Bidi");
    }

    public float g(int i5, boolean z4) {
        Layout layout = (Layout) this.f2907o;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i5));
        if (i5 > lineEnd) {
            i5 = lineEnd;
        }
        return z4 ? layout.getPrimaryHorizontal(i5) : layout.getSecondaryHorizontal(i5);
    }

    @Override // n2.InterfaceC1149d
    public int h(long j5) {
        long[] jArr = (long[]) this.f2908p;
        int b5 = x1.y.b(jArr, j5, false);
        if (b5 < jArr.length) {
            return b5;
        }
        return -1;
    }

    public float i(int i5, boolean z4, boolean z5) {
        int i6;
        int i7;
        int i8 = i5;
        if (!z5) {
            return g(i5, z4);
        }
        Layout layout = (Layout) this.f2907o;
        int c5 = I0.u.c(layout, i8, z5);
        int lineStart = layout.getLineStart(c5);
        int lineEnd = layout.getLineEnd(c5);
        if (i8 != lineStart && i8 != lineEnd) {
            return g(i5, z4);
        }
        if (i8 == 0 || i8 == layout.getText().length()) {
            return g(i5, z4);
        }
        int j5 = j(i8, z5);
        boolean z6 = layout.getParagraphDirection(layout.getLineForOffset(k(j5))) == -1;
        int l5 = l(lineEnd, lineStart);
        int k5 = k(j5);
        int i9 = lineStart - k5;
        int i10 = l5 - k5;
        Bidi f5 = f(j5);
        Bidi createLineBidi = f5 != null ? f5.createLineBidi(i9, i10) : null;
        if (createLineBidi == null || createLineBidi.getRunCount() == 1) {
            boolean isRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z4 || z6 == isRtlCharAt) {
                z6 = !z6;
            }
            return i8 == lineStart ? z6 : !z6 ? layout.getLineLeft(c5) : layout.getLineRight(c5);
        }
        int runCount = createLineBidi.getRunCount();
        I0.m[] mVarArr = new I0.m[runCount];
        for (int i11 = 0; i11 < runCount; i11++) {
            mVarArr[i11] = new I0.m(createLineBidi.getRunStart(i11) + lineStart, createLineBidi.getRunLimit(i11) + lineStart, createLineBidi.getRunLevel(i11) % 2 == 1);
        }
        int runCount2 = createLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i12 = 0; i12 < runCount2; i12++) {
            bArr[i12] = (byte) createLineBidi.getRunLevel(i12);
        }
        Bidi.reorderVisually(bArr, 0, mVarArr, 0, runCount);
        if (i8 == lineStart) {
            int i13 = 0;
            while (true) {
                if (i13 >= runCount) {
                    i7 = -1;
                    break;
                }
                if (mVarArr[i13].f3046a == i8) {
                    i7 = i13;
                    break;
                }
                i13++;
            }
            boolean z7 = (z4 || z6 == mVarArr[i7].f3048c) ? !z6 : z6;
            return (i7 == 0 && z7) ? layout.getLineLeft(c5) : (i7 != runCount - 1 || z7) ? z7 ? layout.getPrimaryHorizontal(mVarArr[i7 - 1].f3046a) : layout.getPrimaryHorizontal(mVarArr[i7 + 1].f3046a) : layout.getLineRight(c5);
        }
        if (i8 > l5) {
            i8 = l(i8, lineStart);
        }
        int i14 = 0;
        while (true) {
            if (i14 >= runCount) {
                i6 = -1;
                break;
            }
            if (mVarArr[i14].f3047b == i8) {
                i6 = i14;
                break;
            }
            i14++;
        }
        boolean z8 = (z4 || z6 == mVarArr[i6].f3048c) ? z6 : !z6;
        return (i6 == 0 && z8) ? layout.getLineLeft(c5) : (i6 != runCount - 1 || z8) ? z8 ? layout.getPrimaryHorizontal(mVarArr[i6 - 1].f3047b) : layout.getPrimaryHorizontal(mVarArr[i6 + 1].f3047b) : layout.getLineRight(c5);
    }

    public int j(int i5, boolean z4) {
        ArrayList arrayList = (ArrayList) this.f2906n;
        int U4 = AbstractC1307o.U(arrayList, Integer.valueOf(i5));
        int i6 = U4 < 0 ? -(U4 + 1) : U4 + 1;
        if (z4 && i6 > 0) {
            int i7 = i6 - 1;
            if (i5 == ((Number) arrayList.get(i7)).intValue()) {
                return i7;
            }
        }
        return i6;
    }

    public int k(int i5) {
        if (i5 == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.f2906n).get(i5 - 1)).intValue();
    }

    public int l(int i5, int i6) {
        while (i5 > i6) {
            char charAt = ((Layout) this.f2907o).getText().charAt(i5 - 1);
            if (charAt != ' ' && charAt != '\n' && charAt != 5760 && ((C3.l.g(charAt, 8192) < 0 || C3.l.g(charAt, 8202) > 0 || charAt == 8199) && charAt != 8287 && charAt != 12288)) {
                break;
            }
            i5--;
        }
        return i5;
    }

    @Override // n2.InterfaceC1149d
    public long m(int i5) {
        return ((long[]) this.f2908p)[i5];
    }

    @Override // n2.InterfaceC1149d
    public List t(long j5) {
        C1504c c1504c = (C1504c) this.f2907o;
        c1504c.getClass();
        ArrayList arrayList = new ArrayList();
        c1504c.g(j5, c1504c.f14817h, arrayList);
        TreeMap treeMap = new TreeMap();
        c1504c.i(j5, false, c1504c.f14817h, treeMap);
        Map map = (Map) this.f2909q;
        Map map2 = (Map) this.f2910r;
        c1504c.h(j5, map, map2, c1504c.f14817h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) ((Map) this.f2906n).get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                C1507f c1507f = (C1507f) map2.get(pair.first);
                c1507f.getClass();
                arrayList2.add(new C1658b(null, null, null, decodeByteArray, c1507f.f14837c, 0, c1507f.f14839e, c1507f.f14836b, 0, Integer.MIN_VALUE, -3.4028235E38f, c1507f.f14840f, c1507f.f14841g, false, -16777216, c1507f.f14844j, 0.0f));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C1507f c1507f2 = (C1507f) map2.get(entry.getKey());
            c1507f2.getClass();
            C1657a c1657a = (C1657a) entry.getValue();
            CharSequence charSequence = c1657a.f16107a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (C1502a c1502a : (C1502a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C1502a.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c1502a), spannableStringBuilder.getSpanEnd(c1502a), (CharSequence) "");
            }
            for (int i5 = 0; i5 < spannableStringBuilder.length(); i5++) {
                if (spannableStringBuilder.charAt(i5) == ' ') {
                    int i6 = i5 + 1;
                    int i7 = i6;
                    while (i7 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i7) == ' ') {
                        i7++;
                    }
                    int i8 = i7 - i6;
                    if (i8 > 0) {
                        spannableStringBuilder.delete(i5, i8 + i5);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i9 = 0; i9 < spannableStringBuilder.length() - 1; i9++) {
                if (spannableStringBuilder.charAt(i9) == '\n') {
                    int i10 = i9 + 1;
                    if (spannableStringBuilder.charAt(i10) == ' ') {
                        spannableStringBuilder.delete(i10, i9 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i11 = 0; i11 < spannableStringBuilder.length() - 1; i11++) {
                if (spannableStringBuilder.charAt(i11) == ' ') {
                    int i12 = i11 + 1;
                    if (spannableStringBuilder.charAt(i12) == '\n') {
                        spannableStringBuilder.delete(i11, i12);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            c1657a.f16111e = c1507f2.f14837c;
            c1657a.f16112f = c1507f2.f14838d;
            c1657a.f16113g = c1507f2.f14839e;
            c1657a.f16114h = c1507f2.f14836b;
            c1657a.f16118l = c1507f2.f14840f;
            c1657a.f16117k = c1507f2.f14843i;
            c1657a.f16116j = c1507f2.f14842h;
            c1657a.f16122p = c1507f2.f14844j;
            arrayList2.add(c1657a.a());
        }
        return arrayList2;
    }

    @Override // n2.InterfaceC1149d
    public int w() {
        return ((long[]) this.f2908p).length;
    }

    public p(C1504c c1504c, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.f2907o = c1504c;
        this.f2910r = hashMap2;
        this.f2906n = hashMap3;
        this.f2909q = Collections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i5 = 0;
        c1504c.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i5] = ((Long) it.next()).longValue();
            i5++;
        }
        this.f2908p = jArr;
    }

    public p(C0205f c0205f, J j5, List list, T0.b bVar, M0.d dVar) {
        t tVar;
        String str;
        ArrayList arrayList;
        int i5;
        int i6;
        ArrayList arrayList2;
        String str2;
        int i7;
        int i8;
        C0205f c0205f2 = c0205f;
        this.f2907o = c0205f2;
        this.f2908p = list;
        o3.h hVar = o3.h.f13143o;
        this.f2909q = AbstractC1291E.t(hVar, new o(this, 1));
        this.f2910r = AbstractC1291E.t(hVar, new o(this, 0));
        C0205f c0205f3 = AbstractC0206g.f2877a;
        int length = c0205f2.f2873a.length();
        List list2 = c0205f2.f2875c;
        list2 = list2 == null ? C1314v.f13647n : list2;
        ArrayList arrayList3 = new ArrayList();
        int size = list2.size();
        int i9 = 0;
        int i10 = 0;
        while (true) {
            tVar = j5.f2851b;
            if (i9 >= size) {
                break;
            }
            C0203d c0203d = (C0203d) list2.get(i9);
            t tVar2 = (t) c0203d.f2869a;
            int i11 = c0203d.f2870b;
            if (i11 != i10) {
                arrayList3.add(new C0203d(i10, i11, tVar));
            }
            t a5 = tVar.a(tVar2);
            int i12 = c0203d.f2871c;
            arrayList3.add(new C0203d(i11, i12, a5));
            i9++;
            i10 = i12;
        }
        if (i10 != length) {
            arrayList3.add(new C0203d(i10, length, tVar));
        }
        if (arrayList3.isEmpty()) {
            arrayList3.add(new C0203d(0, 0, tVar));
        }
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        int i13 = 0;
        while (i13 < size2) {
            C0203d c0203d2 = (C0203d) arrayList3.get(i13);
            int i14 = c0203d2.f2870b;
            int i15 = c0203d2.f2871c;
            if (i14 != i15) {
                str = c0205f2.f2873a.substring(i14, i15);
                C3.l.e(str, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                str = "";
            }
            C0205f c0205f4 = new C0205f(str, AbstractC0206g.b(c0205f2, i14, i15), null, null);
            t tVar3 = (t) c0203d2.f2869a;
            if (S0.k.a(tVar3.f2922b, Integer.MIN_VALUE)) {
                arrayList = arrayList3;
                i5 = i13;
                i6 = size2;
                arrayList2 = arrayList4;
                str2 = str;
                tVar3 = new t(tVar3.f2921a, tVar.f2922b, tVar3.f2923c, tVar3.f2924d, tVar3.f2925e, tVar3.f2926f, tVar3.f2927g, tVar3.f2928h, tVar3.f2929i);
            } else {
                arrayList2 = arrayList4;
                i6 = size2;
                arrayList = arrayList3;
                i5 = i13;
                str2 = str;
            }
            J j6 = new J(j5.f2850a, tVar.a(tVar3));
            List a6 = c0205f4.a();
            List list3 = (List) this.f2908p;
            ArrayList arrayList5 = new ArrayList(list3.size());
            int size3 = list3.size();
            int i16 = 0;
            while (true) {
                i7 = c0203d2.f2870b;
                if (i16 >= size3) {
                    break;
                }
                Object obj = list3.get(i16);
                C0203d c0203d3 = (C0203d) obj;
                if (AbstractC0206g.c(i7, i15, c0203d3.f2870b, c0203d3.f2871c)) {
                    arrayList5.add(obj);
                }
                i16++;
            }
            ArrayList arrayList6 = new ArrayList(arrayList5.size());
            int size4 = arrayList5.size();
            for (int i17 = 0; i17 < size4; i17++) {
                C0203d c0203d4 = (C0203d) arrayList5.get(i17);
                int i18 = c0203d4.f2870b;
                if (i7 <= i18 && (i8 = c0203d4.f2871c) <= i15) {
                    arrayList6.add(new C0203d(i18 - i7, i8 - i7, c0203d4.f2869a));
                } else {
                    throw new IllegalArgumentException("placeholder can not overlap with paragraph.".toString());
                }
            }
            r rVar = new r(new P0.d(str2, j6, a6, arrayList6, dVar, bVar), i7, i15);
            arrayList4 = arrayList2;
            arrayList4.add(rVar);
            i13 = i5 + 1;
            arrayList3 = arrayList;
            size2 = i6;
            c0205f2 = c0205f;
        }
        this.f2906n = arrayList4;
    }

    public p(K2.b bVar) {
        this.f2906n = AbstractC1306n.G0(bVar.f4627a);
        this.f2907o = AbstractC1306n.G0(bVar.f4628b);
        this.f2908p = AbstractC1306n.G0(bVar.f4629c);
        this.f2909q = AbstractC1306n.G0(bVar.f4630d);
        this.f2910r = AbstractC1306n.G0(bVar.f4631e);
    }
}
