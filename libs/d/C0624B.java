package d;

import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import e0.AbstractC0661d;
import e0.C0662e;
import e0.InterfaceC0660c;
import m.C0987A;
import v.AbstractC1557c;
import y0.AbstractC1753f;
import y0.AbstractC1760m;
import z0.AbstractC1798K;
import z0.C1842s;

/* renamed from: d.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0624B extends C3.j implements B3.a {

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f9056v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0624B(int i5, Object obj, Class cls, String str, String str2, int i6, int i7) {
        super(i5, i6, cls, obj, str, str2);
        this.f9056v = i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // B3.a
    public final Object a() {
        e0.r rVar;
        o3.z zVar;
        C0987A c0987a;
        C0987A c0987a2;
        C0662e c0662e;
        C0987A c0987a3;
        int i5;
        Object[] objArr;
        long[] jArr;
        e0.r rVar2;
        int i6;
        C0987A c0987a4;
        Object[] objArr2;
        long[] jArr2;
        C0662e c0662e2;
        C0987A c0987a5;
        e0.r rVar3;
        P.d dVar;
        P.d dVar2;
        C0987A c0987a6;
        C0987A c0987a7;
        C0662e c0662e3;
        C0987A c0987a8;
        int i7;
        P.d dVar3;
        Object[] objArr3;
        long[] jArr3;
        int i8;
        e0.r rVar4;
        o3.z zVar2;
        Object[] objArr4;
        long[] jArr4;
        P.d dVar4;
        P.d dVar5;
        long[] jArr5;
        e0.r rVar5;
        o3.z zVar3;
        e0.r rVar6;
        int i9;
        P.d dVar6;
        ContentCaptureSession a5;
        e0.r rVar7 = e0.r.f9236p;
        o3.z zVar4 = o3.z.f13166a;
        Object obj = this.f1282o;
        switch (this.f9056v) {
            case 0:
                ((C0625C) obj).f();
                return zVar4;
            case 1:
                ((C0625C) obj).f();
                return zVar4;
            case 2:
                C0662e c0662e4 = (C0662e) obj;
                C0987A c0987a9 = c0662e4.f9204e;
                Object[] objArr5 = c0987a9.f11533b;
                long[] jArr6 = c0987a9.f11532a;
                int length = jArr6.length - 2;
                char c5 = 7;
                C0987A c0987a10 = c0662e4.f9202c;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j5 = jArr6[i10];
                        c0987a = c0987a9;
                        if ((((~j5) << c5) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            int i12 = 0;
                            while (i12 < i11) {
                                if ((j5 & 255) < 128) {
                                    Z.n nVar = (Z.n) ((e0.m) objArr5[(i10 << 3) + i12]);
                                    Z.n nVar2 = nVar.f7933n;
                                    objArr4 = objArr5;
                                    if (nVar2.f7945z) {
                                        P.d dVar7 = null;
                                        while (nVar2 != null) {
                                            P.d dVar8 = dVar7;
                                            if (nVar2 instanceof e0.s) {
                                                c0987a10.a((e0.s) nVar2);
                                            } else if ((nVar2.f7935p & 1024) != 0 && (nVar2 instanceof AbstractC1760m)) {
                                                Z.n nVar3 = ((AbstractC1760m) nVar2).f17180B;
                                                jArr5 = jArr6;
                                                int i13 = 0;
                                                while (nVar3 != null) {
                                                    o3.z zVar5 = zVar4;
                                                    if ((nVar3.f7935p & 1024) != 0) {
                                                        i13++;
                                                        if (i13 == 1) {
                                                            rVar6 = rVar7;
                                                            nVar2 = nVar3;
                                                        } else {
                                                            if (dVar8 == null) {
                                                                rVar6 = rVar7;
                                                                i9 = i13;
                                                                dVar6 = new P.d(new Z.n[16]);
                                                            } else {
                                                                rVar6 = rVar7;
                                                                i9 = i13;
                                                                dVar6 = dVar8;
                                                            }
                                                            if (nVar2 != null) {
                                                                dVar6.b(nVar2);
                                                                nVar2 = null;
                                                            }
                                                            dVar6.b(nVar3);
                                                            dVar8 = dVar6;
                                                            i13 = i9;
                                                        }
                                                    } else {
                                                        rVar6 = rVar7;
                                                    }
                                                    nVar3 = nVar3.f7938s;
                                                    zVar4 = zVar5;
                                                    rVar7 = rVar6;
                                                }
                                                rVar5 = rVar7;
                                                zVar3 = zVar4;
                                                if (i13 == 1) {
                                                    dVar7 = dVar8;
                                                    jArr6 = jArr5;
                                                    zVar4 = zVar3;
                                                    rVar7 = rVar5;
                                                }
                                                dVar7 = dVar8;
                                                nVar2 = AbstractC1753f.f(dVar7);
                                                jArr6 = jArr5;
                                                zVar4 = zVar3;
                                                rVar7 = rVar5;
                                            }
                                            rVar5 = rVar7;
                                            zVar3 = zVar4;
                                            jArr5 = jArr6;
                                            dVar7 = dVar8;
                                            nVar2 = AbstractC1753f.f(dVar7);
                                            jArr6 = jArr5;
                                            zVar4 = zVar3;
                                            rVar7 = rVar5;
                                        }
                                        rVar4 = rVar7;
                                        zVar2 = zVar4;
                                        jArr4 = jArr6;
                                        Z.n nVar4 = nVar.f7933n;
                                        if (!nVar4.f7945z) {
                                            throw new IllegalStateException("visitChildren called on an unattached node".toString());
                                        }
                                        P.d dVar9 = new P.d(new Z.n[16]);
                                        Z.n nVar5 = nVar4.f7938s;
                                        if (nVar5 == null) {
                                            AbstractC1753f.b(dVar9, nVar4);
                                        } else {
                                            dVar9.b(nVar5);
                                        }
                                        while (dVar9.l()) {
                                            Z.n nVar6 = (Z.n) dVar9.n(dVar9.f6367p - 1);
                                            if ((nVar6.f7936q & 1024) == 0) {
                                                AbstractC1753f.b(dVar9, nVar6);
                                            } else {
                                                while (true) {
                                                    if (nVar6 == null) {
                                                        break;
                                                    }
                                                    if ((nVar6.f7935p & 1024) != 0) {
                                                        P.d dVar10 = null;
                                                        while (nVar6 != null) {
                                                            if (nVar6 instanceof e0.s) {
                                                                c0987a10.a((e0.s) nVar6);
                                                            } else if ((nVar6.f7935p & 1024) != 0 && (nVar6 instanceof AbstractC1760m)) {
                                                                Z.n nVar7 = ((AbstractC1760m) nVar6).f17180B;
                                                                int i14 = 0;
                                                                while (nVar7 != null) {
                                                                    if ((nVar7.f7935p & 1024) != 0) {
                                                                        i14++;
                                                                        if (i14 == 1) {
                                                                            dVar5 = dVar9;
                                                                            nVar6 = nVar7;
                                                                        } else {
                                                                            if (dVar10 == null) {
                                                                                dVar5 = dVar9;
                                                                                dVar10 = new P.d(new Z.n[16]);
                                                                            } else {
                                                                                dVar5 = dVar9;
                                                                            }
                                                                            if (nVar6 != null) {
                                                                                dVar10.b(nVar6);
                                                                                nVar6 = null;
                                                                            }
                                                                            dVar10.b(nVar7);
                                                                        }
                                                                    } else {
                                                                        dVar5 = dVar9;
                                                                    }
                                                                    nVar7 = nVar7.f7938s;
                                                                    dVar9 = dVar5;
                                                                }
                                                                dVar4 = dVar9;
                                                                if (i14 == 1) {
                                                                    dVar9 = dVar4;
                                                                }
                                                                nVar6 = AbstractC1753f.f(dVar10);
                                                                dVar9 = dVar4;
                                                            }
                                                            dVar4 = dVar9;
                                                            nVar6 = AbstractC1753f.f(dVar10);
                                                            dVar9 = dVar4;
                                                        }
                                                    } else {
                                                        nVar6 = nVar6.f7938s;
                                                        dVar9 = dVar9;
                                                    }
                                                }
                                            }
                                        }
                                        j5 >>= 8;
                                        i12++;
                                        objArr5 = objArr4;
                                        jArr6 = jArr4;
                                        zVar4 = zVar2;
                                        rVar7 = rVar4;
                                    } else {
                                        rVar4 = rVar7;
                                        zVar2 = zVar4;
                                    }
                                } else {
                                    rVar4 = rVar7;
                                    zVar2 = zVar4;
                                    objArr4 = objArr5;
                                }
                                jArr4 = jArr6;
                                j5 >>= 8;
                                i12++;
                                objArr5 = objArr4;
                                jArr6 = jArr4;
                                zVar4 = zVar2;
                                rVar7 = rVar4;
                            }
                            rVar = rVar7;
                            zVar = zVar4;
                            objArr3 = objArr5;
                            jArr3 = jArr6;
                            i8 = 1;
                            if (i11 != 8) {
                            }
                        } else {
                            rVar = rVar7;
                            zVar = zVar4;
                            objArr3 = objArr5;
                            jArr3 = jArr6;
                            i8 = 1;
                        }
                        if (i10 != length) {
                            i10 += i8;
                            c0987a9 = c0987a;
                            objArr5 = objArr3;
                            jArr6 = jArr3;
                            zVar4 = zVar;
                            rVar7 = rVar;
                            c5 = 7;
                        }
                    }
                } else {
                    rVar = rVar7;
                    zVar = zVar4;
                    c0987a = c0987a9;
                }
                c0987a.b();
                C0987A c0987a11 = c0662e4.f9203d;
                Object[] objArr6 = c0987a11.f11533b;
                long[] jArr7 = c0987a11.f11532a;
                int length2 = jArr7.length - 2;
                C0987A c0987a12 = c0662e4.f9205f;
                if (length2 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j6 = jArr7[i15];
                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i16 = 8 - ((~(i15 - length2)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j6 & 255) < 128) {
                                    InterfaceC0660c interfaceC0660c = (InterfaceC0660c) objArr6[(i15 << 3) + i17];
                                    Z.n nVar8 = (Z.n) interfaceC0660c;
                                    objArr2 = objArr6;
                                    Z.n nVar9 = nVar8.f7933n;
                                    jArr2 = jArr7;
                                    if (nVar9.f7945z) {
                                        e0.r rVar8 = rVar;
                                        boolean z4 = false;
                                        boolean z5 = true;
                                        e0.s sVar = null;
                                        P.d dVar11 = null;
                                        while (nVar9 != null) {
                                            e0.r rVar9 = rVar8;
                                            if (nVar9 instanceof e0.s) {
                                                e0.s sVar2 = (e0.s) nVar9;
                                                if (sVar != null) {
                                                    z4 = true;
                                                }
                                                if (c0987a10.c(sVar2)) {
                                                    c0987a12.a(sVar2);
                                                    z5 = false;
                                                }
                                                c0987a6 = c0987a11;
                                                sVar = sVar2;
                                            } else if ((nVar9.f7935p & 1024) == 0 || !(nVar9 instanceof AbstractC1760m)) {
                                                c0987a6 = c0987a11;
                                            } else {
                                                Z.n nVar10 = ((AbstractC1760m) nVar9).f17180B;
                                                c0987a7 = c0987a;
                                                int i18 = 0;
                                                while (nVar10 != null) {
                                                    C0662e c0662e5 = c0662e4;
                                                    if ((nVar10.f7935p & 1024) != 0) {
                                                        i18++;
                                                        if (i18 == 1) {
                                                            c0987a8 = c0987a11;
                                                            nVar9 = nVar10;
                                                        } else {
                                                            if (dVar11 == null) {
                                                                c0987a8 = c0987a11;
                                                                i7 = i18;
                                                                dVar3 = new P.d(new Z.n[16]);
                                                            } else {
                                                                c0987a8 = c0987a11;
                                                                i7 = i18;
                                                                dVar3 = dVar11;
                                                            }
                                                            if (nVar9 != null) {
                                                                dVar3.b(nVar9);
                                                                nVar9 = null;
                                                            }
                                                            dVar3.b(nVar10);
                                                            dVar11 = dVar3;
                                                            i18 = i7;
                                                        }
                                                    } else {
                                                        c0987a8 = c0987a11;
                                                    }
                                                    nVar10 = nVar10.f7938s;
                                                    c0662e4 = c0662e5;
                                                    c0987a11 = c0987a8;
                                                }
                                                c0987a6 = c0987a11;
                                                c0662e3 = c0662e4;
                                                if (i18 == 1) {
                                                    rVar8 = rVar9;
                                                    c0987a = c0987a7;
                                                    c0662e4 = c0662e3;
                                                    c0987a11 = c0987a6;
                                                }
                                                nVar9 = AbstractC1753f.f(dVar11);
                                                rVar8 = rVar9;
                                                c0987a = c0987a7;
                                                c0662e4 = c0662e3;
                                                c0987a11 = c0987a6;
                                            }
                                            c0662e3 = c0662e4;
                                            c0987a7 = c0987a;
                                            nVar9 = AbstractC1753f.f(dVar11);
                                            rVar8 = rVar9;
                                            c0987a = c0987a7;
                                            c0662e4 = c0662e3;
                                            c0987a11 = c0987a6;
                                        }
                                        c0987a4 = c0987a11;
                                        rVar3 = rVar8;
                                        c0662e2 = c0662e4;
                                        c0987a5 = c0987a;
                                        Z.n nVar11 = nVar8.f7933n;
                                        if (!nVar11.f7945z) {
                                            throw new IllegalStateException("visitChildren called on an unattached node".toString());
                                        }
                                        P.d dVar12 = new P.d(new Z.n[16]);
                                        Z.n nVar12 = nVar11.f7938s;
                                        if (nVar12 == null) {
                                            AbstractC1753f.b(dVar12, nVar11);
                                        } else {
                                            dVar12.b(nVar12);
                                        }
                                        while (dVar12.l()) {
                                            Z.n nVar13 = (Z.n) dVar12.n(dVar12.f6367p - 1);
                                            if ((nVar13.f7936q & 1024) == 0) {
                                                AbstractC1753f.b(dVar12, nVar13);
                                            } else {
                                                while (nVar13 != null) {
                                                    if ((nVar13.f7935p & 1024) != 0) {
                                                        P.d dVar13 = null;
                                                        while (nVar13 != null) {
                                                            if (nVar13 instanceof e0.s) {
                                                                e0.s sVar3 = (e0.s) nVar13;
                                                                if (sVar != null) {
                                                                    z4 = true;
                                                                }
                                                                if (c0987a10.c(sVar3)) {
                                                                    c0987a12.a(sVar3);
                                                                    z5 = false;
                                                                }
                                                                sVar = sVar3;
                                                            } else if ((nVar13.f7935p & 1024) != 0 && (nVar13 instanceof AbstractC1760m)) {
                                                                Z.n nVar14 = ((AbstractC1760m) nVar13).f17180B;
                                                                int i19 = 0;
                                                                while (nVar14 != null) {
                                                                    if ((nVar14.f7935p & 1024) != 0) {
                                                                        i19++;
                                                                        if (i19 == 1) {
                                                                            dVar2 = dVar12;
                                                                            nVar13 = nVar14;
                                                                        } else {
                                                                            if (dVar13 == null) {
                                                                                dVar2 = dVar12;
                                                                                dVar13 = new P.d(new Z.n[16]);
                                                                            } else {
                                                                                dVar2 = dVar12;
                                                                            }
                                                                            if (nVar13 != null) {
                                                                                dVar13.b(nVar13);
                                                                                nVar13 = null;
                                                                            }
                                                                            dVar13.b(nVar14);
                                                                            nVar14 = nVar14.f7938s;
                                                                            dVar12 = dVar2;
                                                                        }
                                                                    } else {
                                                                        dVar2 = dVar12;
                                                                    }
                                                                    nVar14 = nVar14.f7938s;
                                                                    dVar12 = dVar2;
                                                                }
                                                                dVar = dVar12;
                                                                if (i19 == 1) {
                                                                    dVar12 = dVar;
                                                                }
                                                                nVar13 = AbstractC1753f.f(dVar13);
                                                                dVar12 = dVar;
                                                            }
                                                            dVar = dVar12;
                                                            nVar13 = AbstractC1753f.f(dVar13);
                                                            dVar12 = dVar;
                                                        }
                                                    } else {
                                                        nVar13 = nVar13.f7938s;
                                                        dVar12 = dVar12;
                                                    }
                                                }
                                            }
                                            dVar12 = dVar12;
                                        }
                                        if (z5) {
                                            interfaceC0660c.U(z4 ? AbstractC0661d.o(interfaceC0660c) : sVar != null ? sVar.Q0() : rVar3);
                                        }
                                        j6 >>= 8;
                                        i17++;
                                        objArr6 = objArr2;
                                        jArr7 = jArr2;
                                        rVar = rVar3;
                                        c0987a = c0987a5;
                                        c0662e4 = c0662e2;
                                        c0987a11 = c0987a4;
                                    } else {
                                        e0.r rVar10 = rVar;
                                        interfaceC0660c.U(rVar10);
                                        c0987a4 = c0987a11;
                                        rVar3 = rVar10;
                                        c0662e2 = c0662e4;
                                        c0987a5 = c0987a;
                                    }
                                } else {
                                    c0987a4 = c0987a11;
                                    objArr2 = objArr6;
                                    jArr2 = jArr7;
                                    c0662e2 = c0662e4;
                                    c0987a5 = c0987a;
                                    rVar3 = rVar;
                                }
                                j6 >>= 8;
                                i17++;
                                objArr6 = objArr2;
                                jArr7 = jArr2;
                                rVar = rVar3;
                                c0987a = c0987a5;
                                c0662e4 = c0662e2;
                                c0987a11 = c0987a4;
                            }
                            c0987a2 = c0987a11;
                            objArr = objArr6;
                            jArr = jArr7;
                            c0662e = c0662e4;
                            c0987a3 = c0987a;
                            rVar2 = rVar;
                            i6 = 1;
                            if (i16 != 8) {
                            }
                        } else {
                            c0987a2 = c0987a11;
                            objArr = objArr6;
                            jArr = jArr7;
                            c0662e = c0662e4;
                            c0987a3 = c0987a;
                            rVar2 = rVar;
                            i6 = 1;
                        }
                        if (i15 != length2) {
                            i15 += i6;
                            objArr6 = objArr;
                            jArr7 = jArr;
                            rVar = rVar2;
                            c0987a = c0987a3;
                            c0662e4 = c0662e;
                            c0987a11 = c0987a2;
                        }
                    }
                } else {
                    c0987a2 = c0987a11;
                    c0662e = c0662e4;
                    c0987a3 = c0987a;
                }
                c0987a2.b();
                Object[] objArr7 = c0987a10.f11533b;
                long[] jArr8 = c0987a10.f11532a;
                int length3 = jArr8.length - 2;
                if (length3 >= 0) {
                    int i20 = 0;
                    while (true) {
                        long j7 = jArr8[i20];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i21 = 8 - ((~(i20 - length3)) >>> 31);
                            for (int i22 = 0; i22 < i21; i22++) {
                                if ((j7 & 255) < 128) {
                                    e0.s sVar4 = (e0.s) objArr7[(i20 << 3) + i22];
                                    if (sVar4.f7945z) {
                                        e0.r Q02 = sVar4.Q0();
                                        sVar4.T0();
                                        if (Q02 != sVar4.Q0() || c0987a12.c(sVar4)) {
                                            AbstractC0661d.A(sVar4);
                                        }
                                    }
                                }
                                j7 >>= 8;
                            }
                            i5 = 1;
                            if (i21 != 8) {
                            }
                        } else {
                            i5 = 1;
                        }
                        if (i20 != length3) {
                            i20 += i5;
                        }
                    }
                }
                c0987a10.b();
                c0987a12.b();
                c0662e.f9201b.a();
                if (!c0987a3.g()) {
                    e3.d.Y("Unprocessed FocusProperties nodes");
                    throw null;
                }
                if (!c0987a2.g()) {
                    e3.d.Y("Unprocessed FocusEvent nodes");
                    throw null;
                }
                if (c0987a10.g()) {
                    return zVar;
                }
                e3.d.Y("Unprocessed FocusTarget nodes");
                throw null;
            case 3:
                androidx.compose.ui.focus.b bVar = (androidx.compose.ui.focus.b) obj;
                if (bVar.f8451f.Q0() == rVar7) {
                    bVar.f8448c.a();
                }
                return zVar4;
            case 4:
                View view = (View) obj;
                int i23 = AbstractC1798K.f17380b;
                int i24 = Build.VERSION.SDK_INT;
                if (i24 >= 30) {
                    C0.g.a(view, 1);
                }
                if (i24 < 29 || (a5 = C0.f.a(view)) == null) {
                    return null;
                }
                return new C0.d(a5, view);
            case AbstractC1557c.f15657f /* 5 */:
                C1842s c1842s = (C1842s) obj;
                if (c1842s.isFocused() || c1842s.hasFocus()) {
                    c1842s.clearFocus();
                }
                return zVar4;
            default:
                return ((C1842s) obj).y();
        }
    }
}
