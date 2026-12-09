package H0;

import java.util.ArrayList;
import java.util.List;

/* renamed from: H0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0202c implements Appendable {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f2865a = new StringBuilder(16);

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f2866b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f2867c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f2868d = new ArrayList();

    public C0202c(C0205f c0205f) {
        new ArrayList();
        b(c0205f);
    }

    public final void a(C c5, int i5, int i6) {
        this.f2866b.add(new C0201b(i5, i6, c5));
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof C0205f) {
            b((C0205f) charSequence);
        } else {
            this.f2865a.append(charSequence);
        }
        return this;
    }

    public final void b(C0205f c0205f) {
        StringBuilder sb = this.f2865a;
        int length = sb.length();
        sb.append(c0205f.f2873a);
        List list = c0205f.f2874b;
        if (list != null) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                C0203d c0203d = (C0203d) list.get(i5);
                a((C) c0203d.f2869a, c0203d.f2870b + length, c0203d.f2871c + length);
            }
        }
        List list2 = c0205f.f2875c;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i6 = 0; i6 < size2; i6++) {
                C0203d c0203d2 = (C0203d) list2.get(i6);
                this.f2867c.add(new C0201b(c0203d2.f2870b + length, c0203d2.f2871c + length, (t) c0203d2.f2869a));
            }
        }
        List list3 = c0205f.f2876d;
        if (list3 != null) {
            int size3 = list3.size();
            for (int i7 = 0; i7 < size3; i7++) {
                C0203d c0203d3 = (C0203d) list3.get(i7);
                this.f2868d.add(new C0201b(c0203d3.f2869a, c0203d3.f2870b + length, c0203d3.f2871c + length, c0203d3.f2872d));
            }
        }
    }

    public final C0205f c() {
        StringBuilder sb = this.f2865a;
        String sb2 = sb.toString();
        ArrayList arrayList = this.f2866b;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            arrayList2.add(((C0201b) arrayList.get(i5)).a(sb.length()));
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        ArrayList arrayList3 = this.f2867c;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        for (int i6 = 0; i6 < size2; i6++) {
            arrayList4.add(((C0201b) arrayList3.get(i6)).a(sb.length()));
        }
        if (arrayList4.isEmpty()) {
            arrayList4 = null;
        }
        ArrayList arrayList5 = this.f2868d;
        ArrayList arrayList6 = new ArrayList(arrayList5.size());
        int size3 = arrayList5.size();
        for (int i7 = 0; i7 < size3; i7++) {
            arrayList6.add(((C0201b) arrayList5.get(i7)).a(sb.length()));
        }
        return new C0205f(sb2, arrayList2, arrayList4, arrayList6.isEmpty() ? null : arrayList6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i5, int i6) {
        ?? r42;
        ?? r13;
        boolean z4 = charSequence instanceof C0205f;
        StringBuilder sb = this.f2865a;
        if (z4) {
            C0205f c0205f = (C0205f) charSequence;
            int length = sb.length();
            sb.append((CharSequence) c0205f.f2873a, i5, i6);
            List b5 = AbstractC0206g.b(c0205f, i5, i6);
            if (b5 != null) {
                int size = b5.size();
                for (int i7 = 0; i7 < size; i7++) {
                    C0203d c0203d = (C0203d) b5.get(i7);
                    a((C) c0203d.f2869a, c0203d.f2870b + length, c0203d.f2871c + length);
                }
            }
            List list = null;
            String str = c0205f.f2873a;
            if (i5 == i6 || (r42 = c0205f.f2875c) == 0) {
                r42 = 0;
            } else if (i5 != 0 || i6 < str.length()) {
                ArrayList arrayList = new ArrayList(r42.size());
                int size2 = r42.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    Object obj = r42.get(i8);
                    C0203d c0203d2 = (C0203d) obj;
                    if (AbstractC0206g.c(i5, i6, c0203d2.f2870b, c0203d2.f2871c)) {
                        arrayList.add(obj);
                    }
                }
                r42 = new ArrayList(arrayList.size());
                int size3 = arrayList.size();
                for (int i9 = 0; i9 < size3; i9++) {
                    C0203d c0203d3 = (C0203d) arrayList.get(i9);
                    r42.add(new C0203d(m4.d.q(c0203d3.f2870b, i5, i6) - i5, m4.d.q(c0203d3.f2871c, i5, i6) - i5, c0203d3.f2869a));
                }
            }
            if (r42 != 0) {
                int size4 = r42.size();
                for (int i10 = 0; i10 < size4; i10++) {
                    C0203d c0203d4 = (C0203d) r42.get(i10);
                    this.f2867c.add(new C0201b(c0203d4.f2870b + length, c0203d4.f2871c + length, (t) c0203d4.f2869a));
                }
            }
            if (i5 != i6 && (r13 = c0205f.f2876d) != 0) {
                if (i5 != 0 || i6 < str.length()) {
                    ArrayList arrayList2 = new ArrayList(r13.size());
                    int size5 = r13.size();
                    for (int i11 = 0; i11 < size5; i11++) {
                        Object obj2 = r13.get(i11);
                        C0203d c0203d5 = (C0203d) obj2;
                        if (AbstractC0206g.c(i5, i6, c0203d5.f2870b, c0203d5.f2871c)) {
                            arrayList2.add(obj2);
                        }
                    }
                    r13 = new ArrayList(arrayList2.size());
                    int size6 = arrayList2.size();
                    for (int i12 = 0; i12 < size6; i12++) {
                        C0203d c0203d6 = (C0203d) arrayList2.get(i12);
                        r13.add(new C0203d(c0203d6.f2869a, m4.d.q(c0203d6.f2870b, i5, i6) - i5, m4.d.q(c0203d6.f2871c, i5, i6) - i5, c0203d6.f2872d));
                    }
                }
                list = r13;
            }
            if (list != null) {
                int size7 = list.size();
                for (int i13 = 0; i13 < size7; i13++) {
                    C0203d c0203d7 = (C0203d) list.get(i13);
                    this.f2868d.add(new C0201b(c0203d7.f2869a, c0203d7.f2870b + length, c0203d7.f2871c + length, c0203d7.f2872d));
                }
            }
        } else {
            sb.append(charSequence, i5, i6);
        }
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c5) {
        this.f2865a.append(c5);
        return this;
    }
}
