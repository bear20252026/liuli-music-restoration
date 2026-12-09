package u1;

import android.os.Bundle;
import android.util.SparseBooleanArray;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class T {

    /* renamed from: b, reason: collision with root package name */
    public static final T f15097b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f15098c;

    /* renamed from: a, reason: collision with root package name */
    public final C1527n f15099a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        x1.c.i(!false);
        f15097b = new T(new C1527n(sparseBooleanArray));
        int i5 = x1.y.f16720a;
        f15098c = Integer.toString(0, 36);
    }

    public T(C1527n c1527n) {
        this.f15099a = c1527n;
    }

    public static T c(Bundle bundle) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(f15098c);
        if (integerArrayList == null) {
            return f15097b;
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i5 = 0; i5 < integerArrayList.size(); i5++) {
            int intValue = integerArrayList.get(i5).intValue();
            x1.c.i(!false);
            sparseBooleanArray.append(intValue, true);
        }
        x1.c.i(!false);
        return new T(new C1527n(sparseBooleanArray));
    }

    public final boolean a(int i5) {
        return this.f15099a.f15372a.get(i5);
    }

    public final boolean b(int... iArr) {
        return this.f15099a.a(iArr);
    }

    public final int d(int i5) {
        return this.f15099a.b(i5);
    }

    public final int e() {
        return this.f15099a.f15372a.size();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof T) {
            return this.f15099a.equals(((T) obj).f15099a);
        }
        return false;
    }

    public final Bundle f() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i5 = 0;
        while (true) {
            C1527n c1527n = this.f15099a;
            if (i5 >= c1527n.f15372a.size()) {
                bundle.putIntegerArrayList(f15098c, arrayList);
                return bundle;
            }
            arrayList.add(Integer.valueOf(c1527n.b(i5)));
            i5++;
        }
    }

    public final int hashCode() {
        return this.f15099a.hashCode();
    }
}
