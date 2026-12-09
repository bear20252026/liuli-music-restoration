package t2;

import android.text.SpannableStringBuilder;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import w1.C1657a;

/* renamed from: t2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1504c {

    /* renamed from: a, reason: collision with root package name */
    public final String f14810a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14811b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14812c;

    /* renamed from: d, reason: collision with root package name */
    public final long f14813d;

    /* renamed from: e, reason: collision with root package name */
    public final long f14814e;

    /* renamed from: f, reason: collision with root package name */
    public final C1508g f14815f;

    /* renamed from: g, reason: collision with root package name */
    public final String[] f14816g;

    /* renamed from: h, reason: collision with root package name */
    public final String f14817h;

    /* renamed from: i, reason: collision with root package name */
    public final String f14818i;

    /* renamed from: j, reason: collision with root package name */
    public final C1504c f14819j;

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f14820k;

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f14821l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f14822m;

    public C1504c(String str, String str2, long j5, long j6, C1508g c1508g, String[] strArr, String str3, String str4, C1504c c1504c) {
        this.f14810a = str;
        this.f14811b = str2;
        this.f14818i = str4;
        this.f14815f = c1508g;
        this.f14816g = strArr;
        this.f14812c = str2 != null;
        this.f14813d = j5;
        this.f14814e = j6;
        str3.getClass();
        this.f14817h = str3;
        this.f14819j = c1504c;
        this.f14820k = new HashMap();
        this.f14821l = new HashMap();
    }

    public static C1504c a(String str) {
        return new C1504c(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            C1657a c1657a = new C1657a();
            c1657a.f16107a = new SpannableStringBuilder();
            treeMap.put(str, c1657a);
        }
        CharSequence charSequence = ((C1657a) treeMap.get(str)).f16107a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final C1504c b(int i5) {
        ArrayList arrayList = this.f14822m;
        if (arrayList != null) {
            return (C1504c) arrayList.get(i5);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int c() {
        ArrayList arrayList = this.f14822m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet treeSet, boolean z4) {
        String str = this.f14810a;
        boolean equals = "p".equals(str);
        boolean equals2 = "div".equals(str);
        if (z4 || equals || (equals2 && this.f14818i != null)) {
            long j5 = this.f14813d;
            if (j5 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j5));
            }
            long j6 = this.f14814e;
            if (j6 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j6));
            }
        }
        if (this.f14822m == null) {
            return;
        }
        for (int i5 = 0; i5 < this.f14822m.size(); i5++) {
            ((C1504c) this.f14822m.get(i5)).d(treeSet, z4 || equals);
        }
    }

    public final boolean f(long j5) {
        long j6 = this.f14813d;
        long j7 = this.f14814e;
        return (j6 == -9223372036854775807L && j7 == -9223372036854775807L) || (j6 <= j5 && j7 == -9223372036854775807L) || ((j6 == -9223372036854775807L && j5 < j7) || (j6 <= j5 && j5 < j7));
    }

    public final void g(long j5, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f14817h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j5) && "div".equals(this.f14810a) && (str2 = this.f14818i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i5 = 0; i5 < c(); i5++) {
            b(i5).g(j5, str, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02c3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x029f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(long r20, java.util.Map r22, java.util.Map r23, java.lang.String r24, java.util.TreeMap r25) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t2.C1504c.h(long, java.util.Map, java.util.Map, java.lang.String, java.util.TreeMap):void");
    }

    public final void i(long j5, boolean z4, String str, TreeMap treeMap) {
        HashMap hashMap = this.f14820k;
        hashMap.clear();
        HashMap hashMap2 = this.f14821l;
        hashMap2.clear();
        String str2 = this.f14810a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.f14817h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.f14812c && z4) {
            SpannableStringBuilder e5 = e(str4, treeMap);
            String str5 = this.f14811b;
            str5.getClass();
            e5.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z4) {
            e(str4, treeMap).append('\n');
            return;
        }
        if (f(j5)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((C1657a) entry.getValue()).f16107a;
                charSequence.getClass();
                hashMap.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean equals = "p".equals(str2);
            for (int i5 = 0; i5 < c(); i5++) {
                b(i5).i(j5, z4 || equals, str4, treeMap);
            }
            if (equals) {
                SpannableStringBuilder e6 = e(str4, treeMap);
                int length = e6.length() - 1;
                while (length >= 0 && e6.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && e6.charAt(length) != '\n') {
                    e6.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((C1657a) entry2.getValue()).f16107a;
                charSequence2.getClass();
                hashMap2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
