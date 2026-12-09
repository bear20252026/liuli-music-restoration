package M1;

import K1.h0;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import c3.C0580I;
import c3.f0;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import u1.l0;
import u1.m0;
import x1.y;

/* loaded from: classes.dex */
public final class i extends m0 {
    public static final String A0;

    /* renamed from: B0, reason: collision with root package name */
    public static final String f5331B0;

    /* renamed from: C0, reason: collision with root package name */
    public static final String f5332C0;

    /* renamed from: D0, reason: collision with root package name */
    public static final String f5333D0;

    /* renamed from: E0, reason: collision with root package name */
    public static final String f5334E0;

    /* renamed from: F0, reason: collision with root package name */
    public static final String f5335F0;

    /* renamed from: G0, reason: collision with root package name */
    public static final String f5336G0;

    /* renamed from: H0, reason: collision with root package name */
    public static final String f5337H0;

    /* renamed from: I0, reason: collision with root package name */
    public static final String f5338I0;

    /* renamed from: J0, reason: collision with root package name */
    public static final String f5339J0;

    /* renamed from: K0, reason: collision with root package name */
    public static final String f5340K0;

    /* renamed from: L0, reason: collision with root package name */
    public static final String f5341L0;

    /* renamed from: M0, reason: collision with root package name */
    public static final String f5342M0;

    /* renamed from: N0, reason: collision with root package name */
    public static final String f5343N0;

    /* renamed from: O0, reason: collision with root package name */
    public static final String f5344O0;

    /* renamed from: P0, reason: collision with root package name */
    public static final String f5345P0;

    /* renamed from: Q0, reason: collision with root package name */
    public static final String f5346Q0;

    /* renamed from: R0, reason: collision with root package name */
    public static final String f5347R0;

    /* renamed from: z0, reason: collision with root package name */
    public static final String f5348z0;

    /* renamed from: i0, reason: collision with root package name */
    public final boolean f5349i0;

    /* renamed from: j0, reason: collision with root package name */
    public final boolean f5350j0;

    /* renamed from: k0, reason: collision with root package name */
    public final boolean f5351k0;

    /* renamed from: l0, reason: collision with root package name */
    public final boolean f5352l0;

    /* renamed from: m0, reason: collision with root package name */
    public final boolean f5353m0;

    /* renamed from: n0, reason: collision with root package name */
    public final boolean f5354n0;

    /* renamed from: o0, reason: collision with root package name */
    public final boolean f5355o0;

    /* renamed from: p0, reason: collision with root package name */
    public final boolean f5356p0;

    /* renamed from: q0, reason: collision with root package name */
    public final boolean f5357q0;

    /* renamed from: r0, reason: collision with root package name */
    public final boolean f5358r0;

    /* renamed from: s0, reason: collision with root package name */
    public final boolean f5359s0;

    /* renamed from: t0, reason: collision with root package name */
    public final boolean f5360t0;

    /* renamed from: u0, reason: collision with root package name */
    public final boolean f5361u0;
    public final boolean v0;

    /* renamed from: w0, reason: collision with root package name */
    public final boolean f5362w0;

    /* renamed from: x0, reason: collision with root package name */
    public final SparseArray f5363x0;

    /* renamed from: y0, reason: collision with root package name */
    public final SparseBooleanArray f5364y0;

    static {
        new i(new h());
        int i5 = y.f16720a;
        f5348z0 = Integer.toString(1000, 36);
        A0 = Integer.toString(1001, 36);
        f5331B0 = Integer.toString(1002, 36);
        f5332C0 = Integer.toString(1003, 36);
        f5333D0 = Integer.toString(1004, 36);
        f5334E0 = Integer.toString(1005, 36);
        f5335F0 = Integer.toString(1006, 36);
        f5336G0 = Integer.toString(1007, 36);
        f5337H0 = Integer.toString(1008, 36);
        f5338I0 = Integer.toString(1009, 36);
        f5339J0 = Integer.toString(1010, 36);
        f5340K0 = Integer.toString(1011, 36);
        f5341L0 = Integer.toString(1012, 36);
        f5342M0 = Integer.toString(1013, 36);
        f5343N0 = Integer.toString(1014, 36);
        f5344O0 = Integer.toString(1015, 36);
        f5345P0 = Integer.toString(1016, 36);
        f5346Q0 = Integer.toString(1017, 36);
        f5347R0 = Integer.toString(1018, 36);
    }

    public i(h hVar) {
        super(hVar);
        this.f5349i0 = hVar.f5316C;
        this.f5350j0 = hVar.f5317D;
        this.f5351k0 = hVar.f5318E;
        this.f5352l0 = hVar.f5319F;
        this.f5353m0 = hVar.f5320G;
        this.f5354n0 = hVar.H;
        this.f5355o0 = hVar.I;
        this.f5356p0 = hVar.f5321J;
        this.f5357q0 = hVar.f5322K;
        this.f5358r0 = hVar.f5323L;
        this.f5359s0 = hVar.f5324M;
        this.f5360t0 = hVar.f5325N;
        this.f5361u0 = hVar.f5326O;
        this.v0 = hVar.f5327P;
        this.f5362w0 = hVar.f5328Q;
        this.f5363x0 = hVar.f5329R;
        this.f5364y0 = hVar.f5330S;
    }

    @Override // u1.m0
    public final l0 a() {
        return new h(this);
    }

