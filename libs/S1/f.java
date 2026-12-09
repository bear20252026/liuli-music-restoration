package S1;

import b3.AbstractC0545d;
import c3.AbstractC0576E;
import c3.AbstractC0582K;
import c3.AbstractC0614r;
import c3.C0580I;
import c3.f0;
import f1.AbstractC0703a;
import java.util.Arrays;
import u1.C1529p;
import u1.C1530q;
import u1.M;
import x1.r;
import x1.y;

/* loaded from: classes.dex */
public final class f implements a {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0582K f7127a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7128b;

    public f(int i5, f0 f0Var) {
        this.f7128b = i5;
        this.f7127a = f0Var;
    }

    public static f c(int i5, r rVar) {
        String str;
        a cVar;
        int i6;
        int i7 = 4;
        AbstractC0614r.e(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i8 = rVar.f16708c;
        int i9 = 0;
        int i10 = -2;
        int i11 = 0;
        while (rVar.a() > 8) {
            int i12 = rVar.i();
            int i13 = rVar.f16707b + rVar.i();
            rVar.F(i13);
            if (i12 == 1414744396) {
                cVar = c(rVar.i(), rVar);
            } else {
                g gVar = null;
                switch (i12) {
                    case 1718776947:
                        if (i10 != 2) {
                            if (i10 != 1) {
                                x1.c.x("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + y.y(i10));
                                break;
                            } else {
                                int n5 = rVar.n();
                                String str2 = n5 != 1 ? n5 != 85 ? n5 != 255 ? n5 != 8192 ? n5 != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int n6 = rVar.n();
                                    int i14 = rVar.i();
                                    rVar.H(6);
                                    int u4 = y.u(rVar.n());
                                    int n7 = rVar.a() > 0 ? rVar.n() : i9;
                                    byte[] bArr = new byte[n7];
                                    rVar.e(bArr, i9, n7);
                                    C1529p c1529p = new C1529p();
                                    c1529p.f15406m = M.i(str2);
                                    c1529p.f15386A = n6;
                                    c1529p.f15387B = i14;
                                    if ("audio/raw".equals(str2) && u4 != 0) {
                                        c1529p.f15388C = u4;
                                    }
                                    if ("audio/mp4a-latm".equals(str2) && n7 > 0) {
                                        c1529p.f15409p = AbstractC0582K.p(bArr);
                                    }
                                    gVar = new g(new C1530q(c1529p));
                                    break;
                                } else {
                                    AbstractC0703a.q("Ignoring track with unsupported format tag ", n5, "StreamFormatChunk");
                                    break;
                                }
                            }
                        } else {
                            rVar.H(i7);
                            int i15 = rVar.i();
                            int i16 = rVar.i();
                            rVar.H(i7);
                            int i17 = rVar.i();
                            switch (i17) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str = "video/avc";
                                    break;
                                case 842289229:
                                    str = "video/mp42";
                                    break;
                                case 859066445:
                                    str = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str = "video/mjpeg";
                                    break;
                                default:
                                    str = null;
                                    break;
                            }
                            if (str != null) {
                                C1529p c1529p2 = new C1529p();
                                c1529p2.f15412s = i15;
                                c1529p2.f15413t = i16;
                                c1529p2.f15406m = M.i(str);
                                gVar = new g(new C1530q(c1529p2));
                                break;
                            } else {
                                AbstractC0703a.q("Ignoring track with unsupported compression ", i17, "StreamFormatChunk");
                                break;
                            }
                        }
                    case 1751742049:
                        int i18 = rVar.i();
                        rVar.H(8);
                        int i19 = rVar.i();
                        int i20 = rVar.i();
                        rVar.H(i7);
                        rVar.i();
                        rVar.H(12);
                        cVar = new c(i18, i19, i20);
                        break;
                    case 1752331379:
                        int i21 = rVar.i();
                        rVar.H(12);
                        rVar.i();
                        int i22 = rVar.i();
                        int i23 = rVar.i();
                        rVar.H(i7);
                        int i24 = rVar.i();
                        int i25 = rVar.i();
                        rVar.H(8);
                        cVar = new d(i21, i22, i23, i24, i25);
                        break;
                    case 1852994675:
                        cVar = new h(rVar.s(rVar.a(), AbstractC0545d.f8670c));
                        break;
                }
                cVar = gVar;
            }
            if (cVar != null) {
                if (cVar.a() == 1752331379) {
                    int i26 = ((d) cVar).f7110a;
                    if (i26 == 1935960438) {
                        i10 = 2;
                    } else if (i26 != 1935963489) {
                        if (i26 != 1937012852) {
                            x1.c.x("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(i26));
                            i6 = -1;
                        } else {
                            i6 = 3;
                        }
                        i10 = i6;
                    } else {
                        i10 = 1;
                    }
                }
                int i27 = i11 + 1;
                if (objArr.length < i27) {
                    objArr = Arrays.copyOf(objArr, AbstractC0576E.f(objArr.length, i27));
                }
                objArr[i11] = cVar;
                i11 = i27;
            }
            rVar.G(i13);
            rVar.F(i8);
            i7 = 4;
            i9 = 0;
        }
        return new f(i5, AbstractC0582K.i(i11, objArr));
    }

    @Override // S1.a
    public final int a() {
        return this.f7128b;
    }

    public final a b(Class cls) {
        C0580I listIterator = this.f7127a.listIterator(0);
        while (listIterator.hasNext()) {
            a aVar = (a) listIterator.next();
            if (aVar.getClass() == cls) {
                return aVar;
            }
        }
        return null;
    }
}
