package u1;

import android.text.TextUtils;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p.K0;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public abstract class M {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f15074a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f15075b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    public static int a(String str, String str2) {
        K0 c5;
        str.getClass();
        char c6 = 65535;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    c6 = 0;
                    break;
                }
                break;
            case -1365340241:
                if (str.equals("audio/vnd.dts.hd;profile=lbr")) {
                    c6 = 1;
                    break;
                }
                break;
            case -1095064472:
                if (str.equals("audio/vnd.dts")) {
                    c6 = 2;
                    break;
                }
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    c6 = 3;
                    break;
                }
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    c6 = 4;
                    break;
                }
                break;
            case 187078297:
                if (str.equals("audio/ac4")) {
                    c6 = 5;
                    break;
                }
                break;
            case 550520934:
                if (str.equals("audio/vnd.dts.uhd;profile=p2")) {
                    c6 = 6;
                    break;
                }
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    c6 = 7;
                    break;
                }
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    c6 = '\b';
                    break;
                }
                break;
            case 1504891608:
                if (str.equals("audio/opus")) {
                    c6 = '\t';
                    break;
                }
                break;
            case 1505942594:
                if (str.equals("audio/vnd.dts.hd")) {
                    c6 = '\n';
                    break;
                }
                break;
            case 1556697186:
                if (str.equals("audio/true-hd")) {
                    c6 = 11;
                    break;
                }
                break;
        }
        switch (c6) {
            case 0:
                return 18;
            case 1:
                return 8;
            case 2:
                return 7;
            case 3:
                if (str2 == null || (c5 = c(str2)) == null) {
                    return 0;
                }
                return c5.a();
            case 4:
                return 5;
            case AbstractC1557c.f15657f /* 5 */:
                return 17;
            case AbstractC1557c.f15655d /* 6 */:
                return 30;
            case 7:
                return 6;
            case '\b':
                return 9;
            case AbstractC1557c.f15654c /* 9 */:
                return 20;
            case AbstractC1557c.f15656e /* 10 */:
                return 8;
            case 11:
                return 14;
            default:
                return 0;
        }
    }

    public static String b(int i5) {
        if (i5 == 32) {
            return "video/mp4v-es";
        }
        if (i5 == 33) {
            return "video/avc";
        }
        if (i5 == 35) {
            return "video/hevc";
        }
        if (i5 == 64) {
            return "audio/mp4a-latm";
        }
        if (i5 == 163) {
            return "video/wvc1";
        }
        if (i5 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i5 == 221) {
            return "audio/vorbis";
        }
        if (i5 == 165) {
            return "audio/ac3";
        }
        if (i5 == 166) {
            return "audio/eac3";
        }
        switch (i5) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            case 108:
                return "image/jpeg";
            default:
                switch (i5) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    public static K0 c(String str) {
        Matcher matcher = f15075b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String group = matcher.group(1);
        group.getClass();
        String group2 = matcher.group(2);
        try {
            Integer.parseInt(group, 16);
            return new K0(group2 != null ? Integer.parseInt(group2) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static String d(String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }

    public static int e(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if ("audio".equals(d(str))) {
            return 1;
        }
        if (h(str)) {
            return 2;
        }
        if (g(str)) {
            return 3;
        }
        if (f(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        ArrayList arrayList = f15074a;
        if (arrayList.size() <= 0) {
            return -1;
        }
        AbstractC0703a.p(arrayList.get(0));
        throw null;
    }

    public static boolean f(String str) {
        return "image".equals(d(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean g(String str) {
        return "text".equals(d(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    public static boolean h(String str) {
        return "video".equals(d(str));
    }

    public static String i(String str) {
        if (str == null) {
            return null;
        }
        String D4 = android.support.v4.media.session.b.D(str);
        D4.getClass();
        char c5 = 65535;
        switch (D4.hashCode()) {
            case -1007807498:
                if (D4.equals("audio/x-flac")) {
                    c5 = 0;
                    break;
                }
                break;
            case -979095690:
                if (D4.equals("application/x-mpegurl")) {
                    c5 = 1;
                    break;
                }
                break;
            case -586683234:
                if (D4.equals("audio/x-wav")) {
                    c5 = 2;
                    break;
                }
                break;
            case -432836268:
                if (D4.equals("audio/mpeg-l1")) {
                    c5 = 3;
                    break;
                }
                break;
            case -432836267:
                if (D4.equals("audio/mpeg-l2")) {
                    c5 = 4;
                    break;
                }
                break;
            case 187090231:
                if (D4.equals("audio/mp3")) {
                    c5 = 5;
                    break;
                }
                break;
        }
        switch (c5) {
            case 0:
                return "audio/flac";
            case 1:
                return "application/x-mpegURL";
            case 2:
                return "audio/wav";
            case 3:
                return "audio/mpeg-L1";
            case 4:
                return "audio/mpeg-L2";
            case AbstractC1557c.f15657f /* 5 */:
                return "audio/mpeg";
            default:
                return D4;
        }
    }
}
