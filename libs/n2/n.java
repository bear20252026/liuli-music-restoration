package n2;

import B2.C;
import Q1.p;
import Q1.q;
import Q1.s;
import android.util.SparseArray;

/* loaded from: classes.dex */
public final class n implements Q1.o {

    /* renamed from: a, reason: collision with root package name */
    public final Q1.o f12747a;

    /* renamed from: b, reason: collision with root package name */
    public final k f12748b;

    /* renamed from: c, reason: collision with root package name */
    public C f12749c;

    public n(Q1.o oVar, k kVar) {
        this.f12747a = oVar;
        this.f12748b = kVar;
    }

    @Override // Q1.o
    public final void a() {
        this.f12747a.a();
    }

    @Override // Q1.o
    public final Q1.o b() {
        return this.f12747a;
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        C c5 = this.f12749c;
        if (c5 != null) {
            int i5 = 0;
            while (true) {
                SparseArray sparseArray = (SparseArray) c5.f452q;
                if (i5 >= sparseArray.size()) {
                    break;
                }
                m mVar = ((o) sparseArray.valueAt(i5)).f12757h;
                if (mVar != null) {
                    mVar.a();
                }
                i5++;
            }
        }
        this.f12747a.d(j5, j6);
    }

    @Override // Q1.o
    public final boolean e(p pVar) {
        return this.f12747a.e(pVar);
    }

    @Override // Q1.o
    public final int i(p pVar, s sVar) {
        return this.f12747a.i(pVar, sVar);
    }

    @Override // Q1.o
    public final void m(q qVar) {
        C c5 = new C(qVar, this.f12748b);
        this.f12749c = c5;
        this.f12747a.m(c5);
    }
}
