package o2;

import n2.C1154i;

/* loaded from: classes.dex */
public final class g extends C1154i implements Comparable {

    /* renamed from: y, reason: collision with root package name */
    public long f13124y;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g gVar = (g) obj;
        if (c(4) == gVar.c(4)) {
            long j5 = this.f1144t - gVar.f1144t;
            if (j5 == 0) {
                j5 = this.f13124y - gVar.f13124y;
                if (j5 == 0) {
                    return 0;
                }
            }
            if (j5 <= 0) {
                return -1;
            }
        } else if (!c(4)) {
            return -1;
        }
        return 1;
    }
}
