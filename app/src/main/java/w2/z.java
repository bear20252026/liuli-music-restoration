/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】w2.z
 */
package w2;

import B2.C0045i;
import Q1.C0439k;
import Q1.K;
import android.util.SparseArray;
import com.liuli.music.data.CacheRepo;

/* loaded from: classes.dex */
public final class z implements Q1.o {

    /* renamed from: e, reason: collision with root package name */
    public boolean f16514e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f16515f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f16516g;

    /* renamed from: h, reason: collision with root package name */
    public long f16517h;

    /* renamed from: i, reason: collision with root package name */
    public V1.a f16518i;

    /* renamed from: j, reason: collision with root package name */
    public Q1.q f16519j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f16520k;

    /* renamed from: a, reason: collision with root package name */
    public final x1.w f16510a = new x1.w(0);

    /* renamed from: c, reason: collision with root package name */
    public final x1.r f16512c = new x1.r(4096);

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f16511b = new SparseArray();

    /* renamed from: d, reason: collision with root package name */
    public final x f16513d = new x();

    @Override // Q1.o
    public final void a() {
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        long j7;
        x1.w wVar = this.f16510a;
        synchronized (wVar) {
            j7 = wVar.f16717b;
        }
        boolean z4 = j7 == -9223372036854775807L;
        if (!z4) {
            long d5 = wVar.d();
            z4 = (d5 == -9223372036854775807L || d5 == 0 || d5 == j6) ? false : true;
        }
        if (z4) {
            wVar.e(j6);
        }
        V1.a aVar = this.f16518i;
        if (aVar != null) {
            aVar.d(j6);
        }
        int i5 = 0;
        while (true) {
            SparseArray sparseArray = this.f16511b;
            if (i5 >= sparseArray.size()) {
                return;
            }
            y yVar = (y) sparseArray.valueAt(i5);
            yVar.f16508f = false;
            yVar.f16503a.a();
            i5++;
        }
    }

