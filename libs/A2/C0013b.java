package A2;

import android.util.SparseIntArray;

/* renamed from: A2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0013b {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f202b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final C0012a f203a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public C0013b(C0012a c0012a) {
        this.f203a = c0012a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0013b)) {
            return false;
        }
        C0013b c0013b = (C0013b) obj;
        C0012a c0012a = this.f203a;
        return c0012a == null ? c0013b.f203a == null : c0012a.equals(c0013b.f203a);
    }

    public final int hashCode() {
        return this.f203a.hashCode();
    }

    public final String toString() {
        return this.f203a.toString();
    }
}
