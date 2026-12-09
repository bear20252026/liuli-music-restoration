package z2;

import android.util.SparseBooleanArray;
import c3.AbstractC0582K;
import java.util.HashSet;
import u1.C1527n;

/* renamed from: z2.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1909q0 {

    /* renamed from: d, reason: collision with root package name */
    public static final w1 f18214d;

    /* renamed from: e, reason: collision with root package name */
    public static final u1.T f18215e;

    /* renamed from: a, reason: collision with root package name */
    public final w1 f18216a;

    /* renamed from: b, reason: collision with root package name */
    public final u1.T f18217b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0582K f18218c;

    static {
        HashSet hashSet = new HashSet();
        c3.f0 f0Var = v1.f18268d;
        for (int i5 = 0; i5 < f0Var.f8861q; i5++) {
            hashSet.add(new v1(((Integer) f0Var.get(i5)).intValue()));
        }
        f18214d = new w1(hashSet);
        HashSet hashSet2 = new HashSet();
        c3.f0 f0Var2 = v1.f18269e;
        for (int i6 = 0; i6 < f0Var2.f8861q; i6++) {
            hashSet2.add(new v1(((Integer) f0Var2.get(i6)).intValue()));
        }
        for (int i7 = 0; i7 < f0Var.f8861q; i7++) {
            hashSet2.add(new v1(((Integer) f0Var.get(i7)).intValue()));
        }
        new w1(hashSet2);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i8 : u1.S.f15095b) {
            x1.c.i(!false);
            sparseBooleanArray.append(i8, true);
        }
        x1.c.i(!false);
        f18215e = new u1.T(new C1527n(sparseBooleanArray));
    }

    public C1909q0(w1 w1Var, u1.T t4, AbstractC0582K abstractC0582K) {
        this.f18216a = w1Var;
        this.f18217b = t4;
        this.f18218c = abstractC0582K;
    }
}