    @Override // Q1.o
    public final boolean e(Q1.p pVar) {
        byte[] bArr = new byte[14];
        C0439k c0439k = (C0439k) pVar;
        c0439k.i(bArr, 0, 14, false);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        c0439k.k(bArr[13] & 7, false);
        c0439k.i(bArr, 0, 3, false);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object, j3.D, Q1.h] */
    @Override // Q1.o
    public final int i(Q1.p pVar, Q1.s sVar) {
        int i5;
        long j5;
        InterfaceC1677h interfaceC1677h;
        long j6;
        long j7;
        x1.c.j(this.f16519j);
        long j8 = ((C0439k) pVar).f6621p;
        int i6 = (j8 > (-1L) ? 1 : (j8 == (-1L) ? 0 : -1));
        int i7 = 1;
        x xVar = this.f16513d;
        if (i6 != 0 && !xVar.f16497c) {
            boolean z4 = xVar.f16499e;
            x1.r rVar = xVar.f16496b;
            if (!z4) {
                C0439k c0439k = (C0439k) pVar;
                long j9 = c0439k.f6621p;
                int min = (int) Math.min(20000L, j9);
                long j10 = j9 - min;
                if (c0439k.f6622q != j10) {
                    sVar.f6637a = j10;
                } else {
                    rVar.D(min);
                    c0439k.f6624s = 0;
                    c0439k.i(rVar.f16706a, 0, min, false);
                    int i8 = rVar.f16707b;
                    int i9 = rVar.f16708c - 4;
                    while (true) {
                        if (i9 < i8) {
                            j7 = -9223372036854775807L;
                            break;
                        }
                        if (x.b(rVar.f16706a, i9) == 442) {
                            rVar.G(i9 + 4);
                            j7 = x.c(rVar);
                            if (j7 != -9223372036854775807L) {
                                break;
                            }
                        }
                        i9--;
                    }
                    xVar.f16501g = j7;
                    xVar.f16499e = true;
                    i7 = 0;
                }
            } else {
                if (xVar.f16501g == -9223372036854775807L) {
                    xVar.a((C0439k) pVar);
                    return 0;
                }
                if (xVar.f16498d) {
                    long j11 = xVar.f16500f;
                    if (j11 == -9223372036854775807L) {
                        xVar.a((C0439k) pVar);
                        return 0;
                    }
                    x1.w wVar = xVar.f16495a;
                    xVar.f16502h = wVar.c(xVar.f16501g) - wVar.b(j11);
                    xVar.a((C0439k) pVar);
                    return 0;
                }
                C0439k c0439k2 = (C0439k) pVar;
                int min2 = (int) Math.min(20000L, c0439k2.f6621p);
                long j12 = 0;
                if (c0439k2.f6622q != j12) {
                    sVar.f6637a = j12;
                } else {
                    rVar.D(min2);
                    c0439k2.f6624s = 0;
                    c0439k2.i(rVar.f16706a, 0, min2, false);
                    int i10 = rVar.f16707b;
                    int i11 = rVar.f16708c;
                    while (true) {
                        if (i10 >= i11 - 3) {
                            j6 = -9223372036854775807L;
                            break;
                        }
                        if (x.b(rVar.f16706a, i10) == 442) {
                            rVar.G(i10 + 4);
                            j6 = x.c(rVar);
                            if (j6 != -9223372036854775807L) {
                                break;
                            }
                        }
                        i10++;
                    }
                    xVar.f16500f = j6;
                    xVar.f16498d = true;
                    i7 = 0;
                }
            }
            return i7;
        }
        if (this.f16520k) {
            i5 = i6;
            j5 = j8;
        } else {
            this.f16520k = true;
            long j13 = xVar.f16502h;
            if (j13 != -9223372036854775807L) {
                C0045i c0045i = new C0045i(18);
                x1.w wVar2 = xVar.f16495a;
                ?? obj = new Object();
                obj.f10393n = wVar2;
                obj.f10394o = new x1.r();
                i5 = i6;
                j5 = j8;
                V1.a aVar = new V1.a(c0045i, obj, j13, j13 + 1, 0L, j8, 188L, 1000);
                this.f16518i = aVar;
                this.f16519j.K(aVar.f7331a);
            } else {
                i5 = i6;
                j5 = j8;
                this.f16519j.K(new Q1.t(j13));
            }
        }
        V1.a aVar2 = this.f16518i;
        if (aVar2 != null && aVar2.f7333c != null) {
            return aVar2.b((C0439k) pVar, sVar);
        }
        C0439k c0439k3 = (C0439k) pVar;
        c0439k3.f6624s = 0;
        long j14 = i5 != 0 ? j5 - c0439k3.j() : -1L;
        if (j14 != -1 && j14 < 4) {
            return -1;
        }
        x1.r rVar2 = this.f16512c;
        if (!c0439k3.i(rVar2.f16706a, 0, 4, true)) {
            return -1;
        }
        rVar2.G(0);
        int g5 = rVar2.g();
        if (g5 == 441) {
            return -1;
        }
        if (g5 == 442) {
            c0439k3.i(rVar2.f16706a, 0, 10, false);
            rVar2.G(9);
            c0439k3.f((rVar2.u() & 7) + 14);
            return 0;
        }
        if (g5 == 443) {
            c0439k3.i(rVar2.f16706a, 0, 2, false);
            rVar2.G(0);
            c0439k3.f(rVar2.A() + 6);
            return 0;
        }
        if (((g5 & (-256)) >> 8) != 1) {
            c0439k3.f(1);
            return 0;
        }
        int i12 = g5 & 255;
        SparseArray sparseArray = this.f16511b;
        y yVar = (y) sparseArray.get(i12);
        if (!this.f16514e) {
            if (yVar == null) {
                if (i12 == 189) {
                    interfaceC1677h = new C1671b();
                    this.f16515f = true;
                    this.f16517h = c0439k3.f6622q;
                } else if ((g5 & 224) == 192) {
                    interfaceC1677h = new t(null, 0);
                    this.f16515f = true;
                    this.f16517h = c0439k3.f6622q;
                } else if ((g5 & 240) == 224) {
                    interfaceC1677h = new j(null);
                    this.f16516g = true;
                    this.f16517h = c0439k3.f6622q;
                } else {
                    interfaceC1677h = null;
                }
                if (interfaceC1677h != null) {
                    interfaceC1677h.e(this.f16519j, new C1668G(i12, 256));
                    yVar = new y(interfaceC1677h, this.f16510a);
                    sparseArray.put(i12, yVar);
                }
            }
            if (c0439k3.f6622q > ((this.f16515f && this.f16516g) ? this.f16517h + 8192 : CacheRepo.MB)) {
                this.f16514e = true;
                this.f16519j.k();
            }
        }
        c0439k3.i(rVar2.f16706a, 0, 2, false);
        rVar2.G(0);
        int A4 = rVar2.A() + 6;
        if (yVar == null) {
            c0439k3.f(A4);
        } else {
            rVar2.D(A4);
            c0439k3.a(rVar2.f16706a, 0, A4, false);
            rVar2.G(6);
            K k5 = yVar.f16505c;
            rVar2.e(k5.f6545d, 0, 3);
            k5.q(0);
            k5.t(8);
            yVar.f16506d = k5.h();
            yVar.f16507e = k5.h();
            k5.t(6);
            rVar2.e(k5.f6545d, 0, k5.i(8));
            k5.q(0);
            yVar.f16509g = 0L;
            if (yVar.f16506d) {
                k5.t(4);
                k5.t(1);
                k5.t(1);
                long i13 = (k5.i(3) << 30) | (k5.i(15) << 15) | k5.i(15);
                k5.t(1);
                boolean z5 = yVar.f16508f;
                x1.w wVar3 = yVar.f16504b;
                if (!z5 && yVar.f16507e) {
                    k5.t(4);
                    k5.t(1);
                    k5.t(1);
                    k5.t(1);
                    wVar3.b((k5.i(3) << 30) | (k5.i(15) << 15) | k5.i(15));
                    yVar.f16508f = true;
                }
                yVar.f16509g = wVar3.b(i13);
            }
            long j15 = yVar.f16509g;
            InterfaceC1677h interfaceC1677h2 = yVar.f16503a;
            interfaceC1677h2.f(j15, 4);
            interfaceC1677h2.c(rVar2);
            interfaceC1677h2.d(false);
            rVar2.F(rVar2.f16706a.length);
        }
        return 0;
    }

    @Override // Q1.o
    public final void m(Q1.q qVar) {
        this.f16519j = qVar;
    }
}
