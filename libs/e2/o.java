package e2;

import B1.s;
import android.os.Parcel;
import android.os.Parcelable;
import c3.AbstractC0582K;
import c3.f0;
import f3.AbstractC0712c;
import java.util.ArrayList;
import u1.I;
import v.AbstractC1557c;
import x1.y;

/* loaded from: classes.dex */
public final class o extends AbstractC0683i {
    public static final Parcelable.Creator<o> CREATOR = new C0685k(3);

    /* renamed from: o, reason: collision with root package name */
    public final String f9286o;

    /* renamed from: p, reason: collision with root package name */
    public final AbstractC0582K f9287p;

    public o(String str, String str2, f0 f0Var) {
        super(str);
        x1.c.d(!f0Var.isEmpty());
        this.f9286o = str2;
        AbstractC0582K k5 = AbstractC0582K.k(f0Var);
        this.f9287p = k5;
    }

    public static ArrayList a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
            } else if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
            } else if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // u1.K
    public final void c(I i5) {
        char c5;
        byte b5;
        Long valueOf;
        byte b6;
        byte b7 = 10;
        String str = this.f9273n;
        str.getClass();
        AbstractC0582K abstractC0582K = this.f9287p;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c5 = 0;
                    break;
                }
                c5 = 65535;
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c5 = 1;
                    break;
                }
                c5 = 65535;
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c5 = 2;
                    break;
                }
                c5 = 65535;
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c5 = 3;
                    break;
                }
                c5 = 65535;
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c5 = 4;
                    break;
                }
                c5 = 65535;
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c5 = 5;
                    break;
                }
                c5 = 65535;
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c5 = 6;
                    break;
                }
                c5 = 65535;
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c5 = 7;
                    break;
                }
                c5 = 65535;
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c5 = '\b';
                    break;
                }
                c5 = 65535;
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c5 = '\t';
                    break;
                }
                c5 = 65535;
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c5 = '\n';
                    break;
                }
                c5 = 65535;
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c5 = 11;
                    break;
                }
                c5 = 65535;
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c5 = '\f';
                    break;
                }
                c5 = 65535;
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c5 = '\r';
                    break;
                }
                c5 = 65535;
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c5 = 14;
                    break;
                }
                c5 = 65535;
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c5 = 15;
                    break;
                }
                c5 = 65535;
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c5 = 16;
                    break;
                }
                c5 = 65535;
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c5 = 17;
                    break;
                }
                c5 = 65535;
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c5 = 18;
                    break;
                }
                c5 = 65535;
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c5 = 19;
                    break;
                }
                c5 = 65535;
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c5 = 20;
                    break;
                }
                c5 = 65535;
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c5 = 21;
                    break;
                }
                c5 = 65535;
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c5 = 22;
                    break;
                }
                c5 = 65535;
                break;
            default:
                c5 = 65535;
                break;
        }
        try {
            switch (c5) {
                case 0:
                case AbstractC1557c.f15656e /* 10 */:
                    i5.d((CharSequence) abstractC0582K.get(0));
                    return;
                case 1:
                case 11:
                    i5.g((CharSequence) abstractC0582K.get(0));
                    return;
                case 2:
                case '\r':
                    String str2 = (String) abstractC0582K.get(0);
                    int parseInt = Integer.parseInt(str2.substring(2, 4));
                    int parseInt2 = Integer.parseInt(str2.substring(0, 2));
                    i5.l(Integer.valueOf(parseInt));
                    i5.k(Integer.valueOf(parseInt2));
                    return;
                case 3:
                case 18:
                    i5.e((CharSequence) abstractC0582K.get(0));
                    return;
                case 4:
                case 19:
                    i5.c((CharSequence) abstractC0582K.get(0));
                    return;
                case AbstractC1557c.f15657f /* 5 */:
                case 20:
                    i5.h((CharSequence) abstractC0582K.get(0));
                    return;
                case AbstractC1557c.f15655d /* 6 */:
                case 21:
                    String[] O4 = y.O((String) abstractC0582K.get(0));
                    int parseInt3 = Integer.parseInt(O4[0]);
                    Integer valueOf2 = O4.length > 1 ? Integer.valueOf(Integer.parseInt(O4[1])) : null;
                    i5.s(Integer.valueOf(parseInt3));
                    i5.r(valueOf2);
                    return;
                case 7:
                case 17:
                    i5.q((CharSequence) abstractC0582K.get(0));
                    return;
                case '\b':
                case 16:
                    i5.t((CharSequence) abstractC0582K.get(0));
                    return;
                case AbstractC1557c.f15654c /* 9 */:
                case 22:
                    i5.m(Integer.valueOf(Integer.parseInt((String) abstractC0582K.get(0))));
                    return;
                case '\f':
                    String str3 = (String) abstractC0582K.get(0);
                    str3.getClass();
                    if (!str3.isEmpty()) {
                        int i6 = str3.charAt(0) == '-' ? 1 : 0;
                        if (i6 != str3.length()) {
                            int i7 = i6 + 1;
                            char charAt = str3.charAt(i6);
                            if (charAt < 128) {
                                b5 = AbstractC0712c.f9553a[charAt];
                            } else {
                                byte[] bArr = AbstractC0712c.f9553a;
                                b5 = -1;
                            }
                            if (b5 >= 0 && b5 < 10) {
                                long j5 = -b5;
                                long j6 = 10;
                                long j7 = Long.MIN_VALUE / j6;
                                while (true) {
                                    if (i7 < str3.length()) {
                                        int i8 = i7 + 1;
                                        char charAt2 = str3.charAt(i7);
                                        if (charAt2 < 128) {
                                            b6 = AbstractC0712c.f9553a[charAt2];
                                        } else {
                                            byte[] bArr2 = AbstractC0712c.f9553a;
                                            b6 = -1;
                                        }
                                        if (b6 >= 0 && b6 < b7 && j5 >= j7) {
                                            long j8 = j5 * j6;
                                            long j9 = b6;
                                            if (j8 >= j9 - Long.MIN_VALUE) {
                                                j5 = j8 - j9;
                                                i7 = i8;
                                                b7 = 10;
                                            }
                                        }
                                    } else if (i6 != 0) {
                                        valueOf = Long.valueOf(j5);
                                    } else if (j5 != Long.MIN_VALUE) {
                                        valueOf = Long.valueOf(-j5);
                                    }
                                }
                            }
                        }
                    }
                    valueOf = null;
                    Integer valueOf3 = (valueOf == null || valueOf.longValue() != ((long) valueOf.intValue())) ? null : Integer.valueOf(valueOf.intValue());
                    if (valueOf3 == null) {
                        i5.j((CharSequence) abstractC0582K.get(0));
                        return;
                    }
                    String a5 = AbstractC0684j.a(valueOf3.intValue());
                    if (a5 != null) {
                        i5.j(a5);
                        return;
                    }
                    return;
                case 14:
                    ArrayList a6 = a((String) abstractC0582K.get(0));
                    int size = a6.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size != 3) {
                                return;
                            } else {
                                i5.k((Integer) a6.get(2));
                            }
                        }
                        i5.l((Integer) a6.get(1));
                    }
                    i5.m((Integer) a6.get(0));
                    return;
                case 15:
                    ArrayList a7 = a((String) abstractC0582K.get(0));
                    int size2 = a7.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 != 3) {
                                return;
                            } else {
                                i5.n((Integer) a7.get(2));
                            }
                        }
                        i5.o((Integer) a7.get(1));
                    }
                    i5.p((Integer) a7.get(0));
                    return;
                default:
                    return;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return y.a(this.f9273n, oVar.f9273n) && y.a(this.f9286o, oVar.f9286o) && this.f9287p.equals(oVar.f9287p);
    }

    public final int hashCode() {
        int a5 = s.a(527, 31, this.f9273n);
        String str = this.f9286o;
        return this.f9287p.hashCode() + ((a5 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // e2.AbstractC0683i
    public final String toString() {
        return this.f9273n + ": description=" + this.f9286o + ": values=" + this.f9287p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f9273n);
        parcel.writeString(this.f9286o);
        parcel.writeStringArray((String[]) this.f9287p.toArray(new String[0]));
    }
}
