package o2;

import N.C0367n0;
import Q1.K;
import android.text.SpannableStringBuilder;
import f1.AbstractC0703a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import x1.r;

/* loaded from: classes.dex */
public final class f extends h {

    /* renamed from: h, reason: collision with root package name */
    public final r f13114h = new r();

    /* renamed from: i, reason: collision with root package name */
    public final K f13115i = new K();

    /* renamed from: j, reason: collision with root package name */
    public int f13116j = -1;

    /* renamed from: k, reason: collision with root package name */
    public final int f13117k;

    /* renamed from: l, reason: collision with root package name */
    public final e[] f13118l;

    /* renamed from: m, reason: collision with root package name */
    public e f13119m;

    /* renamed from: n, reason: collision with root package name */
    public List f13120n;

    /* renamed from: o, reason: collision with root package name */
    public List f13121o;

    /* renamed from: p, reason: collision with root package name */
    public K f13122p;

    /* renamed from: q, reason: collision with root package name */
    public int f13123q;

    public f(int i5, List list) {
        this.f13117k = i5 == -1 ? 1 : i5;
        if (list != null && list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
            byte b5 = ((byte[]) list.get(0))[0];
        }
        this.f13118l = new e[8];
        for (int i6 = 0; i6 < 8; i6++) {
            this.f13118l[i6] = new e();
        }
        this.f13119m = this.f13118l[0];
    }

    @Override // o2.h, C1.d
    public final void flush() {
        super.flush();
        this.f13120n = null;
        this.f13121o = null;
        this.f13123q = 0;
        this.f13119m = this.f13118l[0];
        m();
        this.f13122p = null;
    }

    @Override // o2.h
    public final C0367n0 g() {
        List list = this.f13120n;
        this.f13121o = list;
        list.getClass();
        return new C0367n0(list);
    }

