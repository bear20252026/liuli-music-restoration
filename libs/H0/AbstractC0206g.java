package H0;

import java.util.ArrayList;
import java.util.List;

/* renamed from: H0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0206g {

    /* renamed from: a, reason: collision with root package name */
    public static final C0205f f2877a = new C0205f("", null, 6);

    public static final ArrayList a(int i5, int i6, List list) {
        if (i5 > i6) {
            throw new IllegalArgumentException(("start (" + i5 + ") should be less than or equal to end (" + i6 + ')').toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            Object obj = list.get(i7);
            C0203d c0203d = (C0203d) obj;
            if (c(i5, i6, c0203d.f2870b, c0203d.f2871c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i8 = 0; i8 < size2; i8++) {
            C0203d c0203d2 = (C0203d) arrayList.get(i8);
            arrayList2.add(new C0203d(c0203d2.f2869a, Math.max(i5, c0203d2.f2870b) - i5, Math.min(i6, c0203d2.f2871c) - i5, c0203d2.f2872d));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    public static final List b(C0205f c0205f, int i5, int i6) {
        List list;
        if (i5 == i6 || (list = c0205f.f2874b) == null) {
            return null;
        }
        if (i5 == 0 && i6 >= c0205f.f2873a.length()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            Object obj = list.get(i7);
            C0203d c0203d = (C0203d) obj;
            if (c(i5, i6, c0203d.f2870b, c0203d.f2871c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i8 = 0; i8 < size2; i8++) {
            C0203d c0203d2 = (C0203d) arrayList.get(i8);
            arrayList2.add(new C0203d(m4.d.q(c0203d2.f2870b, i5, i6) - i5, m4.d.q(c0203d2.f2871c, i5, i6) - i5, c0203d2.f2869a));
        }
        return arrayList2;
    }

    public static final boolean c(int i5, int i6, int i7, int i8) {
        if (Math.max(i5, i7) < Math.min(i6, i8)) {
            return true;
        }
        if (i5 <= i7 && i8 <= i6) {
            if (i6 != i8) {
                return true;
            }
            if ((i7 == i8) == (i5 == i6)) {
                return true;
            }
        }
        if (i7 <= i5 && i6 <= i8) {
            if (i8 != i6) {
                return true;
            }
            if ((i5 == i6) == (i7 == i8)) {
                return true;
            }
        }
        return false;
    }
}
