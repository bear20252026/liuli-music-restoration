package X;

import N.C0346d;
import java.util.ArrayList;
import java.util.HashMap;
import m.AbstractC0992F;
import m.C0987A;
import p3.AbstractC1306n;

/* renamed from: X.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0468c extends AbstractC0472g {

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f7708n = new int[0];

    /* renamed from: e, reason: collision with root package name */
    public final B3.c f7709e;

    /* renamed from: f, reason: collision with root package name */
    public final B3.c f7710f;

    /* renamed from: g, reason: collision with root package name */
    public int f7711g;

    /* renamed from: h, reason: collision with root package name */
    public C0987A f7712h;

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f7713i;

    /* renamed from: j, reason: collision with root package name */
    public l f7714j;

    /* renamed from: k, reason: collision with root package name */
    public int[] f7715k;

    /* renamed from: l, reason: collision with root package name */
    public int f7716l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7717m;

    public C0468c(int i5, l lVar, B3.c cVar, B3.c cVar2) {
        super(i5, lVar);
        this.f7709e = cVar;
        this.f7710f = cVar2;
        this.f7714j = l.f7740r;
        this.f7715k = f7708n;
        this.f7716l = 1;
    }

    public void A(C0987A c0987a) {
        this.f7712h = c0987a;
    }

    public C0468c B(B3.c cVar, B3.c cVar2) {
        C0469d c0469d;
        if (!(!this.f7726c)) {
            C0346d.a0("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f7717m && this.f7727d < 0) {
            C0346d.b0("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        z(d());
        Object obj = n.f7749b;
        synchronized (obj) {
            int i5 = n.f7751d;
            n.f7751d = i5 + 1;
            n.f7750c = n.f7750c.h(i5);
            l e5 = e();
            r(e5.h(i5));
            c0469d = new C0469d(i5, n.e(e5, d() + 1, i5), n.l(cVar, f(), true), n.b(cVar2, i()), this);
        }
        if (!this.f7717m && !this.f7726c) {
            int d5 = d();
            synchronized (obj) {
                int i6 = n.f7751d;
                n.f7751d = i6 + 1;
                q(i6);
                n.f7750c = n.f7750c.h(d());
            }
            r(n.e(e(), d5 + 1, d()));
        }
        return c0469d;
    }

    @Override // X.AbstractC0472g
    public final void b() {
        n.f7750c = n.f7750c.d(d()).a(this.f7714j);
    }

    @Override // X.AbstractC0472g
    public void c() {
        if (this.f7726c) {
            return;
        }
        this.f7726c = true;
        synchronized (n.f7749b) {
            int i5 = this.f7727d;
            if (i5 >= 0) {
                n.u(i5);
                this.f7727d = -1;
            }
        }
        l();
    }

    @Override // X.AbstractC0472g
    public boolean g() {
        return false;
    }

    @Override // X.AbstractC0472g
    public int h() {
        return this.f7711g;
    }

    @Override // X.AbstractC0472g
    public B3.c i() {
        return this.f7710f;
    }

    @Override // X.AbstractC0472g
    public void k() {
        this.f7716l++;
    }

    @Override // X.AbstractC0472g
    public void l() {
        int i5 = this.f7716l;
        if (!(i5 > 0)) {
            C0346d.a0("no pending nested snapshots");
            throw null;
        }
        int i6 = i5 - 1;
        this.f7716l = i6;
        if (i6 != 0 || this.f7717m) {
            return;
        }
        C0987A w4 = w();
        if (w4 != null) {
            if (!(true ^ this.f7717m)) {
                C0346d.b0("Unsupported operation on a snapshot that has been applied");
                throw null;
            }
            A(null);
            int d5 = d();
            Object[] objArr = w4.f11533b;
            long[] jArr = w4.f11532a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i7 = 0;
                while (true) {
                    long j5 = jArr[i7];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i8 = 8 - ((~(i7 - length)) >>> 31);
                        for (int i9 = 0; i9 < i8; i9++) {
                            if ((255 & j5) < 128) {
                                for (D a5 = ((B) objArr[(i7 << 3) + i9]).a(); a5 != null; a5 = a5.f7686b) {
                                    int i10 = a5.f7685a;
                                    if (i10 == d5 || AbstractC1306n.i0(this.f7714j, Integer.valueOf(i10))) {
                                        a5.f7685a = 0;
                                    }
                                }
                            }
                            j5 >>= 8;
                        }
                        if (i8 != 8) {
                            break;
                        }
                    }
                    if (i7 == length) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
        }
        a();
    }

    @Override // X.AbstractC0472g
    public void m() {
        if (this.f7717m || this.f7726c) {
            return;
        }
        u();
    }

    @Override // X.AbstractC0472g
    public void n(B b5) {
        C0987A w4 = w();
        if (w4 == null) {
            int i5 = AbstractC0992F.f11541a;
            w4 = new C0987A();
            A(w4);
        }
        w4.a(b5);
    }

    @Override // X.AbstractC0472g
    public final void o() {
        int length = this.f7715k.length;
        for (int i5 = 0; i5 < length; i5++) {
            n.u(this.f7715k[i5]);
        }
        int i6 = this.f7727d;
        if (i6 >= 0) {
            n.u(i6);
            this.f7727d = -1;
        }
    }

    @Override // X.AbstractC0472g
    public void s(int i5) {
        this.f7711g = i5;
    }

    @Override // X.AbstractC0472g
    public AbstractC0472g t(B3.c cVar) {
        C0470e c0470e;
        if (!(!this.f7726c)) {
            C0346d.a0("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f7717m && this.f7727d < 0) {
            C0346d.b0("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        int d5 = d();
        z(d());
        Object obj = n.f7749b;
        synchronized (obj) {
            int i5 = n.f7751d;
            n.f7751d = i5 + 1;
            n.f7750c = n.f7750c.h(i5);
            c0470e = new C0470e(i5, n.e(e(), d5 + 1, i5), n.l(cVar, f(), true), this);
        }
        if (!this.f7717m && !this.f7726c) {
            int d6 = d();
            synchronized (obj) {
                int i6 = n.f7751d;
                n.f7751d = i6 + 1;
                q(i6);
                n.f7750c = n.f7750c.h(d());
            }
            r(n.e(e(), d6 + 1, d()));
        }
        return c0470e;
    }

    public final void u() {
        z(d());
        if (this.f7717m || this.f7726c) {
            return;
        }
        int d5 = d();
        synchronized (n.f7749b) {
            int i5 = n.f7751d;
            n.f7751d = i5 + 1;
            q(i5);
            n.f7750c = n.f7750c.h(d());
        }
        r(n.e(e(), d5 + 1, d()));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0 A[LOOP:1: B:31:0x00be->B:32:0x00c0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.t v() {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0468c.v():X.t");
    }

    public C0987A w() {
        return this.f7712h;
    }

    @Override // X.AbstractC0472g
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public B3.c f() {
        return this.f7709e;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, X.t] */
    public final t y(int i5, HashMap hashMap, l lVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        l lVar2;
        Object[] objArr;
        long[] jArr;
        l lVar3;
        Object[] objArr2;
        long[] jArr2;
        int i6;
        D s5;
        D d5;
        l g5 = e().h(d()).g(this.f7714j);
        C0987A w4 = w();
        C3.l.c(w4);
        Object[] objArr3 = w4.f11533b;
        long[] jArr3 = w4.f11532a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i7 = 0;
            arrayList4 = null;
            arrayList3 = null;
            while (true) {
                long j5 = jArr3[i7];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i8 = 8;
                    int i9 = 8 - ((~(i7 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j5 & 255) < 128) {
                            B b5 = (B) objArr3[(i7 << 3) + i10];
                            D a5 = b5.a();
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            D s6 = n.s(a5, i5, lVar);
                            if (s6 == null || (s5 = n.s(a5, d(), g5)) == null) {
                                lVar3 = g5;
                            } else {
                                lVar3 = g5;
                                if (s5.f7685a != 1 && !s6.equals(s5)) {
                                    D s7 = n.s(a5, d(), e());
                                    if (s7 == null) {
                                        n.r();
                                        throw null;
                                    }
                                    if (hashMap == null || (d5 = (D) hashMap.get(s6)) == null) {
                                        d5 = b5.d(s5, s6, s7);
                                    }
                                    if (d5 == null) {
                                        return new Object();
                                    }
                                    if (!d5.equals(s7)) {
                                        if (d5.equals(s6)) {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(new o3.j(b5, s6.b()));
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(b5);
                                        } else {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(!d5.equals(s5) ? new o3.j(b5, d5) : new o3.j(b5, s5.b()));
                                        }
                                    }
                                }
                            }
                            i6 = 8;
                        } else {
                            lVar3 = g5;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i6 = i8;
                        }
                        j5 >>= i6;
                        i10++;
                        i8 = i6;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        g5 = lVar3;
                    }
                    lVar2 = g5;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i9 != i8) {
                        break;
                    }
                } else {
                    lVar2 = g5;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i7 == length) {
                    arrayList2 = arrayList4;
                    arrayList = arrayList3;
                    break;
                }
                i7++;
                objArr3 = objArr;
                jArr3 = jArr;
                g5 = lVar2;
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        arrayList3 = arrayList;
        arrayList4 = arrayList2;
        if (arrayList4 != null) {
            u();
            int size = arrayList4.size();
            for (int i11 = 0; i11 < size; i11++) {
                o3.j jVar = (o3.j) arrayList4.get(i11);
                B b6 = (B) jVar.f13145n;
                D d6 = (D) jVar.f13146o;
                d6.f7685a = d();
                synchronized (n.f7749b) {
                    d6.f7686b = b6.a();
                    b6.e(d6);
                }
            }
        }
        if (arrayList3 != null) {
            int size2 = arrayList3.size();
            for (int i12 = 0; i12 < size2; i12++) {
                w4.j((B) arrayList3.get(i12));
            }
            ArrayList arrayList5 = this.f7713i;
            if (arrayList5 != null) {
                arrayList3 = AbstractC1306n.x0(arrayList5, arrayList3);
            }
            this.f7713i = arrayList3;
        }
        return i.f7728c;
    }

    public final void z(int i5) {
        synchronized (n.f7749b) {
            this.f7714j = this.f7714j.h(i5);
        }
    }
}