    @Override // o2.h
    public final void h(g gVar) {
        ByteBuffer byteBuffer = gVar.f1142r;
        byteBuffer.getClass();
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        r rVar = this.f13114h;
        rVar.E(array, limit);
        while (rVar.a() >= 3) {
            int u4 = rVar.u();
            int i5 = u4 & 3;
            boolean z4 = (u4 & 4) == 4;
            byte u5 = (byte) rVar.u();
            byte u6 = (byte) rVar.u();
            if (i5 == 2 || i5 == 3) {
                if (z4) {
                    if (i5 == 3) {
                        k();
                        int i6 = (u5 & 192) >> 6;
                        int i7 = this.f13116j;
                        if (i7 != -1 && i6 != (i7 + 1) % 4) {
                            m();
                            x1.c.x("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f13116j + " current=" + i6);
                        }
                        this.f13116j = i6;
                        int i8 = u5 & 63;
                        if (i8 == 0) {
                            i8 = 64;
                        }
                        K k5 = new K(i6, i8);
                        this.f13122p = k5;
                        k5.f6546e = 1;
                        k5.f6545d[0] = u6;
                    } else {
                        x1.c.d(i5 == 2);
                        K k6 = this.f13122p;
                        if (k6 == null) {
                            x1.c.n("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            int i9 = k6.f6546e;
                            int i10 = i9 + 1;
                            k6.f6546e = i10;
                            byte[] bArr = k6.f6545d;
                            bArr[i9] = u5;
                            k6.f6546e = i9 + 2;
                            bArr[i10] = u6;
                        }
                    }
                    K k7 = this.f13122p;
                    if (k7.f6546e == (k7.f6544c * 2) - 1) {
                        k();
                    }
                }
            }
        }
    }

    @Override // o2.h
    public final boolean j() {
        return this.f13120n != this.f13121o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:57:0x014a. Please report as an issue. */
    public final void k() {
        int i5;
        int i6;
        boolean z4;
        char c5;
        int i7;
        K k5 = this.f13122p;
        if (k5 == null) {
            return;
        }
        int i8 = 2;
        if (k5.f6546e != (k5.f6544c * 2) - 1) {
            x1.c.l("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f13122p.f6544c * 2) - 1) + ", but current index is " + this.f13122p.f6546e + " (sequence number " + this.f13122p.f6543b + ");");
        }
        K k6 = this.f13122p;
        byte[] bArr = k6.f6545d;
        int i9 = k6.f6546e;
        K k7 = this.f13115i;
        k7.p(bArr, i9);
        boolean z5 = false;
        while (true) {
            if (k7.b() > 0) {
                int i10 = 3;
                int i11 = k7.i(3);
                int i12 = k7.i(5);
                if (i11 == 7) {
                    k7.t(i8);
                    i11 = k7.i(6);
                    if (i11 < 7) {
                        AbstractC0703a.q("Invalid extended service number: ", i11, "Cea708Decoder");
                    }
                }
                if (i12 == 0) {
                    if (i11 != 0) {
                        x1.c.x("Cea708Decoder", "serviceNumber is non-zero (" + i11 + ") when blockSize is 0");
                    }
                } else if (i11 != this.f13117k) {
                    k7.u(i12);
                } else {
                    int g5 = (i12 * 8) + k7.g();
                    while (k7.g() < g5) {
                        int i13 = k7.i(8);
                        if (i13 != 16) {
                            if (i13 <= 31) {
                                if (i13 != 0) {
                                    if (i13 == i10) {
                                        this.f13120n = l();
                                    } else if (i13 != 8) {
                                        switch (i13) {
                                            case 12:
                                                m();
                                                break;
                                            case 13:
                                                this.f13119m.a('\n');
                                                break;
                                            case 14:
                                                break;
                                            default:
                                                if (i13 < 17 || i13 > 23) {
                                                    if (i13 < 24 || i13 > 31) {
                                                        AbstractC0703a.q("Invalid C0 command: ", i13, "Cea708Decoder");
                                                        break;
                                                    } else {
                                                        x1.c.x("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i13);
                                                        k7.t(16);
                                                        break;
                                                    }
                                                } else {
                                                    x1.c.x("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i13);
                                                    k7.t(8);
                                                    break;
                                                }
                                        }
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder = this.f13119m.f13094b;
                                        int length = spannableStringBuilder.length();
                                        if (length > 0) {
                                            spannableStringBuilder.delete(length - 1, length);
                                        }
                                    }
                                }
                                i7 = i8;
                                i5 = i10;
                                i6 = g5;
                            } else if (i13 <= 127) {
                                if (i13 == 127) {
                                    this.f13119m.a((char) 9835);
                                } else {
                                    this.f13119m.a((char) (i13 & 255));
                                }
                                i7 = i8;
                                i5 = i10;
                                i6 = g5;
                                z5 = true;
                            } else {
                                if (i13 <= 159) {
                                    e[] eVarArr = this.f13118l;
                                    switch (i13) {
                                        case 128:
                                        case 129:
                                        case 130:
                                        case 131:
                                        case 132:
                                        case 133:
                                        case 134:
                                        case 135:
                                            i5 = i10;
                                            i6 = g5;
                                            z4 = true;
                                            int i14 = i13 - 128;
                                            if (this.f13123q != i14) {
                                                this.f13123q = i14;
                                                this.f13119m = eVarArr[i14];
                                                break;
                                            }
                                            break;
                                        case 136:
                                            i5 = i10;
                                            i6 = g5;
                                            z4 = true;
                                            for (int i15 = 1; i15 <= 8; i15++) {
                                                if (k7.h()) {
                                                    e eVar = eVarArr[8 - i15];
                                                    eVar.f13093a.clear();
                                                    eVar.f13094b.clear();
                                                    eVar.f13107o = -1;
                                                    eVar.f13108p = -1;
                                                    eVar.f13109q = -1;
                                                    eVar.f13111s = -1;
                                                    eVar.f13113u = 0;
                                                }
                                            }
                                            break;
                                        case 137:
                                            i5 = i10;
                                            i6 = g5;
                                            for (int i16 = 1; i16 <= 8; i16++) {
                                                if (k7.h()) {
                                                    eVarArr[8 - i16].f13096d = true;
                                                }
                                            }
                                            z4 = true;
                                            break;
                                        case 138:
                                            i5 = i10;
                                            i6 = g5;
                                            for (int i17 = 1; i17 <= 8; i17++) {
                                                if (k7.h()) {
                                                    eVarArr[8 - i17].f13096d = false;
                                                }
                                            }
                                            z4 = true;
                                            break;
                                        case 139:
                                            i5 = i10;
                                            i6 = g5;
                                            for (int i18 = 1; i18 <= 8; i18++) {
                                                if (k7.h()) {
                                                    eVarArr[8 - i18].f13096d = !r1.f13096d;
                                                }
                                            }
                                            z4 = true;
                                            break;
                                        case 140:
                                            i5 = i10;
                                            i6 = g5;
                                            for (int i19 = 1; i19 <= 8; i19++) {
                                                if (k7.h()) {
                                                    eVarArr[8 - i19].d();
                                                }
                                            }
                                            z4 = true;
                                            break;
                                        case 141:
                                            i5 = i10;
                                            i6 = g5;
                                            k7.t(8);
                                            z4 = true;
                                            break;
                                        case 142:
                                            i5 = i10;
                                            i6 = g5;
                                            z4 = true;
                                            break;
                                        case 143:
                                            i5 = i10;
                                            i6 = g5;
                                            m();
                                            z4 = true;
                                            break;
                                        case 144:
                                            i6 = g5;
                                            if (!this.f13119m.f13095c) {
                                                k7.t(16);
                                                i5 = 3;
                                                z4 = true;
                                                break;
                                            } else {
                                                k7.i(4);
                                                k7.i(2);
                                                k7.i(2);
                                                boolean h5 = k7.h();
                                                boolean h6 = k7.h();
                                                i5 = 3;
                                                k7.i(3);
                                                k7.i(3);
                                                this.f13119m.e(h5, h6);
                                                z4 = true;
                                            }
                                        case 145:
                                            i6 = g5;
                                            if (this.f13119m.f13095c) {
                                                int c6 = e.c(k7.i(2), k7.i(2), k7.i(2), k7.i(2));
                                                int c7 = e.c(k7.i(2), k7.i(2), k7.i(2), k7.i(2));
                                                k7.t(2);
                                                e.c(k7.i(2), k7.i(2), k7.i(2), 0);
                                                this.f13119m.f(c6, c7);
                                            } else {
                                                k7.t(24);
                                            }
                                            i5 = 3;
                                            z4 = true;
                                            break;
                                        case 146:
                                            i6 = g5;
                                            if (this.f13119m.f13095c) {
                                                k7.t(4);
                                                int i20 = k7.i(4);
                                                k7.t(2);
                                                k7.i(6);
                                                e eVar2 = this.f13119m;
                                                if (eVar2.f13113u != i20) {
                                                    eVar2.a('\n');
                                                }
                                                eVar2.f13113u = i20;
                                            } else {
                                                k7.t(16);
                                            }
                                            i5 = 3;
                                            z4 = true;
                                            break;
                                        case 147:
                                        case 148:
                                        case 149:
                                        case 150:
                                        default:
                                            AbstractC0703a.q("Invalid C1 command: ", i13, "Cea708Decoder");
                                            i5 = i10;
                                            i6 = g5;
                                            z4 = true;
                                            break;
                                        case 151:
                                            i6 = g5;
                                            if (this.f13119m.f13095c) {
                                                int c8 = e.c(k7.i(2), k7.i(2), k7.i(2), k7.i(2));
                                                k7.i(2);
                                                e.c(k7.i(2), k7.i(2), k7.i(2), 0);
                                                k7.h();
                                                k7.h();
                                                k7.i(2);
                                                k7.i(2);
                                                int i21 = k7.i(2);
                                                k7.t(8);
                                                e eVar3 = this.f13119m;
                                                eVar3.f13106n = c8;
                                                eVar3.f13103k = i21;
                                            } else {
                                                k7.t(32);
                                            }
                                            i5 = 3;
                                            z4 = true;
                                            break;
                                        case 152:
                                        case 153:
                                        case 154:
                                        case 155:
                                        case 156:
                                        case 157:
                                        case 158:
                                        case 159:
                                            int i22 = i13 - 152;
                                            e eVar4 = eVarArr[i22];
                                            k7.t(i8);
                                            boolean h7 = k7.h();
                                            k7.t(i8);
                                            int i23 = k7.i(i10);
                                            boolean h8 = k7.h();
                                            int i24 = k7.i(7);
                                            int i25 = k7.i(8);
                                            int i26 = k7.i(4);
                                            int i27 = k7.i(4);
                                            k7.t(i8);
                                            k7.t(6);
                                            k7.t(i8);
                                            int i28 = k7.i(3);
                                            i6 = g5;
                                            int i29 = k7.i(3);
                                            eVar4.f13095c = true;
                                            eVar4.f13096d = h7;
                                            eVar4.f13097e = i23;
                                            eVar4.f13098f = h8;
                                            eVar4.f13099g = i24;
                                            eVar4.f13100h = i25;
                                            eVar4.f13101i = i26;
                                            int i30 = i27 + 1;
                                            if (eVar4.f13102j != i30) {
                                                eVar4.f13102j = i30;
                                                while (true) {
                                                    ArrayList arrayList = eVar4.f13093a;
                                                    if (arrayList.size() >= eVar4.f13102j || arrayList.size() >= 15) {
                                                        arrayList.remove(0);
                                                    }
                                                }
                                            }
                                            if (i28 != 0 && eVar4.f13104l != i28) {
                                                eVar4.f13104l = i28;
                                                int i31 = i28 - 1;
                                                int i32 = e.f13084B[i31];
                                                boolean z6 = e.f13083A[i31];
                                                int i33 = e.f13091y[i31];
                                                int i34 = e.f13092z[i31];
                                                int i35 = e.f13090x[i31];
                                                eVar4.f13106n = i32;
                                                eVar4.f13103k = i35;
                                            }
                                            if (i29 != 0 && eVar4.f13105m != i29) {
                                                eVar4.f13105m = i29;
                                                int i36 = i29 - 1;
                                                int i37 = e.f13086D[i36];
                                                int i38 = e.f13085C[i36];
                                                eVar4.e(false, false);
                                                eVar4.f(e.f13088v, e.f13087E[i36]);
                                            }
                                            if (this.f13123q != i22) {
                                                this.f13123q = i22;
                                                this.f13119m = eVarArr[i22];
                                            }
                                            i5 = 3;
                                            z4 = true;
                                            break;
                                    }
                                } else {
                                    i5 = i10;
                                    i6 = g5;
                                    z4 = true;
                                    if (i13 <= 255) {
                                        this.f13119m.a((char) (i13 & 255));
                                    } else {
                                        AbstractC0703a.q("Invalid base command: ", i13, "Cea708Decoder");
                                        i7 = 2;
                                        c5 = 7;
                                    }
                                }
                                z5 = z4;
                                i7 = 2;
                                c5 = 7;
                            }
                            z4 = true;
                            c5 = 7;
                        } else {
                            i5 = i10;
                            i6 = g5;
                            z4 = true;
                            int i39 = k7.i(8);
                            if (i39 <= 31) {
                                c5 = 7;
                                if (i39 > 7) {
                                    if (i39 <= 15) {
                                        k7.t(8);
                                    } else if (i39 <= 23) {
                                        k7.t(16);
                                    } else if (i39 <= 31) {
                                        k7.t(24);
                                    }
                                }
                            } else {
                                c5 = 7;
                                if (i39 <= 127) {
                                    if (i39 == 32) {
                                        this.f13119m.a(' ');
                                    } else if (i39 == 33) {
                                        this.f13119m.a((char) 160);
                                    } else if (i39 == 37) {
                                        this.f13119m.a((char) 8230);
                                    } else if (i39 == 42) {
                                        this.f13119m.a((char) 352);
                                    } else if (i39 == 44) {
                                        this.f13119m.a((char) 338);
                                    } else if (i39 == 63) {
                                        this.f13119m.a((char) 376);
                                    } else if (i39 == 57) {
                                        this.f13119m.a((char) 8482);
                                    } else if (i39 == 58) {
                                        this.f13119m.a((char) 353);
                                    } else if (i39 == 60) {
                                        this.f13119m.a((char) 339);
                                    } else if (i39 != 61) {
                                        switch (i39) {
                                            case 48:
                                                this.f13119m.a((char) 9608);
                                                break;
                                            case 49:
                                                this.f13119m.a((char) 8216);
                                                break;
                                            case 50:
                                                this.f13119m.a((char) 8217);
                                                break;
                                            case 51:
                                                this.f13119m.a((char) 8220);
                                                break;
                                            case 52:
                                                this.f13119m.a((char) 8221);
                                                break;
                                            case 53:
                                                this.f13119m.a((char) 8226);
                                                break;
                                            default:
                                                switch (i39) {
                                                    case 118:
                                                        this.f13119m.a((char) 8539);
                                                        break;
                                                    case 119:
                                                        this.f13119m.a((char) 8540);
                                                        break;
                                                    case 120:
                                                        this.f13119m.a((char) 8541);
                                                        break;
                                                    case 121:
                                                        this.f13119m.a((char) 8542);
                                                        break;
                                                    case 122:
                                                        this.f13119m.a((char) 9474);
                                                        break;
                                                    case 123:
                                                        this.f13119m.a((char) 9488);
                                                        break;
                                                    case 124:
                                                        this.f13119m.a((char) 9492);
                                                        break;
                                                    case 125:
                                                        this.f13119m.a((char) 9472);
                                                        break;
                                                    case 126:
                                                        this.f13119m.a((char) 9496);
                                                        break;
                                                    case 127:
                                                        this.f13119m.a((char) 9484);
                                                        break;
                                                    default:
                                                        AbstractC0703a.q("Invalid G2 character: ", i39, "Cea708Decoder");
                                                        break;
                                                }
                                        }
                                    } else {
                                        this.f13119m.a((char) 8480);
                                    }
                                    z5 = true;
                                } else if (i39 > 159) {
                                    i7 = 2;
                                    if (i39 <= 255) {
                                        if (i39 == 160) {
                                            this.f13119m.a((char) 13252);
                                        } else {
                                            AbstractC0703a.q("Invalid G3 character: ", i39, "Cea708Decoder");
                                            this.f13119m.a('_');
                                        }
                                        z5 = true;
                                    } else {
                                        AbstractC0703a.q("Invalid extended command: ", i39, "Cea708Decoder");
                                    }
                                } else if (i39 <= 135) {
                                    k7.t(32);
                                } else if (i39 <= 143) {
                                    k7.t(40);
                                } else if (i39 <= 159) {
                                    i7 = 2;
                                    k7.t(2);
                                    k7.t(k7.i(6) * 8);
                                }
                            }
                            i7 = 2;
                        }
                        i10 = i5;
                        g5 = i6;
                        i8 = i7;
                    }
                }
            }
        }
        if (z5) {
            this.f13120n = l();
        }
        this.f13122p = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List l() {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.f.l():java.util.List");
    }

    public final void m() {
        for (int i5 = 0; i5 < 8; i5++) {
            this.f13118l[i5].d();
        }
    }
}
