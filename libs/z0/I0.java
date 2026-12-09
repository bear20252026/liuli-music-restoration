package z0;

import java.util.List;
import m.AbstractC1005j;
import m.C1011p;

/* loaded from: classes.dex */
public final class I0 {

    /* renamed from: a, reason: collision with root package name */
    public final F0.i f17375a;

    /* renamed from: b, reason: collision with root package name */
    public final m.q f17376b;

    public I0(F0.m mVar, C1011p c1011p) {
        this.f17375a = mVar.f2163d;
        int[] iArr = AbstractC1005j.f11571a;
        this.f17376b = new m.q();
        List h5 = F0.m.h(mVar, true, 4);
        int size = h5.size();
        for (int i5 = 0; i5 < size; i5++) {
            F0.m mVar2 = (F0.m) h5.get(i5);
            if (c1011p.b(mVar2.f2166g)) {
                this.f17376b.a(mVar2.f2166g);
            }
        }
    }
}
