package w;

import N3.InterfaceC0417w;
import f1.AbstractC0703a;
import java.util.List;
import java.util.Map;
import p3.AbstractC1306n;
import s.EnumC1418c0;
import w0.InterfaceC1617K;

/* loaded from: classes.dex */
public final class p implements InterfaceC1617K {

    /* renamed from: a, reason: collision with root package name */
    public final q f15918a;

    /* renamed from: b, reason: collision with root package name */
    public int f15919b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f15920c;

    /* renamed from: d, reason: collision with root package name */
    public float f15921d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15922e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f15923f;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC0417w f15924g;

    /* renamed from: h, reason: collision with root package name */
    public final T0.b f15925h;

    /* renamed from: i, reason: collision with root package name */
    public final long f15926i;

    /* renamed from: j, reason: collision with root package name */
    public final List f15927j;

    /* renamed from: k, reason: collision with root package name */
    public final int f15928k;

    /* renamed from: l, reason: collision with root package name */
    public final int f15929l;

    /* renamed from: m, reason: collision with root package name */
    public final int f15930m;

    /* renamed from: n, reason: collision with root package name */
    public final EnumC1418c0 f15931n;

    /* renamed from: o, reason: collision with root package name */
    public final int f15932o;

    /* renamed from: p, reason: collision with root package name */
    public final int f15933p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1617K f15934q;

    public p(q qVar, int i5, boolean z4, float f5, InterfaceC1617K interfaceC1617K, float f6, boolean z5, S3.c cVar, T0.b bVar, long j5, List list, int i6, int i7, int i8, EnumC1418c0 enumC1418c0, int i9, int i10) {
        this.f15918a = qVar;
        this.f15919b = i5;
        this.f15920c = z4;
        this.f15921d = f5;
        this.f15922e = f6;
        this.f15923f = z5;
        this.f15924g = cVar;
        this.f15925h = bVar;
        this.f15926i = j5;
        this.f15927j = list;
        this.f15928k = i6;
        this.f15929l = i7;
        this.f15930m = i8;
        this.f15931n = enumC1418c0;
        this.f15932o = i9;
        this.f15933p = i10;
        this.f15934q = interfaceC1617K;
    }

    public final boolean a(int i5, boolean z4) {
        q qVar;
        int i6;
        if (this.f15923f) {
            return false;
        }
        List list = this.f15927j;
        if (list.isEmpty() || (qVar = this.f15918a) == null || (i6 = this.f15919b - i5) < 0 || i6 >= qVar.f15949o) {
            return false;
        }
        q qVar2 = (q) AbstractC1306n.m0(list);
        q qVar3 = (q) AbstractC1306n.t0(list);
        qVar2.getClass();
        qVar3.getClass();
        int i7 = this.f15929l;
        int i8 = this.f15928k;
        if (i5 < 0) {
            if (Math.min((qVar2.f15947m + qVar2.f15949o) - i8, (qVar3.f15947m + qVar3.f15949o) - i7) <= (-i5)) {
                return false;
            }
        } else if (Math.min(i8 - qVar2.f15947m, i7 - qVar3.f15947m) <= i5) {
            return false;
        }
        this.f15919b -= i5;
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            q qVar4 = (q) list.get(i9);
            qVar4.getClass();
            qVar4.f15947m += i5;
            int[] iArr = qVar4.f15952r;
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                boolean z5 = qVar4.f15937c;
                if ((z5 && i10 % 2 == 1) || (!z5 && i10 % 2 == 0)) {
                    iArr[i10] = iArr[i10] + i5;
                }
            }
            if (z4) {
                int size2 = qVar4.f15936b.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    AbstractC0703a.p(qVar4.f15946l.f8369a.e(qVar4.f15944j));
                }
            }
        }
        this.f15921d = i5;
        if (!this.f15920c && i5 > 0) {
            this.f15920c = true;
        }
        return true;
    }

    @Override // w0.InterfaceC1617K
    public final int d() {
        return this.f15934q.d();
    }

    @Override // w0.InterfaceC1617K
    public final int l() {
        return this.f15934q.l();
    }

    @Override // w0.InterfaceC1617K
    public final Map m() {
        return this.f15934q.m();
    }

    @Override // w0.InterfaceC1617K
    public final void n() {
        this.f15934q.n();
    }

    @Override // w0.InterfaceC1617K
    public final B3.c o() {
        return this.f15934q.o();
    }
}
