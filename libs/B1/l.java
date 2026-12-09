package B1;

import java.util.ArrayList;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f396a;

    /* renamed from: b, reason: collision with root package name */
    public final String f397b;

    /* renamed from: c, reason: collision with root package name */
    public final TreeSet f398c = new TreeSet();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f399d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public q f400e;

    public l(int i5, String str, q qVar) {
        this.f396a = i5;
        this.f397b = str;
        this.f400e = qVar;
    }

    public final long a(long j5, long j6) {
        x1.c.d(j5 >= 0);
        x1.c.d(j6 >= 0);
        v b5 = b(j5, j6);
        boolean z4 = true ^ b5.f384q;
        long j7 = b5.f383p;
        if (z4) {
            return -Math.min(j7 != -1 ? j7 : Long.MAX_VALUE, j6);
        }
        long j8 = j5 + j6;
        long j9 = j8 >= 0 ? j8 : Long.MAX_VALUE;
        long j10 = b5.f382o + j7;
        if (j10 < j9) {
            for (v vVar : this.f398c.tailSet(b5, false)) {
                long j11 = vVar.f382o;
                if (j11 > j10) {
                    break;
                }
                j10 = Math.max(j10, j11 + vVar.f383p);
                if (j10 >= j9) {
                    break;
                }
            }
        }
        return Math.min(j10 - j5, j6);
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [B1.i, B1.v] */
    public final v b(long j5, long j6) {
        i iVar = new i(this.f397b, j5, -1L, -9223372036854775807L, null);
        TreeSet treeSet = this.f398c;
        v vVar = (v) treeSet.floor(iVar);
        if (vVar != null && vVar.f382o + vVar.f383p > j5) {
            return vVar;
        }
        v vVar2 = (v) treeSet.ceiling(iVar);
        if (vVar2 != null) {
            long j7 = vVar2.f382o - j5;
            j6 = j6 == -1 ? j7 : Math.min(j7, j6);
        }
        return new i(this.f397b, j5, j6, -9223372036854775807L, null);
    }

    public final boolean c(long j5, long j6) {
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.f399d;
            if (i5 >= arrayList.size()) {
                return false;
            }
            k kVar = (k) arrayList.get(i5);
            long j7 = kVar.f395b;
            long j8 = kVar.f394a;
            if (j7 == -1) {
                if (j5 >= j8) {
                    return true;
                }
            } else if (j6 != -1 && j8 <= j5 && j5 + j6 <= j8 + j7) {
                return true;
            }
            i5++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return this.f396a == lVar.f396a && this.f397b.equals(lVar.f397b) && this.f398c.equals(lVar.f398c) && this.f400e.equals(lVar.f400e);
    }

    public final int hashCode() {
        return this.f400e.hashCode() + s.a(this.f396a * 31, 31, this.f397b);
    }
}
