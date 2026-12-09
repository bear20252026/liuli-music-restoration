package w2;

import D1.Q;
import Q1.I;

/* loaded from: classes.dex */
public final class r implements InterfaceC1677h {

    /* renamed from: a, reason: collision with root package name */
    public final C1664C f16410a;

    /* renamed from: b, reason: collision with root package name */
    public String f16411b;

    /* renamed from: c, reason: collision with root package name */
    public I f16412c;

    /* renamed from: d, reason: collision with root package name */
    public q f16413d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16414e;

    /* renamed from: l, reason: collision with root package name */
    public long f16421l;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f16415f = new boolean[3];

    /* renamed from: g, reason: collision with root package name */
    public final Q f16416g = new Q(32);

    /* renamed from: h, reason: collision with root package name */
    public final Q f16417h = new Q(33);

    /* renamed from: i, reason: collision with root package name */
    public final Q f16418i = new Q(34);

    /* renamed from: j, reason: collision with root package name */
    public final Q f16419j = new Q(39);

    /* renamed from: k, reason: collision with root package name */
    public final Q f16420k = new Q(40);

    /* renamed from: m, reason: collision with root package name */
    public long f16422m = -9223372036854775807L;

    /* renamed from: n, reason: collision with root package name */
    public final x1.r f16423n = new x1.r();

    public r(C1664C c1664c) {
        this.f16410a = c1664c;
    }

    @Override // w2.InterfaceC1677h
    public final void a() {
        this.f16421l = 0L;
        this.f16422m = -9223372036854775807L;
        y1.g.a(this.f16415f);
        this.f16416g.d();
        this.f16417h.d();
        this.f16418i.d();
        this.f16419j.d();
        this.f16420k.d();
        q qVar = this.f16413d;
        if (qVar != null) {
            qVar.f16402f = false;
            qVar.f16403g = false;
            qVar.f16404h = false;
            qVar.f16405i = false;
            qVar.f16406j = false;
        }
    }

    public final void b(byte[] bArr, int i5, int i6) {
        q qVar = this.f16413d;
        if (qVar.f16402f) {
            int i7 = qVar.f16400d;
            int i8 = (i5 + 2) - i7;
            if (i8 < i6) {
                qVar.f16403g = (bArr[i8] & 128) != 0;
                qVar.f16402f = false;
            } else {
                qVar.f16400d = (i6 - i5) + i7;
            }
        }
        if (!this.f16414e) {
            this.f16416g.a(bArr, i5, i6);
            this.f16417h.a(bArr, i5, i6);
            this.f16418i.a(bArr, i5, i6);
        }
        this.f16419j.a(bArr, i5, i6);
        this.f16420k.a(bArr, i5, i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0233 A[SYNTHETIC] */
    @Override // w2.InterfaceC1677h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(x1.r r38) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.r.c(x1.r):void");
    }

    @Override // w2.InterfaceC1677h
    public final void d(boolean z4) {
        x1.c.j(this.f16412c);
        int i5 = x1.y.f16720a;
        if (z4) {
            q qVar = this.f16413d;
            long j5 = this.f16421l;
            qVar.f16409m = qVar.f16399c;
            qVar.a((int) (j5 - qVar.f16398b));
            qVar.f16407k = qVar.f16398b;
            qVar.f16398b = j5;
            qVar.a(0);
            qVar.f16405i = false;
        }
    }

    @Override // w2.InterfaceC1677h
    public final void e(Q1.q qVar, C1668G c1668g) {
        c1668g.a();
        c1668g.b();
        this.f16411b = c1668g.f16220e;
        c1668g.b();
        I z4 = qVar.z(c1668g.f16219d, 2);
        this.f16412c = z4;
        this.f16413d = new q(z4);
        this.f16410a.b(qVar, c1668g);
    }

    @Override // w2.InterfaceC1677h
    public final void f(long j5, int i5) {
        this.f16422m = j5;
    }
}
