package H0;

import java.util.List;
import p3.AbstractC1306n;
import p3.C1314v;

/* renamed from: H0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0205f implements CharSequence {

    /* renamed from: a, reason: collision with root package name */
    public final String f2873a;

    /* renamed from: b, reason: collision with root package name */
    public final List f2874b;

    /* renamed from: c, reason: collision with root package name */
    public final List f2875c;

    /* renamed from: d, reason: collision with root package name */
    public final List f2876d;

    static {
        E.v vVar = B.f2784a;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Comparator] */
    public C0205f(String str, List list, List list2, List list3) {
        this.f2873a = str;
        this.f2874b = list;
        this.f2875c = list2;
        this.f2876d = list3;
        if (list2 != null) {
            List A0 = AbstractC1306n.A0(list2, new Object());
            int size = A0.size();
            int i5 = -1;
            int i6 = 0;
            while (i6 < size) {
                C0203d c0203d = (C0203d) A0.get(i6);
                if (c0203d.f2870b >= i5) {
                    int length = this.f2873a.length();
                    int i7 = c0203d.f2871c;
                    if (i7 > length) {
                        throw new IllegalArgumentException(("ParagraphStyle range [" + c0203d.f2870b + ", " + i7 + ") is out of boundary").toString());
                    }
                    i6++;
                    i5 = i7;
                } else {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap".toString());
                }
            }
        }
    }

    public final List a() {
        List list = this.f2874b;
        return list == null ? C1314v.f13647n : list;
    }

    @Override // java.lang.CharSequence
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0205f subSequence(int i5, int i6) {
        if (i5 > i6) {
            throw new IllegalArgumentException(("start (" + i5 + ") should be less or equal to end (" + i6 + ')').toString());
        }
        String str = this.f2873a;
        if (i5 == 0 && i6 == str.length()) {
            return this;
        }
        String substring = str.substring(i5, i6);
        C3.l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new C0205f(substring, AbstractC0206g.a(i5, i6, this.f2874b), AbstractC0206g.a(i5, i6, this.f2875c), AbstractC0206g.a(i5, i6, this.f2876d));
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i5) {
        return this.f2873a.charAt(i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0205f)) {
            return false;
        }
        C0205f c0205f = (C0205f) obj;
        return C3.l.a(this.f2873a, c0205f.f2873a) && C3.l.a(this.f2874b, c0205f.f2874b) && C3.l.a(this.f2875c, c0205f.f2875c) && C3.l.a(this.f2876d, c0205f.f2876d);
    }

    public final int hashCode() {
        int hashCode = this.f2873a.hashCode() * 31;
        List list = this.f2874b;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.f2875c;
        int hashCode3 = (hashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.f2876d;
        return hashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f2873a.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f2873a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [p3.v] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0205f(java.lang.String r2, java.util.ArrayList r3, int r4) {
        /*
            r1 = this;
            r4 = r4 & 2
            p3.v r0 = p3.C1314v.f13647n
            if (r4 == 0) goto L7
            r3 = r0
        L7:
            boolean r4 = r3.isEmpty()
            r0 = 0
            if (r4 == 0) goto Lf
            r3 = r0
        Lf:
            r1.<init>(r2, r3, r0, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0205f.<init>(java.lang.String, java.util.ArrayList, int):void");
    }
}
