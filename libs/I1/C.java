package I1;

import B2.C0045i;
import android.media.MediaCodecInfo;
import android.util.Pair;
import c3.AbstractC0582K;
import c3.C0579H;
import c3.f0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;
import u1.C1530q;
import u1.M;

/* loaded from: classes.dex */
public abstract class C {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f3102a = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f3103b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static int f3104c = -1;

    public static void a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (x1.y.f16720a < 26 && x1.y.f16721b.equals("R9") && arrayList.size() == 1 && ((n) arrayList.get(0)).f3154a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(n.h("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false));
            }
            Collections.sort(arrayList, new w(0, new v(1)));
        }
        int i5 = x1.y.f16720a;
        if (i5 < 21 && arrayList.size() > 1) {
            String str2 = ((n) arrayList.get(0)).f3154a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                Collections.sort(arrayList, new w(0, new v(2)));
            }
        }
        if (i5 >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((n) arrayList.get(0)).f3154a)) {
            return;
        }
        arrayList.add((n) arrayList.remove(0));
    }

    public static String b(C1530q c1530q) {
        Pair d5;
        if ("audio/eac3-joc".equals(c1530q.f15478n)) {
            return "audio/eac3";
        }
        if (!"video/dolby-vision".equals(c1530q.f15478n) || (d5 = d(c1530q)) == null) {
            return null;
        }
        int intValue = ((Integer) d5.first).intValue();
        if (intValue == 16 || intValue == 256) {
            return "video/hevc";
        }
        if (intValue == 512) {
            return "video/avc";
        }
        if (intValue == 1024) {
            return "video/av01";
        }
        return null;
    }

    public static String c(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x037f A[Catch: NumberFormatException -> 0x0390, TRY_LEAVE, TryCatch #3 {NumberFormatException -> 0x0390, blocks: (B:207:0x0334, B:209:0x0346, B:221:0x0365, B:224:0x037f), top: B:206:0x0334 }] */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0671  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair d(u1.C1530q r25) {
        /*
            Method dump skipped, instructions count: 2436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.C.d(u1.q):android.util.Pair");
    }

    public static synchronized List e(String str, boolean z4, boolean z5) {
        synchronized (C.class) {
            try {
                x xVar = new x(str, z4, z5);
                HashMap hashMap = f3103b;
                List list = (List) hashMap.get(xVar);
                if (list != null) {
                    return list;
                }
                int i5 = x1.y.f16720a;
                ArrayList f5 = f(xVar, i5 >= 21 ? new A(z4, z5) : new C0045i(6));
                if (z4 && f5.isEmpty() && 21 <= i5 && i5 <= 23) {
                    f5 = f(xVar, new C0045i(6));
                    if (!f5.isEmpty()) {
                        x1.c.x("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((n) f5.get(0)).f3154a);
                    }
                }
                a(str, f5);
                AbstractC0582K k5 = AbstractC0582K.k(f5);
                hashMap.put(xVar, k5);
                return k5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (r8 != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList f(I1.x r23, I1.z r24) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.C.f(I1.x, I1.z):java.util.ArrayList");
    }

    public static f0 g(v vVar, C1530q c1530q, boolean z4, boolean z5) {
        Iterable e5;
        String str = c1530q.f15478n;
        vVar.getClass();
        List e6 = e(str, z4, z5);
        String b5 = b(c1530q);
        if (b5 == null) {
            e5 = f0.f8859r;
        } else {
            vVar.getClass();
            e5 = e(b5, z4, z5);
        }
        C0579H j5 = AbstractC0582K.j();
        j5.d(e6);
        j5.d(e5);
        return j5.h();
    }

    public static boolean h(MediaCodecInfo mediaCodecInfo, String str, boolean z4, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z4 && str.endsWith(".secure"))) {
            return false;
        }
        int i5 = x1.y.f16720a;
        if (i5 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i5 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(x1.y.f16722c))) {
            String str3 = x1.y.f16721b;
            if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                return false;
            }
        }
        if (i5 == 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(x1.y.f16722c)) {
            String str4 = x1.y.f16721b;
            if (str4.startsWith("d2") || str4.startsWith("serrano") || str4.startsWith("jflte") || str4.startsWith("santos") || str4.startsWith("t0")) {
                return false;
            }
        }
        if (i5 == 19 && x1.y.f16721b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (i5 <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    public static boolean i(MediaCodecInfo mediaCodecInfo, String str) {
        boolean isSoftwareOnly;
        if (x1.y.f16720a >= 29) {
            isSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
            return isSoftwareOnly;
        }
        if ("audio".equals(M.d(str))) {
            return true;
        }
        String D4 = android.support.v4.media.session.b.D(mediaCodecInfo.getName());
        if (D4.startsWith("arc.")) {
            return false;
        }
        if (D4.startsWith("omx.google.") || D4.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((D4.startsWith("omx.sec.") && D4.contains(".sw.")) || D4.equals("omx.qcom.video.decoder.hevcswvdec") || D4.startsWith("c2.android.") || D4.startsWith("c2.google.")) {
            return true;
        }
        return (D4.startsWith("omx.") || D4.startsWith("c2.")) ? false : true;
    }

    public static int j() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i5;
        if (f3104c == -1) {
            int i6 = 0;
            List e5 = e("video/avc", false, false);
            n nVar = e5.isEmpty() ? null : (n) e5.get(0);
            if (nVar != null) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = nVar.f3157d;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                int length = codecProfileLevelArr.length;
                int i7 = 0;
                while (i6 < length) {
                    int i8 = codecProfileLevelArr[i6].level;
                    if (i8 != 1 && i8 != 2) {
                        switch (i8) {
                            case 8:
                            case 16:
                            case 32:
                                i5 = 101376;
                                break;
                            case 64:
                                i5 = 202752;
                                break;
                            case 128:
                            case 256:
                                i5 = 414720;
                                break;
                            case 512:
                                i5 = 921600;
                                break;
                            case 1024:
                                i5 = 1310720;
                                break;
                            case 2048:
                            case 4096:
                                i5 = 2097152;
                                break;
                            case 8192:
                                i5 = 2228224;
                                break;
                            case 16384:
                                i5 = 5652480;
                                break;
                            case 32768:
                            case 65536:
                                i5 = 9437184;
                                break;
                            case 131072:
                            case 262144:
                            case 524288:
                                i5 = 35651584;
                                break;
                            default:
                                i5 = -1;
                                break;
                        }
                    } else {
                        i5 = 25344;
                    }
                    i7 = Math.max(i5, i7);
                    i6++;
                }
                i6 = Math.max(i7, x1.y.f16720a >= 21 ? 345600 : 172800);
            }
            f3104c = i6;
        }
        return f3104c;
    }
}
