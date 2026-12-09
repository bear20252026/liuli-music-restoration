package e4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class q implements Iterable, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final String[] f9425n;

    public q(String[] strArr) {
        this.f9425n = strArr;
    }

    public final String a(String str) {
        C3.l.f(str, "name");
        String[] strArr = this.f9425n;
        int length = strArr.length - 2;
        int N4 = e3.d.N(length, 0, -2);
        if (N4 <= length) {
            while (!K3.v.Z(true, str, strArr[length])) {
                if (length != N4) {
                    length -= 2;
                }
            }
            return strArr[length + 1];
        }
        return null;
    }

    public final String d(int i5) {
        return this.f9425n[i5 * 2];
    }

    public final L1.c e() {
        L1.c cVar = new L1.c(2);
        ArrayList arrayList = cVar.f4874n;
        C3.l.f(arrayList, "<this>");
        String[] strArr = this.f9425n;
        C3.l.f(strArr, "elements");
        arrayList.addAll(AbstractC1304l.C(strArr));
        return cVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            if (Arrays.equals(this.f9425n, ((q) obj).f9425n)) {
                return true;
            }
        }
        return false;
    }

    public final String g(int i5) {
        return this.f9425n[(i5 * 2) + 1];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f9425n);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        o3.j[] jVarArr = new o3.j[size];
        for (int i5 = 0; i5 < size; i5++) {
            jVarArr[i5] = new o3.j(d(i5), g(i5));
        }
        return C3.l.h(jVarArr);
    }

    public final int size() {
        return this.f9425n.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            String d5 = d(i5);
            String g5 = g(i5);
            sb.append(d5);
            sb.append(": ");
            if (f4.b.q(d5)) {
                g5 = "██";
            }
            sb.append(g5);
            sb.append("\n");
        }
        String sb2 = sb.toString();
        C3.l.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
