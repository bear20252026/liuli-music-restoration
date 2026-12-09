package x1;

import D1.A;
import D1.b0;
import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import b3.AbstractC0545d;
import g3.C;
import java.io.Closeable;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import t0.C1499b;
import u1.X;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public static final int f16720a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f16721b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f16722c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f16723d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f16724e;

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f16725f;

    /* renamed from: g, reason: collision with root package name */
    public static final long[] f16726g;

    /* renamed from: h, reason: collision with root package name */
    public static final Pattern f16727h;

    /* renamed from: i, reason: collision with root package name */
    public static final Pattern f16728i;

    /* renamed from: j, reason: collision with root package name */
    public static HashMap f16729j;

    /* renamed from: k, reason: collision with root package name */
    public static final String[] f16730k;

    /* renamed from: l, reason: collision with root package name */
    public static final String[] f16731l;

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f16732m;

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f16733n;

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f16734o;

    static {
        int i5 = Build.VERSION.SDK_INT;
        f16720a = i5;
        String str = Build.DEVICE;
        f16721b = str;
        String str2 = Build.MANUFACTURER;
        f16722c = str2;
        String str3 = Build.MODEL;
        f16723d = str3;
        f16724e = str + ", " + str3 + ", " + str2 + ", " + i5;
        f16725f = new byte[0];
        f16726g = new long[0];
        Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f16727h = Pattern.compile("%([A-Fa-f0-9]{2})");
        f16728i = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f16730k = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f16731l = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f16732m = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f16733n = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        f16734o = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    public static int A(Uri uri, String str) {
        int i5;
        char c5 = 65535;
        if (str != null) {
            switch (str.hashCode()) {
                case -979127466:
                    if (str.equals("application/x-mpegURL")) {
                        c5 = 0;
                        break;
                    }
                    break;
                case -156749520:
                    if (str.equals("application/vnd.ms-sstr+xml")) {
                        c5 = 1;
                        break;
                    }
                    break;
                case 64194685:
                    if (str.equals("application/dash+xml")) {
                        c5 = 2;
                        break;
                    }
                    break;
                case 1154777587:
                    if (str.equals("application/x-rtsp")) {
                        c5 = 3;
                        break;
                    }
                    break;
            }
            switch (c5) {
                case 0:
                    return 2;
                case 1:
                    return 1;
                case 2:
                    return 0;
                case 3:
                    return 3;
                default:
                    return 4;
            }
        }
        String scheme = uri.getScheme();
        if (scheme != null && android.support.v4.media.session.b.m("rtsp", scheme)) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment != null) {
            int lastIndexOf = lastPathSegment.lastIndexOf(46);
            if (lastIndexOf >= 0) {
                String D4 = android.support.v4.media.session.b.D(lastPathSegment.substring(lastIndexOf + 1));
                D4.getClass();
                switch (D4.hashCode()) {
                    case 104579:
                        if (D4.equals("ism")) {
                            c5 = 0;
                            break;
                        }
                        break;
                    case 108321:
                        if (D4.equals("mpd")) {
                            c5 = 1;
                            break;
                        }
                        break;
                    case 3242057:
                        if (D4.equals("isml")) {
                            c5 = 2;
                            break;
                        }
                        break;
                    case 3299913:
                        if (D4.equals("m3u8")) {
                            c5 = 3;
                            break;
                        }
                        break;
                }
                switch (c5) {
                    case 0:
                    case 2:
                        i5 = 1;
                        break;
                    case 1:
                        i5 = 0;
                        break;
                    case 3:
                        i5 = 2;
                        break;
                    default:
                        i5 = 4;
                        break;
                }
                if (i5 != 4) {
                    return i5;
                }
            }
            String path = uri.getPath();
            path.getClass();
            Matcher matcher = f16728i.matcher(path);
            if (matcher.matches()) {
                String group = matcher.group(2);
                if (group == null) {
                    return 1;
                }
                if (group.contains("format=mpd-time-csf")) {
                    return 0;
                }
                return group.contains("format=m3u8-aapl") ? 2 : 1;
            }
        }
        return 4;
    }

    public static boolean B(int i5) {
        return i5 == 3 || i5 == 2 || i5 == 268435456 || i5 == 21 || i5 == 1342177280 || i5 == 22 || i5 == 1610612736 || i5 == 4;
    }

    public static boolean C(Context context) {
        int i5 = f16720a;
        if (i5 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            if (i5 == 30) {
                String str = f16723d;
                if (android.support.v4.media.session.b.m(str, "moto g(20)") || android.support.v4.media.session.b.m(str, "rmx3231")) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean D(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static void E(List list, int i5, int i6, int i7) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i8 = (i6 - i5) - 1; i8 >= 0; i8--) {
            arrayDeque.addFirst(list.remove(i5 + i8));
        }
        list.addAll(Math.min(i7, list.size()), arrayDeque);
    }

    public static long F(long j5) {
        return (j5 == -9223372036854775807L || j5 == Long.MIN_VALUE) ? j5 : j5 * 1000;
    }

    public static String G(String str) {
        if (str == null) {
            return null;
        }
        String replace = str.replace('_', '-');
        if (!replace.isEmpty() && !replace.equals("und")) {
            str = replace;
        }
        String D4 = android.support.v4.media.session.b.D(str);
        int i5 = 0;
        String str2 = D4.split("-", 2)[0];
        if (f16729j == null) {
            String[] iSOLanguages = Locale.getISOLanguages();
            int length = iSOLanguages.length;
            String[] strArr = f16730k;
            HashMap hashMap = new HashMap(length + strArr.length);
            for (String str3 : iSOLanguages) {
                try {
                    String iSO3Language = new Locale(str3).getISO3Language();
                    if (!TextUtils.isEmpty(iSO3Language)) {
                        hashMap.put(iSO3Language, str3);
                    }
                } catch (MissingResourceException unused) {
                }
            }
            for (int i6 = 0; i6 < strArr.length; i6 += 2) {
                hashMap.put(strArr[i6], strArr[i6 + 1]);
            }
            f16729j = hashMap;
        }
        String str4 = (String) f16729j.get(str2);
        if (str4 != null) {
            D4 = str4 + D4.substring(str2.length());
            str2 = str4;
        }
        if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
            return D4;
        }
        while (true) {
            String[] strArr2 = f16731l;
            if (i5 >= strArr2.length) {
                return D4;
            }
            if (D4.startsWith(strArr2[i5])) {
                return strArr2[i5 + 1] + D4.substring(strArr2[i5].length());
            }
            i5 += 2;
        }
    }

    public static Object[] H(int i5, Object[] objArr) {
        c.d(i5 <= objArr.length);
        return Arrays.copyOf(objArr, i5);
    }

    public static void I(Handler handler, Runnable runnable) {
        if (handler.getLooper().getThread().isAlive()) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    public static long J(long j5, int i5) {
        return L(j5, 1000000L, i5, RoundingMode.FLOOR);
    }

    public static void K(long[] jArr, long j5) {
        RoundingMode roundingMode = RoundingMode.FLOOR;
        int i5 = 0;
        if (j5 >= 1000000 && j5 % 1000000 == 0) {
            long r5 = e3.f.r(j5, 1000000L, RoundingMode.UNNECESSARY);
            while (i5 < jArr.length) {
                jArr[i5] = e3.f.r(jArr[i5], r5, roundingMode);
                i5++;
            }
            return;
        }
        if (j5 < 1000000 && 1000000 % j5 == 0) {
            long r6 = e3.f.r(1000000L, j5, RoundingMode.UNNECESSARY);
            while (i5 < jArr.length) {
                jArr[i5] = e3.f.z(jArr[i5], r6);
                i5++;
            }
            return;
        }
        for (int i6 = 0; i6 < jArr.length; i6++) {
            long j6 = jArr[i6];
            if (j6 != 0) {
                if (j5 >= j6 && j5 % j6 == 0) {
                    jArr[i6] = e3.f.r(1000000L, e3.f.r(j5, j6, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j5 >= j6 || j6 % j5 != 0) {
                    jArr[i6] = M(j6, 1000000L, j5, roundingMode);
                } else {
                    jArr[i6] = e3.f.z(1000000L, e3.f.r(j6, j5, RoundingMode.UNNECESSARY));
                }
            }
        }
    }

    public static long L(long j5, long j6, long j7, RoundingMode roundingMode) {
        if (j5 == 0 || j6 == 0) {
            return 0L;
        }
        return (j7 < j6 || j7 % j6 != 0) ? (j7 >= j6 || j6 % j7 != 0) ? (j7 < j5 || j7 % j5 != 0) ? (j7 >= j5 || j5 % j7 != 0) ? M(j5, j6, j7, roundingMode) : e3.f.z(j6, e3.f.r(j5, j7, RoundingMode.UNNECESSARY)) : e3.f.r(j6, e3.f.r(j7, j5, RoundingMode.UNNECESSARY), roundingMode) : e3.f.z(j5, e3.f.r(j6, j7, RoundingMode.UNNECESSARY)) : e3.f.r(j5, e3.f.r(j7, j6, RoundingMode.UNNECESSARY), roundingMode);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0094, code lost:
    
        if (java.lang.Math.abs(r9 - r2) == 0.5d) goto L28;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x007f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long M(long r9, long r11, long r13, java.math.RoundingMode r15) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.y.M(long, long, long, java.math.RoundingMode):long");
    }

    public static boolean N(X x4, boolean z4) {
        if (x4 == null || !x4.D() || x4.e() == 1 || x4.e() == 4) {
            return true;
        }
        return z4 && x4.l0() != 0;
    }

    public static String[] O(String str) {
        return str.split("/", -1);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [g3.n, java.lang.Object, g3.C] */
    public static C P(g3.w wVar, g3.o oVar) {
        ?? obj = new Object();
        A a5 = new A((Object) obj, 13, wVar);
        g3.p pVar = g3.p.f9775n;
        obj.a(a5, pVar);
        wVar.a(new b0(wVar, obj, oVar, 8), pVar);
        return obj;
    }

    public static long Q(long j5) {
        return (j5 == -9223372036854775807L || j5 == Long.MIN_VALUE) ? j5 : j5 / 1000;
    }

    public static boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static int b(long[] jArr, long j5, boolean z4) {
        int i5;
        int binarySearch = Arrays.binarySearch(jArr, j5);
        if (binarySearch < 0) {
            return ~binarySearch;
        }
        while (true) {
            i5 = binarySearch + 1;
            if (i5 >= jArr.length || jArr[i5] != j5) {
                break;
            }
            binarySearch = i5;
        }
        return z4 ? binarySearch : i5;
    }

    public static int c(C1499b c1499b, long j5) {
        int i5 = c1499b.f14790a - 1;
        int i6 = 0;
        while (i6 <= i5) {
            int i7 = (i6 + i5) >>> 1;
            if (c1499b.d(i7) < j5) {
                i6 = i7 + 1;
            } else {
                i5 = i7 - 1;
            }
        }
        int i8 = i5 + 1;
        if (i8 < c1499b.f14790a && c1499b.d(i8) == j5) {
            return i8;
        }
        if (i5 == -1) {
            return 0;
        }
        return i5;
    }

    public static int d(int[] iArr, int i5, boolean z4, boolean z5) {
        int i6;
        int i7;
        int binarySearch = Arrays.binarySearch(iArr, i5);
        if (binarySearch < 0) {
            i7 = -(binarySearch + 2);
        } else {
            while (true) {
                i6 = binarySearch - 1;
                if (i6 < 0 || iArr[i6] != i5) {
                    break;
                }
                binarySearch = i6;
            }
            i7 = z4 ? binarySearch : i6;
        }
        return z5 ? Math.max(0, i7) : i7;
    }

    public static int e(long[] jArr, long j5, boolean z4) {
        int i5;
        int binarySearch = Arrays.binarySearch(jArr, j5);
        if (binarySearch < 0) {
            i5 = -(binarySearch + 2);
        } else {
            while (true) {
                int i6 = binarySearch - 1;
                if (i6 < 0 || jArr[i6] != j5) {
                    break;
                }
                binarySearch = i6;
            }
            i5 = binarySearch;
        }
        return z4 ? Math.max(0, i5) : i5;
    }

    public static int f(int i5, int i6) {
        return ((i5 + i6) - 1) / i6;
    }

    public static void g(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static float h(float f5, float f6, float f7) {
        return Math.max(f6, Math.min(f5, f7));
    }

    public static int i(int i5, int i6, int i7) {
        return Math.max(i6, Math.min(i5, i7));
    }

    public static long j(long j5, long j6, long j7) {
        return Math.max(j6, Math.min(j5, j7));
    }

    public static int k(int i5, int i6, int i7, byte[] bArr) {
        while (i5 < i6) {
            i7 = f16732m[((i7 >>> 24) ^ (bArr[i5] & 255)) & 255] ^ (i7 << 8);
            i5++;
        }
        return i7;
    }

    public static Handler l(Handler.Callback callback) {
        Looper myLooper = Looper.myLooper();
        c.j(myLooper);
        return new Handler(myLooper, callback);
    }

    public static String m(byte[] bArr) {
        return new String(bArr, AbstractC0545d.f8670c);
    }

    public static int n(int i5) {
        if (i5 == 20) {
            return 30;
        }
        if (i5 == 22) {
            return 31;
        }
        if (i5 == 30) {
            return 34;
        }
        switch (i5) {
            case 2:
            case 3:
                return 3;
            case 4:
            case AbstractC1557c.f15657f /* 5 */:
            case AbstractC1557c.f15655d /* 6 */:
                return 21;
            case 7:
            case 8:
                return 23;
            case AbstractC1557c.f15654c /* 9 */:
            case AbstractC1557c.f15656e /* 10 */:
            case 11:
            case 12:
                return 28;
            default:
                switch (i5) {
                    case 14:
                        return 25;
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        return 28;
                    default:
                        return Integer.MAX_VALUE;
                }
        }
    }

    public static AudioFormat o(int i5, int i6, int i7) {
        return new AudioFormat.Builder().setSampleRate(i5).setChannelMask(i6).setEncoding(i7).build();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int p(int r2) {
        /*
            r0 = 6396(0x18fc, float:8.963E-42)
            switch(r2) {
                case 1: goto L28;
                case 2: goto L25;
                case 3: goto L22;
                case 4: goto L1f;
                case 5: goto L1c;
                case 6: goto L19;
                case 7: goto L16;
                case 8: goto L15;
                case 9: goto L5;
                case 10: goto Lb;
                case 11: goto L5;
                case 12: goto L7;
                default: goto L5;
            }
        L5:
            r2 = 0
            return r2
        L7:
            r2 = 743676(0xb58fc, float:1.042112E-39)
            return r2
        Lb:
            int r2 = x1.y.f16720a
            r1 = 32
            if (r2 < r1) goto L15
            r2 = 737532(0xb40fc, float:1.033502E-39)
            return r2
        L15:
            return r0
        L16:
            r2 = 1276(0x4fc, float:1.788E-42)
            return r2
        L19:
            r2 = 252(0xfc, float:3.53E-43)
            return r2
        L1c:
            r2 = 220(0xdc, float:3.08E-43)
            return r2
        L1f:
            r2 = 204(0xcc, float:2.86E-43)
            return r2
        L22:
            r2 = 28
            return r2
        L25:
            r2 = 12
            return r2
        L28:
            r2 = 4
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.y.p(int):int");
    }

    public static Looper q() {
        Looper myLooper = Looper.myLooper();
        return myLooper != null ? myLooper : Looper.getMainLooper();
    }

    public static int r(int i5) {
        if (i5 == 2 || i5 == 4) {
            return 6005;
        }
        if (i5 == 10) {
            return 6004;
        }
        if (i5 == 7) {
            return 6005;
        }
        if (i5 == 8) {
            return 6003;
        }
        switch (i5) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return 6004;
            default:
                switch (i5) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    public static int s(String str) {
        String[] split;
        int length;
        if (str == null || (length = (split = str.split("_", -1)).length) < 2) {
            return 0;
        }
        String str2 = split[length - 1];
        boolean z4 = length >= 3 && "neg".equals(split[length - 2]);
        try {
            str2.getClass();
            int parseInt = Integer.parseInt(str2);
            return z4 ? -parseInt : parseInt;
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static long t(float f5, long j5) {
        return f5 == 1.0f ? j5 : Math.round(j5 * f5);
    }

    public static int u(int i5) {
        if (i5 == 8) {
            return 3;
        }
        if (i5 == 16) {
            return 2;
        }
        if (i5 != 24) {
            return i5 != 32 ? 0 : 22;
        }
        return 21;
    }

    public static int v(int i5, int i6) {
        if (i5 != 2) {
            if (i5 == 3) {
                return i6;
            }
            if (i5 != 4) {
                if (i5 != 21) {
                    if (i5 != 22) {
                        if (i5 != 268435456) {
                            if (i5 != 1342177280) {
                                if (i5 != 1610612736) {
                                    throw new IllegalArgumentException();
                                }
                            }
                        }
                    }
                }
                return i6 * 3;
            }
            return i6 * 4;
        }
        return i6 * 2;
    }

    public static String[] w() {
        String[] strArr;
        Configuration configuration = Resources.getSystem().getConfiguration();
        int i5 = f16720a;
        if (i5 >= 24) {
            strArr = configuration.getLocales().toLanguageTags().split(",", -1);
        } else {
            Locale locale = configuration.locale;
            strArr = new String[]{i5 >= 21 ? locale.toLanguageTag() : locale.toString()};
        }
        for (int i6 = 0; i6 < strArr.length; i6++) {
            strArr[i6] = G(strArr[i6]);
        }
        return strArr;
    }

    public static String x(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e5) {
            c.o("Util", "Failed to read system property ".concat(str), e5);
            return null;
        }
    }

    public static String y(int i5) {
        switch (i5) {
            case -2:
                return "none";
            case -1:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case AbstractC1557c.f15657f /* 5 */:
                return "metadata";
            case AbstractC1557c.f15655d /* 6 */:
                return "camera motion";
            default:
                return i5 >= 10000 ? B1.s.g("custom (", i5, ")") : "?";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean z(u1.X r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            int r1 = r4.e()
            r2 = 1
            if (r1 != r2) goto L17
            r3 = 2
            boolean r3 = r4.M0(r3)
            if (r3 == 0) goto L17
            r4.b()
        L15:
            r0 = r2
            goto L24
        L17:
            r3 = 4
            if (r1 != r3) goto L24
            boolean r1 = r4.M0(r3)
            if (r1 == 0) goto L24
            r4.V()
            goto L15
        L24:
            boolean r1 = r4.M0(r2)
            if (r1 == 0) goto L2e
            r4.f()
            goto L2f
        L2e:
            r2 = r0
        L2f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.y.z(u1.X):boolean");
    }
}
