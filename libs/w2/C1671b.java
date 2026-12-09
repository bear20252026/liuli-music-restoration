package w2;

import Q1.I;
import Q1.K;
import u1.C1530q;

/* renamed from: w2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1671b implements InterfaceC1677h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16224a;

    /* renamed from: b, reason: collision with root package name */
    public final K f16225b;

    /* renamed from: c, reason: collision with root package name */
    public final x1.r f16226c;

    /* renamed from: d, reason: collision with root package name */
    public final String f16227d;

    /* renamed from: e, reason: collision with root package name */
    public final int f16228e;

    /* renamed from: f, reason: collision with root package name */
    public String f16229f;

    /* renamed from: g, reason: collision with root package name */
    public I f16230g;

    /* renamed from: h, reason: collision with root package name */
    public int f16231h;

    /* renamed from: i, reason: collision with root package name */
    public int f16232i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f16233j;

    /* renamed from: k, reason: collision with root package name */
    public long f16234k;

    /* renamed from: l, reason: collision with root package name */
    public C1530q f16235l;

    /* renamed from: m, reason: collision with root package name */
    public int f16236m;

    /* renamed from: n, reason: collision with root package name */
    public long f16237n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1671b() {
        this(0, 0, null);
        this.f16224a = 0;
    }

    private final void b(boolean z4) {
    }

    private final void g(boolean z4) {
    }

    @Override // w2.InterfaceC1677h
    public final void a() {
        switch (this.f16224a) {
            case 0:
                this.f16231h = 0;
                this.f16232i = 0;
                this.f16233j = false;
                this.f16237n = -9223372036854775807L;
                return;
            default:
                this.f16231h = 0;
                this.f16232i = 0;
                this.f16233j = false;
                this.f16237n = -9223372036854775807L;
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03b4  */
    @Override // w2.InterfaceC1677h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(x1.r r23) {
        /*
            Method dump skipped, instructions count: 1256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.C1671b.c(x1.r):void");
    }

    @Override // w2.InterfaceC1677h
    public final void d(boolean z4) {
        int i5 = this.f16224a;
    }

    @Override // w2.InterfaceC1677h
    public final void e(Q1.q qVar, C1668G c1668g) {
        switch (this.f16224a) {
            case 0:
                c1668g.a();
                c1668g.b();
                this.f16229f = c1668g.f16220e;
                c1668g.b();
                this.f16230g = qVar.z(c1668g.f16219d, 1);
                return;
            default:
                c1668g.a();
                c1668g.b();
                this.f16229f = c1668g.f16220e;
                c1668g.b();
                this.f16230g = qVar.z(c1668g.f16219d, 1);
                return;
        }
    }

    @Override // w2.InterfaceC1677h
    public final void f(long j5, int i5) {
        switch (this.f16224a) {
            case 0:
                this.f16237n = j5;
                return;
            default:
                this.f16237n = j5;
                return;
        }
    }

    public C1671b(int i5, int i6, String str) {
        this.f16224a = i6;
        switch (i6) {
            case 1:
                K k5 = new K(new byte[16], 16);
                this.f16225b = k5;
                this.f16226c = new x1.r(k5.f6545d);
                this.f16231h = 0;
                this.f16232i = 0;
                this.f16233j = false;
                this.f16237n = -9223372036854775807L;
                this.f16227d = str;
                this.f16228e = i5;
                return;
            default:
                K k6 = new K(new byte[128], 128);
                this.f16225b = k6;
                this.f16226c = new x1.r(k6.f6545d);
                this.f16231h = 0;
                this.f16237n = -9223372036854775807L;
                this.f16227d = str;
                this.f16228e = i5;
                return;
        }
    }
}
