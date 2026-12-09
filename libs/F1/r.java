package F1;

import D1.C0131p;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2461n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f2462o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f2463p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f2464q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f2465r;

    public /* synthetic */ r(Object obj, String str, long j5, long j6, int i5) {
        this.f2461n = i5;
        this.f2465r = obj;
        this.f2462o = str;
        this.f2463p = j5;
        this.f2464q = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f2465r;
        int i5 = this.f2461n;
        C0167v c0167v = (C0167v) obj;
        c0167v.getClass();
        switch (i5) {
            case 0:
                int i6 = x1.y.f16720a;
                E1.f fVar = c0167v.f2476b.f1342a.f1392q;
                E1.a Z4 = fVar.Z();
                fVar.a0(Z4, 1008, new C0131p(Z4, this.f2462o, this.f2464q, this.f2463p));
                return;
            default:
                int i7 = x1.y.f16720a;
                E1.f fVar2 = c0167v.f2476b.f1342a.f1392q;
                E1.a Z5 = fVar2.Z();
                fVar2.a0(Z5, 1016, new E1.d(Z5, this.f2462o, this.f2464q, this.f2463p));
                return;
        }
    }
}
