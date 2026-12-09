package e4;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import r4.C1392h;

/* loaded from: classes.dex */
public final class n extends AbstractC0691c {

    /* renamed from: c, reason: collision with root package name */
    public static final v f9416c;

    /* renamed from: a, reason: collision with root package name */
    public final List f9417a;

    /* renamed from: b, reason: collision with root package name */
    public final List f9418b;

    static {
        Pattern pattern = v.f9445c;
        f9416c = e3.d.M("application/x-www-form-urlencoded");
    }

    public n(ArrayList arrayList, ArrayList arrayList2) {
        this.f9417a = f4.b.x(arrayList);
        this.f9418b = f4.b.x(arrayList2);
    }

    @Override // e4.AbstractC0691c
    public final void B(r4.A a5) {
        C(a5, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long C(r4.A a5, boolean z4) {
        C1392h c1392h;
        if (z4) {
            c1392h = new Object();
        } else {
            C3.l.c(a5);
            c1392h = a5.f14110o;
        }
        List list = this.f9417a;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (i5 > 0) {
                c1392h.Q(38);
            }
            c1392h.X((String) list.get(i5));
            c1392h.Q(61);
            c1392h.X((String) this.f9418b.get(i5));
        }
        if (!z4) {
            return 0L;
        }
        long j5 = c1392h.f14154o;
        c1392h.b();
        return j5;
    }

    @Override // e4.AbstractC0691c
    public final long p() {
        return C(null, true);
    }

    @Override // e4.AbstractC0691c
    public final v q() {
        return f9416c;
    }
}
