package h1;

import K1.C0307m;
import N.C0349e0;
import N.C0351f0;
import Q1.C0439k;
import android.R;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import e4.AbstractC0691c;
import f0.C0699c;
import f0.C0702f;
import j3.C0853D;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import m.AbstractC1008m;
import m.C1007l;
import n.AbstractC1140a;
import o.AbstractC1186Z;
import o.C1175N;
import p.AbstractC1244d;
import p.C1235D;
import p.C1272x;
import p.F0;
import p.InterfaceC1234C;
import p.InterfaceC1260l;
import p.InterfaceC1267s;
import p3.AbstractC1306n;
import s.A0;
import t.C1496a;
import t0.C1499b;
import u1.C1522i;
import v.AbstractC1557c;
import x.C1682C;
import x.InterfaceC1711l;
import y.C1745j;
import z0.C1842s;

/* renamed from: h1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0792h implements InterfaceC1267s, F0, InterfaceC1711l {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9925n;

    /* renamed from: o, reason: collision with root package name */
    public Object f9926o;

    public /* synthetic */ C0792h(int i5, Object obj) {
        this.f9925n = i5;
        this.f9926o = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:395:0x015b, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x03e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList s(h1.C0792h r38, java.lang.String r39) {
        /*
            Method dump skipped, instructions count: 1796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.C0792h.s(h1.h, java.lang.String):java.util.ArrayList");
    }

    @Override // x.InterfaceC1711l
    public int a() {
        return ((y.D) this.f9926o).l();
    }

    @Override // p.F0, p.D0
    public boolean b() {
        ((D2.a) this.f9926o).getClass();
        return false;
    }

    @Override // p.D0
    public long c(p.r rVar, p.r rVar2, p.r rVar3) {
        return ((D2.a) this.f9926o).c(rVar, rVar2, rVar3);
    }

    @Override // x.InterfaceC1711l
    public void d(int i5, int i6) {
        y.D d5 = (y.D) this.f9926o;
        C0307m c0307m = d5.f16795c;
        ((C0351f0) c0307m.f4578c).k(i5);
        ((C1682C) c0307m.f4581f).a(i5);
        ((C0349e0) c0307m.f4579d).k(i6 / d5.n());
        c0307m.f4580e = null;
        y0.D d6 = (y0.D) d5.f16815w.getValue();
        if (d6 != null) {
            d6.k();
        }
    }

    @Override // p.D0
    public p.r e(p.r rVar, p.r rVar2, p.r rVar3) {
        return ((D2.a) this.f9926o).e(rVar, rVar2, rVar3);
    }

    @Override // p.D0
    public p.r f(long j5, p.r rVar, p.r rVar2, p.r rVar3) {
        return ((D2.a) this.f9926o).f(j5, rVar, rVar2, rVar3);
    }

    @Override // p.D0
    public p.r g(long j5, p.r rVar, p.r rVar2, p.r rVar3) {
        return ((D2.a) this.f9926o).g(j5, rVar, rVar2, rVar3);
    }

    @Override // p.InterfaceC1267s
    public InterfaceC1234C get(int i5) {
        switch (this.f9925n) {
            case AbstractC1557c.f15654c /* 9 */:
                return (C1235D) this.f9926o;
            default:
                return (InterfaceC1234C) this.f9926o;
        }
    }

    @Override // x.InterfaceC1711l
    public int h() {
        return ((y.D) this.f9926o).f16797e;
    }

    @Override // x.InterfaceC1711l
    public int i() {
        return ((C1745j) AbstractC1306n.t0(((y.D) this.f9926o).k().f16922a)).f16874a;
    }

    @Override // x.InterfaceC1711l
    public float k(int i5) {
        Object obj;
        y.D d5 = (y.D) this.f9926o;
        List list = d5.k().f16922a;
        int size = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i6);
            if (((C1745j) obj).f16874a == i5) {
                break;
            }
            i6++;
        }
        if (((C1745j) obj) != null) {
            return r4.f16886m;
        }
        return ((i5 - d5.j()) * (((y.x) d5.f16807o.getValue()).f16924c + d5.m())) - (((C0349e0) d5.f16795c.f4579d).j() * d5.n());
    }

    @Override // x.InterfaceC1711l
    public int m() {
        return ((y.D) this.f9926o).f16796d;
    }

    public Object n(A0 a02, Float f5, Float f6, t.c cVar, t.f fVar) {
        switch (this.f9925n) {
            case 13:
                Object a5 = t.k.a(a02, f5.floatValue(), AbstractC1244d.b(0.0f, f6.floatValue(), 28), (C1272x) this.f9926o, cVar, fVar);
                return a5 == t3.a.f14864n ? a5 : (C1496a) a5;
            default:
                float floatValue = f5.floatValue();
                float floatValue2 = f6.floatValue();
                Object b5 = t.k.b(a02, Math.signum(floatValue2) * Math.abs(floatValue), floatValue, AbstractC1244d.b(0.0f, floatValue2, 28), (InterfaceC1260l) this.f9926o, cVar, fVar);
                return b5 == t3.a.f14864n ? b5 : (C1496a) b5;
        }
    }

    public void o(int i5, int i6, C0439k c0439k) {
        i2.c cVar;
        i2.c cVar2;
        i2.c cVar3;
        long j5;
        int i7;
        int i8;
        int i9;
        i2.d dVar = (i2.d) this.f9926o;
        SparseArray sparseArray = dVar.f10094c;
        int i10 = 4;
        int i11 = 0;
        int i12 = 1;
        if (i5 != 161 && i5 != 163) {
            if (i5 == 165) {
                if (dVar.I != 2) {
                    return;
                }
                i2.c cVar4 = (i2.c) sparseArray.get(dVar.f10078O);
                if (dVar.f10081R != 4 || !"V_VP9".equals(cVar4.f10035b)) {
                    c0439k.f(i6);
                    return;
                }
                x1.r rVar = dVar.f10109p;
                rVar.D(i6);
                c0439k.a(rVar.f16706a, 0, i6, false);
                return;
            }
            if (i5 == 16877) {
                dVar.g(i5);
                i2.c cVar5 = dVar.f10116w;
                int i13 = cVar5.f10040g;
                if (i13 != 1685485123 && i13 != 1685480259) {
                    c0439k.f(i6);
                    return;
                }
                byte[] bArr = new byte[i6];
                cVar5.f10022O = bArr;
                c0439k.a(bArr, 0, i6, false);
                return;
            }
            if (i5 == 16981) {
                dVar.g(i5);
                i2.c cVar6 = dVar.f10116w;
                byte[] bArr2 = new byte[i6];
                cVar6.f10042i = bArr2;
                c0439k.a(bArr2, 0, i6, false);
                return;
            }
            if (i5 == 18402) {
                byte[] bArr3 = new byte[i6];
                c0439k.a(bArr3, 0, i6, false);
                dVar.g(i5);
                dVar.f10116w.f10043j = new Q1.H(1, 0, 0, bArr3);
                return;
            }
            if (i5 == 21419) {
                x1.r rVar2 = dVar.f10104k;
                Arrays.fill(rVar2.f16706a, (byte) 0);
                c0439k.a(rVar2.f16706a, 4 - i6, i6, false);
                rVar2.G(0);
                dVar.f10118y = (int) rVar2.w();
                return;
            }
            if (i5 == 25506) {
                dVar.g(i5);
                i2.c cVar7 = dVar.f10116w;
                byte[] bArr4 = new byte[i6];
                cVar7.f10044k = bArr4;
                c0439k.a(bArr4, 0, i6, false);
                return;
            }
            if (i5 != 30322) {
                throw u1.N.a(null, "Unexpected id: " + i5);
            }
            dVar.g(i5);
            i2.c cVar8 = dVar.f10116w;
            byte[] bArr5 = new byte[i6];
            cVar8.f10056w = bArr5;
            c0439k.a(bArr5, 0, i6, false);
            return;
        }
        int i14 = dVar.I;
        x1.r rVar3 = dVar.f10102i;
        if (i14 == 0) {
            i2.e eVar = dVar.f10092b;
            dVar.f10078O = (int) eVar.c(c0439k, false, true, 8);
            dVar.f10079P = eVar.f10123c;
            dVar.f10074K = -9223372036854775807L;
            dVar.I = 1;
            rVar3.D(0);
        }
        i2.c cVar9 = (i2.c) sparseArray.get(dVar.f10078O);
        if (cVar9 == null) {
            c0439k.f(i6 - dVar.f10079P);
            dVar.I = 0;
            return;
        }
        cVar9.f10032Y.getClass();
        if (dVar.I == 1) {
            dVar.k(c0439k, 3);
            int i15 = (rVar3.f16706a[2] & 6) >> 1;
            byte b5 = 255;
            if (i15 == 0) {
                dVar.f10076M = 1;
                int[] iArr = dVar.f10077N;
                if (iArr == null) {
                    iArr = new int[1];
                } else if (iArr.length < 1) {
                    iArr = new int[Math.max(iArr.length * 2, 1)];
                }
                dVar.f10077N = iArr;
                iArr[0] = (i6 - dVar.f10079P) - 3;
            } else {
                dVar.k(c0439k, 4);
                int i16 = (rVar3.f16706a[3] & 255) + 1;
                dVar.f10076M = i16;
                int[] iArr2 = dVar.f10077N;
                if (iArr2 == null) {
                    iArr2 = new int[i16];
                } else if (iArr2.length < i16) {
                    iArr2 = new int[Math.max(iArr2.length * 2, i16)];
                }
                dVar.f10077N = iArr2;
                if (i15 == 2) {
                    int i17 = (i6 - dVar.f10079P) - 4;
                    int i18 = dVar.f10076M;
                    Arrays.fill(iArr2, 0, i18, i17 / i18);
                } else {
                    if (i15 != 1) {
                        if (i15 != 3) {
                            throw u1.N.a(null, "Unexpected lacing value: " + i15);
                        }
                        int i19 = 0;
                        int i20 = 0;
                        while (true) {
                            int i21 = dVar.f10076M - i12;
                            if (i19 >= i21) {
                                cVar2 = cVar9;
                                dVar.f10077N[i21] = ((i6 - dVar.f10079P) - i10) - i20;
                                break;
                            }
                            dVar.f10077N[i19] = i11;
                            int i22 = i10 + 1;
                            dVar.k(c0439k, i22);
                            if (rVar3.f16706a[i10] == 0) {
                                throw u1.N.a(null, "No valid varint length mask found");
                            }
                            int i23 = i11;
                            while (true) {
                                if (i23 >= 8) {
                                    cVar3 = cVar9;
                                    j5 = 0;
                                    i10 = i22;
                                    break;
                                }
                                int i24 = i12 << (7 - i23);
                                if ((rVar3.f16706a[i10] & i24) != 0) {
                                    int i25 = i22 + i23;
                                    dVar.k(c0439k, i25);
                                    i2.c cVar10 = cVar9;
                                    j5 = rVar3.f16706a[i10] & b5 & (~i24);
                                    while (i22 < i25) {
                                        j5 = (j5 << 8) | (rVar3.f16706a[i22] & 255);
                                        i22++;
                                        cVar10 = cVar10;
                                    }
                                    cVar3 = cVar10;
                                    if (i19 > 0) {
                                        j5 -= (1 << ((i23 * 7) + 6)) - 1;
                                    }
                                    i10 = i25;
                                } else {
                                    i23++;
                                    b5 = 255;
                                    i12 = 1;
                                }
                            }
                            if (j5 < -2147483648L || j5 > 2147483647L) {
                                break;
                            }
                            int i26 = (int) j5;
                            int[] iArr3 = dVar.f10077N;
                            if (i19 != 0) {
                                i26 += iArr3[i19 - 1];
                            }
                            iArr3[i19] = i26;
                            i20 += i26;
                            i19++;
                            cVar9 = cVar3;
                            b5 = 255;
                            i11 = 0;
                            i12 = 1;
                        }
                        throw u1.N.a(null, "EBML lacing sample size out of range.");
                    }
                    int i27 = 0;
                    int i28 = 0;
                    while (true) {
                        i7 = dVar.f10076M - 1;
                        if (i27 >= i7) {
                            break;
                        }
                        dVar.f10077N[i27] = 0;
                        while (true) {
                            i8 = i10 + 1;
                            dVar.k(c0439k, i8);
                            int i29 = rVar3.f16706a[i10] & 255;
                            int[] iArr4 = dVar.f10077N;
                            i9 = iArr4[i27] + i29;
                            iArr4[i27] = i9;
                            if (i29 != 255) {
                                break;
                            } else {
                                i10 = i8;
                            }
                        }
                        i28 += i9;
                        i27++;
                        i10 = i8;
                    }
                    dVar.f10077N[i7] = ((i6 - dVar.f10079P) - i10) - i28;
                }
            }
            cVar2 = cVar9;
            byte[] bArr6 = rVar3.f16706a;
            dVar.f10073J = dVar.n((bArr6[1] & 255) | (bArr6[0] << 8)) + dVar.f10069D;
            cVar = cVar2;
            dVar.f10080Q = (cVar.f10037d == 2 || (i5 == 163 && (rVar3.f16706a[2] & 128) == 128)) ? 1 : 0;
            dVar.I = 2;
            dVar.f10075L = 0;
        } else {
            cVar = cVar9;
        }
        if (i5 == 163) {
            while (true) {
                int i30 = dVar.f10075L;
                if (i30 >= dVar.f10076M) {
                    dVar.I = 0;
                    return;
                }
                dVar.h(cVar, ((dVar.f10075L * cVar.f10038e) / 1000) + dVar.f10073J, dVar.f10080Q, dVar.o(c0439k, cVar, dVar.f10077N[i30], false), 0);
                dVar.f10075L++;
                cVar = cVar;
            }
        } else {
            i2.c cVar11 = cVar;
            while (true) {
                int i31 = dVar.f10075L;
                if (i31 >= dVar.f10076M) {
                    return;
                }
                int[] iArr5 = dVar.f10077N;
                iArr5[i31] = dVar.o(c0439k, cVar11, iArr5[i31], true);
                dVar.f10075L++;
            }
        }
    }

    public void p() {
        View view = (View) this.f9926o;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void q(float f5, float f6, float f7, float f8) {
        B2.C c5 = (B2.C) this.f9926o;
        g0.r I = c5.I();
        long i5 = AbstractC0691c.i(C0702f.d(c5.P()) - (f7 + f5), C0702f.b(c5.P()) - (f8 + f6));
        if (C0702f.d(i5) < 0.0f || C0702f.b(i5) < 0.0f) {
            throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
        }
        c5.b0(i5);
        I.j(f5, f6);
    }

    public void r(long j5, int i5) {
        i2.d dVar = (i2.d) this.f9926o;
        dVar.getClass();
        if (i5 == 20529) {
            if (j5 == 0) {
                return;
            }
            throw u1.N.a(null, "ContentEncodingOrder " + j5 + " not supported");
        }
        if (i5 == 20530) {
            if (j5 == 1) {
                return;
            }
            throw u1.N.a(null, "ContentEncodingScope " + j5 + " not supported");
        }
        switch (i5) {
            case 131:
                dVar.g(i5);
                dVar.f10116w.f10037d = (int) j5;
                return;
            case 136:
                dVar.g(i5);
                dVar.f10116w.f10030W = j5 == 1;
                return;
            case 155:
                dVar.f10074K = dVar.n(j5);
                return;
            case 159:
                dVar.g(i5);
                dVar.f10116w.f10023P = (int) j5;
                return;
            case 176:
                dVar.g(i5);
                dVar.f10116w.f10046m = (int) j5;
                return;
            case 179:
                dVar.c(i5);
                dVar.f10070E.a(dVar.n(j5));
                return;
            case 186:
                dVar.g(i5);
                dVar.f10116w.f10047n = (int) j5;
                return;
            case 215:
                dVar.g(i5);
                dVar.f10116w.f10036c = (int) j5;
                return;
            case 231:
                dVar.f10069D = dVar.n(j5);
                return;
            case 238:
                dVar.f10081R = (int) j5;
                return;
            case 241:
                if (dVar.f10072G) {
                    return;
                }
                dVar.c(i5);
                dVar.f10071F.a(j5);
                dVar.f10072G = true;
                return;
            case 251:
                dVar.f10082S = true;
                return;
            case 16871:
                dVar.g(i5);
                dVar.f10116w.f10040g = (int) j5;
                return;
            case 16980:
                if (j5 == 3) {
                    return;
                }
                throw u1.N.a(null, "ContentCompAlgo " + j5 + " not supported");
            case 17029:
                if (j5 < 1 || j5 > 2) {
                    throw u1.N.a(null, "DocTypeReadVersion " + j5 + " not supported");
                }
                return;
            case 17143:
                if (j5 == 1) {
                    return;
                }
                throw u1.N.a(null, "EBMLReadVersion " + j5 + " not supported");
            case 18401:
                if (j5 == 5) {
                    return;
                }
                throw u1.N.a(null, "ContentEncAlgo " + j5 + " not supported");
            case 18408:
                if (j5 == 1) {
                    return;
                }
                throw u1.N.a(null, "AESSettingsCipherMode " + j5 + " not supported");
            case 21420:
                dVar.f10119z = j5 + dVar.f10112s;
                return;
            case 21432:
                int i6 = (int) j5;
                dVar.g(i5);
                if (i6 == 0) {
                    dVar.f10116w.f10057x = 0;
                    return;
                }
                if (i6 == 1) {
                    dVar.f10116w.f10057x = 2;
                    return;
                } else if (i6 == 3) {
                    dVar.f10116w.f10057x = 1;
                    return;
                } else {
                    if (i6 != 15) {
                        return;
                    }
                    dVar.f10116w.f10057x = 3;
                    return;
                }
            case 21680:
                dVar.g(i5);
                dVar.f10116w.f10049p = (int) j5;
                return;
            case 21682:
                dVar.g(i5);
                dVar.f10116w.f10051r = (int) j5;
                return;
            case 21690:
                dVar.g(i5);
                dVar.f10116w.f10050q = (int) j5;
                return;
            case 21930:
                dVar.g(i5);
                dVar.f10116w.f10029V = j5 == 1;
                return;
            case 21938:
                dVar.g(i5);
                i2.c cVar = dVar.f10116w;
                cVar.f10058y = true;
                cVar.f10048o = (int) j5;
                return;
            case 21998:
                dVar.g(i5);
                dVar.f10116w.f10039f = (int) j5;
                return;
            case 22186:
                dVar.g(i5);
                dVar.f10116w.f10026S = j5;
                return;
            case 22203:
                dVar.g(i5);
                dVar.f10116w.f10027T = j5;
                return;
            case 25188:
                dVar.g(i5);
                dVar.f10116w.f10024Q = (int) j5;
                return;
            case 30114:
                dVar.f10083T = j5;
                return;
            case 30321:
                dVar.g(i5);
                int i7 = (int) j5;
                if (i7 == 0) {
                    dVar.f10116w.f10052s = 0;
                    return;
                }
                if (i7 == 1) {
                    dVar.f10116w.f10052s = 1;
                    return;
                } else if (i7 == 2) {
                    dVar.f10116w.f10052s = 2;
                    return;
                } else {
                    if (i7 != 3) {
                        return;
                    }
                    dVar.f10116w.f10052s = 3;
                    return;
                }
            case 2352003:
                dVar.g(i5);
                dVar.f10116w.f10038e = (int) j5;
                return;
            case 2807729:
                dVar.f10113t = j5;
                return;
            default:
                switch (i5) {
                    case 21945:
                        dVar.g(i5);
                        int i8 = (int) j5;
                        if (i8 == 1) {
                            dVar.f10116w.f10011B = 2;
                            return;
                        } else {
                            if (i8 != 2) {
                                return;
                            }
                            dVar.f10116w.f10011B = 1;
                            return;
                        }
                    case 21946:
                        dVar.g(i5);
                        int g5 = C1522i.g((int) j5);
                        if (g5 != -1) {
                            dVar.f10116w.f10010A = g5;
                            return;
                        }
                        return;
                    case 21947:
                        dVar.g(i5);
                        dVar.f10116w.f10058y = true;
                        int f5 = C1522i.f((int) j5);
                        if (f5 != -1) {
                            dVar.f10116w.f10059z = f5;
                            return;
                        }
                        return;
                    case 21948:
                        dVar.g(i5);
                        dVar.f10116w.f10012C = (int) j5;
                        return;
                    case 21949:
                        dVar.g(i5);
                        dVar.f10116w.f10013D = (int) j5;
                        return;
                    default:
                        return;
                }
        }
    }

    public C0853D t(C0853D c0853d, s0.u uVar) {
        Object obj;
        boolean z4;
        long j5;
        long j6;
        List list;
        int i5;
        List list2 = (List) c0853d.f10393n;
        C1007l c1007l = new C1007l(list2.size());
        int size = list2.size();
        int i6 = 0;
        while (i6 < size) {
            s0.s sVar = (s0.s) list2.get(i6);
            long j7 = sVar.f14654a;
            C1007l c1007l2 = (C1007l) this.f9926o;
            int b5 = AbstractC1140a.b(c1007l2.f11574o, c1007l2.f11576q, j7);
            if (b5 < 0 || (obj = c1007l2.f11575p[b5]) == AbstractC1008m.f11577a) {
                obj = null;
            }
            s0.r rVar = (s0.r) obj;
            if (rVar == null) {
                j6 = sVar.f14655b;
                j5 = sVar.f14657d;
                z4 = false;
            } else {
                long G4 = ((C1842s) uVar).G(rVar.f14652b);
                long j8 = rVar.f14651a;
                z4 = rVar.f14653c;
                j5 = G4;
                j6 = j8;
            }
            long j9 = sVar.f14664k;
            ArrayList arrayList = (ArrayList) sVar.f14662i;
            long j10 = sVar.f14654a;
            c1007l.c(j10, new s0.q(j10, sVar.f14655b, sVar.f14657d, sVar.f14658e, sVar.f14659f, j6, j5, z4, sVar.f14660g, arrayList, sVar.f14663j, j9));
            long j11 = sVar.f14654a;
            boolean z5 = sVar.f14658e;
            if (z5) {
                i5 = i6;
                list = list2;
                c1007l2.c(j11, new s0.r(sVar.f14655b, sVar.f14656c, z5));
            } else {
                list = list2;
                i5 = i6;
                c1007l2.d(j11);
            }
            i6 = i5 + 1;
            list2 = list;
        }
        return new C0853D(c1007l, c0853d);
    }

    public void u(float f5, long j5) {
        g0.r I = ((B2.C) this.f9926o).I();
        I.j(C0699c.d(j5), C0699c.e(j5));
        I.e(f5);
        I.j(-C0699c.d(j5), -C0699c.e(j5));
    }

    public void v(float f5, float f6, long j5) {
        g0.r I = ((B2.C) this.f9926o).I();
        I.j(C0699c.d(j5), C0699c.e(j5));
        I.c(f5, f6);
        I.j(-C0699c.d(j5), -C0699c.e(j5));
    }

    public void w() {
        View view;
        View view2 = (View) this.f9926o;
        if (view2 == null) {
            return;
        }
        if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
            view2.requestFocus();
            view = view2;
        } else {
            view = view2.getRootView().findFocus();
        }
        if (view == null) {
            view = view2.getRootView().findViewById(R.id.content);
        }
        if (view == null || !view.hasWindowFocus()) {
            return;
        }
        view.post(new F1.I(12, view));
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, i2.c] */
    public void x(int i5, long j5, long j6) {
        i2.d dVar = (i2.d) this.f9926o;
        x1.c.j(dVar.f10097d0);
        if (i5 == 160) {
            dVar.f10082S = false;
            dVar.f10083T = 0L;
            return;
        }
        if (i5 != 174) {
            if (i5 == 187) {
                dVar.f10072G = false;
                return;
            }
            if (i5 == 19899) {
                dVar.f10118y = -1;
                dVar.f10119z = -1L;
                return;
            }
            if (i5 == 20533) {
                dVar.g(i5);
                dVar.f10116w.f10041h = true;
                return;
            }
            if (i5 == 21968) {
                dVar.g(i5);
                dVar.f10116w.f10058y = true;
                return;
            }
            if (i5 == 408125543) {
                long j7 = dVar.f10112s;
                if (j7 != -1 && j7 != j5) {
                    throw u1.N.a(null, "Multiple Segment elements not supported");
                }
                dVar.f10112s = j5;
                dVar.f10111r = j6;
                return;
            }
            if (i5 == 475249515) {
                dVar.f10070E = new C1499b();
                dVar.f10071F = new C1499b();
                return;
            } else {
                if (i5 == 524531317 && !dVar.f10117x) {
                    if (dVar.f10096d && dVar.f10067B != -1) {
                        dVar.f10066A = true;
                        return;
                    } else {
                        dVar.f10097d0.K(new Q1.t(dVar.f10115v));
                        dVar.f10117x = true;
                        return;
                    }
                }
                return;
            }
        }
        ?? obj = new Object();
        obj.f10046m = -1;
        obj.f10047n = -1;
        obj.f10048o = -1;
        obj.f10049p = -1;
        obj.f10050q = -1;
        obj.f10051r = 0;
        obj.f10052s = -1;
        obj.f10053t = 0.0f;
        obj.f10054u = 0.0f;
        obj.f10055v = 0.0f;
        obj.f10056w = null;
        obj.f10057x = -1;
        obj.f10058y = false;
        obj.f10059z = -1;
        obj.f10010A = -1;
        obj.f10011B = -1;
        obj.f10012C = 1000;
        obj.f10013D = 200;
        obj.f10014E = -1.0f;
        obj.f10015F = -1.0f;
        obj.f10016G = -1.0f;
        obj.H = -1.0f;
        obj.I = -1.0f;
        obj.f10017J = -1.0f;
        obj.f10018K = -1.0f;
        obj.f10019L = -1.0f;
        obj.f10020M = -1.0f;
        obj.f10021N = -1.0f;
        obj.f10023P = 1;
        obj.f10024Q = -1;
        obj.f10025R = 8000;
        obj.f10026S = 0L;
        obj.f10027T = 0L;
        obj.f10030W = true;
        obj.f10031X = "eng";
        dVar.f10116w = obj;
    }

    public void y(float f5, float f6) {
        ((B2.C) this.f9926o).I().j(f5, f6);
    }

    public C0792h(int i5) {
        this.f9925n = i5;
        switch (i5) {
            case AbstractC1557c.f15655d /* 6 */:
                return;
            case 12:
                this.f9926o = new C1007l(10);
                return;
            default:
                this.f9926o = new LinkedHashSet();
                return;
        }
    }

    public C0792h(T0.b bVar) {
        this.f9925n = 7;
        this.f9926o = new C1175N(AbstractC1186Z.f12879a, bVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r9 != 5) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002b, code lost:
    
        if (r7 == 1) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040 A[LOOP:1: B:13:0x003e->B:14:0x0040, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0792h(int[] r23, float[] r24, float[][] r25) {
        /*
            r22 = this;
            r0 = r22
            r1 = r24
            r2 = 8
            r0.f9925n = r2
            r22.<init>()
            int r2 = r1.length
            r3 = 1
            int r2 = r2 - r3
            p.t[][] r4 = new p.C1268t[r2]
            r5 = 0
            r7 = r3
            r8 = r7
            r6 = r5
        L14:
            if (r6 >= r2) goto L6e
            r9 = r23[r6]
            r10 = 2
            r11 = 3
            if (r9 == 0) goto L29
            if (r9 == r3) goto L32
            if (r9 == r10) goto L30
            if (r9 == r11) goto L2b
            r11 = 4
            if (r9 == r11) goto L29
            r11 = 5
            if (r9 == r11) goto L29
            goto L34
        L29:
            r8 = r11
            goto L34
        L2b:
            if (r7 != r3) goto L32
            goto L30
        L2e:
            r8 = r7
            goto L34
        L30:
            r7 = r10
            goto L2e
        L32:
            r7 = r3
            goto L2e
        L34:
            r9 = r25[r6]
            int r11 = r9.length
            int r11 = r11 / r10
            int r9 = r9.length
            int r9 = r9 % r10
            int r9 = r9 + r11
            p.t[] r10 = new p.C1268t[r9]
            r15 = r5
        L3e:
            if (r15 >= r9) goto L69
            int r11 = r15 * 2
            p.t r19 = new p.t
            r13 = r1[r6]
            int r12 = r6 + 1
            r14 = r1[r12]
            r16 = r25[r6]
            r17 = r16[r11]
            int r18 = r11 + 1
            r16 = r16[r18]
            r12 = r25[r12]
            r20 = r12[r11]
            r18 = r12[r18]
            r11 = r19
            r12 = r8
            r21 = r15
            r15 = r17
            r17 = r20
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
            r10[r21] = r19
            int r15 = r21 + 1
            goto L3e
        L69:
            r4[r6] = r10
            int r6 = r6 + 1
            goto L14
        L6e:
            r0.f9926o = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.C0792h.<init>(int[], float[], float[][]):void");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [h1.h, h1.j, java.lang.Object] */
    public C0792h(View view) {
        this.f9925n = 1;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? c0792h = new C0792h(0, view);
            c0792h.f9928p = view;
            this.f9926o = c0792h;
            return;
        }
        this.f9926o = new C0792h(0, view);
    }

    public C0792h(f4.a aVar) {
        this.f9925n = 2;
        this.f9926o = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), aVar);
    }

    public C0792h(float f5, float f6, p.r rVar) {
        InterfaceC1267s c0792h;
        this.f9925n = 11;
        if (rVar != null) {
            c0792h = new L1.c(f5, f6, rVar);
        } else {
            c0792h = new C0792h(f5, f6);
        }
        this.f9926o = new D2.a(c0792h);
    }

    public C0792h(float f5, float f6) {
        this.f9925n = 9;
        this.f9926o = new C1235D(f5, f6, 0.01f);
    }
}