    @Override // u1.m0
    public final Bundle c() {
        Bundle c5 = super.c();
        c5.putBoolean(f5348z0, this.f5349i0);
        c5.putBoolean(A0, this.f5350j0);
        c5.putBoolean(f5331B0, this.f5351k0);
        c5.putBoolean(f5343N0, this.f5352l0);
        c5.putBoolean(f5332C0, this.f5353m0);
        c5.putBoolean(f5333D0, this.f5354n0);
        c5.putBoolean(f5334E0, this.f5355o0);
        c5.putBoolean(f5335F0, this.f5356p0);
        c5.putBoolean(f5344O0, this.f5357q0);
        c5.putBoolean(f5347R0, this.f5358r0);
        c5.putBoolean(f5345P0, this.f5359s0);
        c5.putBoolean(f5336G0, this.f5360t0);
        c5.putBoolean(f5337H0, this.f5361u0);
        c5.putBoolean(f5338I0, this.v0);
        c5.putBoolean(f5346Q0, this.f5362w0);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SparseArray sparseArray = new SparseArray();
        int i5 = 0;
        while (true) {
            SparseArray sparseArray2 = this.f5363x0;
            if (i5 >= sparseArray2.size()) {
                SparseBooleanArray sparseBooleanArray = this.f5364y0;
                int[] iArr = new int[sparseBooleanArray.size()];
                for (int i6 = 0; i6 < sparseBooleanArray.size(); i6++) {
                    iArr[i6] = sparseBooleanArray.keyAt(i6);
                }
                c5.putIntArray(f5342M0, iArr);
                return c5;
            }
            int keyAt = sparseArray2.keyAt(i5);
            for (Map.Entry entry : ((Map) sparseArray2.valueAt(i5)).entrySet()) {
                AbstractC0703a.p(entry.getValue());
                arrayList2.add((h0) entry.getKey());
                arrayList.add(Integer.valueOf(keyAt));
            }
            c5.putIntArray(f5339J0, e4.l.P(arrayList));
            ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(arrayList2.size());
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                h0 h0Var = (h0) it.next();
                h0Var.getClass();
                Bundle bundle = new Bundle();
                f0 f0Var = h0Var.f4563b;
                ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(f0Var.f8861q);
                C0580I listIterator = f0Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList4.add(((u1.h0) listIterator.next()).d());
                }
                bundle.putParcelableArrayList(h0.f4561e, arrayList4);
                arrayList3.add(bundle);
            }
            c5.putParcelableArrayList(f5340K0, arrayList3);
            SparseArray<? extends Parcelable> sparseArray3 = new SparseArray<>(sparseArray.size());
            if (sparseArray.size() > 0) {
                sparseArray.keyAt(0);
                AbstractC0703a.p(sparseArray.valueAt(0));
                throw null;
            }
            c5.putSparseParcelableArray(f5341L0, sparseArray3);
            i5++;
        }
    }

    @Override // u1.m0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (super.equals(iVar) && this.f5349i0 == iVar.f5349i0 && this.f5350j0 == iVar.f5350j0 && this.f5351k0 == iVar.f5351k0 && this.f5352l0 == iVar.f5352l0 && this.f5353m0 == iVar.f5353m0 && this.f5354n0 == iVar.f5354n0 && this.f5355o0 == iVar.f5355o0 && this.f5356p0 == iVar.f5356p0 && this.f5357q0 == iVar.f5357q0 && this.f5358r0 == iVar.f5358r0 && this.f5359s0 == iVar.f5359s0 && this.f5360t0 == iVar.f5360t0 && this.f5361u0 == iVar.f5361u0 && this.v0 == iVar.v0 && this.f5362w0 == iVar.f5362w0) {
            SparseBooleanArray sparseBooleanArray = this.f5364y0;
            int size = sparseBooleanArray.size();
            SparseBooleanArray sparseBooleanArray2 = iVar.f5364y0;
            if (sparseBooleanArray2.size() == size) {
                int i5 = 0;
                while (true) {
                    if (i5 >= size) {
                        SparseArray sparseArray = this.f5363x0;
                        int size2 = sparseArray.size();
                        SparseArray sparseArray2 = iVar.f5363x0;
                        if (sparseArray2.size() == size2) {
                            for (int i6 = 0; i6 < size2; i6++) {
                                int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i6));
                                if (indexOfKey >= 0) {
                                    Map map = (Map) sparseArray.valueAt(i6);
                                    Map map2 = (Map) sparseArray2.valueAt(indexOfKey);
                                    if (map2.size() == map.size()) {
                                        for (Map.Entry entry : map.entrySet()) {
                                            h0 h0Var = (h0) entry.getKey();
                                            if (map2.containsKey(h0Var) && y.a(entry.getValue(), map2.get(h0Var))) {
                                            }
                                        }
                                    }
                                }
                            }
                            return true;
                        }
                    } else {
                        if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i5)) < 0) {
                            break;
                        }
                        i5++;
                    }
                }
            }
        }
        return false;
    }

    @Override // u1.m0
    public final int hashCode() {
        return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f5349i0 ? 1 : 0)) * 31) + (this.f5350j0 ? 1 : 0)) * 31) + (this.f5351k0 ? 1 : 0)) * 31) + (this.f5352l0 ? 1 : 0)) * 31) + (this.f5353m0 ? 1 : 0)) * 31) + (this.f5354n0 ? 1 : 0)) * 31) + (this.f5355o0 ? 1 : 0)) * 31) + (this.f5356p0 ? 1 : 0)) * 31) + (this.f5357q0 ? 1 : 0)) * 31) + (this.f5358r0 ? 1 : 0)) * 31) + (this.f5359s0 ? 1 : 0)) * 31) + (this.f5360t0 ? 1 : 0)) * 31) + (this.f5361u0 ? 1 : 0)) * 31) + (this.v0 ? 1 : 0)) * 31) + (this.f5362w0 ? 1 : 0);
    }
}
