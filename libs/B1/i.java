package B1;

import java.io.File;

/* loaded from: classes.dex */
public abstract class i implements Comparable {

    /* renamed from: n, reason: collision with root package name */
    public final String f381n;

    /* renamed from: o, reason: collision with root package name */
    public final long f382o;

    /* renamed from: p, reason: collision with root package name */
    public final long f383p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f384q;

    /* renamed from: r, reason: collision with root package name */
    public final File f385r;

    /* renamed from: s, reason: collision with root package name */
    public final long f386s;

    public i(String str, long j5, long j6, long j7, File file) {
        this.f381n = str;
        this.f382o = j5;
        this.f383p = j6;
        this.f384q = file != null;
        this.f385r = file;
        this.f386s = j7;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(i iVar) {
        String str = iVar.f381n;
        String str2 = this.f381n;
        if (!str2.equals(str)) {
            return str2.compareTo(iVar.f381n);
        }
        long j5 = this.f382o - iVar.f382o;
        if (j5 == 0) {
            return 0;
        }
        return j5 < 0 ? -1 : 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.f382o);
        sb.append(", ");
        return s.f(this.f383p, "]", sb);
    }
}
