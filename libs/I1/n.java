package I1;

import D1.C0122g;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import u1.C1522i;
import u1.C1530q;
import u1.M;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f3154a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3155b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3156c;

    /* renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f3157d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f3158e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f3159f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f3160g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f3161h;

    public n(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z4, boolean z5, boolean z6) {
        str.getClass();
        this.f3154a = str;
        this.f3155b = str2;
        this.f3156c = str3;
        this.f3157d = codecCapabilities;
        this.f3160g = z4;
        this.f3158e = z5;
        this.f3159f = z6;
        this.f3161h = M.h(str2);
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i5, int i6, double d5) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(x1.y.f(i5, widthAlignment) * widthAlignment, x1.y.f(i6, heightAlignment) * heightAlignment);
        int i7 = point.x;
        int i8 = point.y;
        return (d5 == -1.0d || d5 < 1.0d) ? videoCapabilities.isSizeSupported(i7, i8) : videoCapabilities.areSizeAndRateSupported(i7, i8, Math.floor(d5));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if ("Nexus 10".equals(r1) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if ("OMX.Exynos.AVC.Decoder.secure".equals(r8) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static I1.n h(java.lang.String r8, java.lang.String r9, java.lang.String r10, android.media.MediaCodecInfo.CodecCapabilities r11, boolean r12, boolean r13, boolean r14, boolean r15) {
        /*
            I1.n r13 = new I1.n
            r14 = 0
            r0 = 1
            if (r11 == 0) goto L39
            java.lang.String r1 = "adaptive-playback"
            boolean r1 = r11.isFeatureSupported(r1)
            if (r1 == 0) goto L39
            int r1 = x1.y.f16720a
            r2 = 22
            if (r1 > r2) goto L37
            java.lang.String r1 = x1.y.f16723d
            java.lang.String r2 = "ODROID-XU3"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L26
            java.lang.String r2 = "Nexus 10"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L37
        L26:
            java.lang.String r1 = "OMX.Exynos.AVC.Decoder"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L39
            java.lang.String r1 = "OMX.Exynos.AVC.Decoder.secure"
            boolean r1 = r1.equals(r8)
            if (r1 == 0) goto L37
            goto L39
        L37:
            r6 = r0
            goto L3a
        L39:
            r6 = r14
        L3a:
            r1 = 21
            if (r11 == 0) goto L48
            int r2 = x1.y.f16720a
            if (r2 < r1) goto L48
            java.lang.String r2 = "tunneled-playback"
            boolean r2 = r11.isFeatureSupported(r2)
        L48:
            if (r15 != 0) goto L5b
            if (r11 == 0) goto L59
            int r15 = x1.y.f16720a
            if (r15 < r1) goto L59
            java.lang.String r15 = "secure-playback"
            boolean r15 = r11.isFeatureSupported(r15)
            if (r15 == 0) goto L59
            goto L5b
        L59:
            r7 = r14
            goto L5c
        L5b:
            r7 = r0
        L5c:
            r0 = r13
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.n.h(java.lang.String, java.lang.String, java.lang.String, android.media.MediaCodecInfo$CodecCapabilities, boolean, boolean, boolean, boolean):I1.n");
    }

    public final C0122g b(C1530q c1530q, C1530q c1530q2) {
        int i5 = !x1.y.a(c1530q.f15478n, c1530q2.f15478n) ? 8 : 0;
        if (this.f3161h) {
            if (c1530q.f15487w != c1530q2.f15487w) {
                i5 |= 1024;
            }
            if (!this.f3158e && (c1530q.f15484t != c1530q2.f15484t || c1530q.f15485u != c1530q2.f15485u)) {
                i5 |= 512;
            }
            C1522i c1522i = c1530q.f15455A;
            boolean e5 = C1522i.e(c1522i);
            C1522i c1522i2 = c1530q2.f15455A;
            if ((!e5 || !C1522i.e(c1522i2)) && !x1.y.a(c1522i, c1522i2)) {
                i5 |= 2048;
            }
            if (x1.y.f16723d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f3154a) && !c1530q.c(c1530q2)) {
                i5 |= 2;
            }
            if (i5 == 0) {
                return new C0122g(this.f3154a, c1530q, c1530q2, c1530q.c(c1530q2) ? 3 : 2, 0);
            }
        } else {
            if (c1530q.f15456B != c1530q2.f15456B) {
                i5 |= 4096;
            }
            if (c1530q.f15457C != c1530q2.f15457C) {
                i5 |= 8192;
            }
            if (c1530q.f15458D != c1530q2.f15458D) {
                i5 |= 16384;
            }
            String str = this.f3155b;
            if (i5 == 0 && "audio/mp4a-latm".equals(str)) {
                Pair d5 = C.d(c1530q);
                Pair d6 = C.d(c1530q2);
                if (d5 != null && d6 != null) {
                    int intValue = ((Integer) d5.first).intValue();
                    int intValue2 = ((Integer) d6.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new C0122g(this.f3154a, c1530q, c1530q2, 3, 0);
                    }
                }
            }
            if (!c1530q.c(c1530q2)) {
                i5 |= 32;
            }
            if ("audio/opus".equals(str)) {
                i5 |= 2;
            }
            if (i5 == 0) {
                return new C0122g(this.f3154a, c1530q, c1530q2, 1, 0);
            }
        }
        return new C0122g(this.f3154a, c1530q, c1530q2, 0, i5);
    }

    public final boolean c(C1530q c1530q, boolean z4) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Pair d5 = C.d(c1530q);
        if (d5 == null) {
            return true;
        }
        int intValue = ((Integer) d5.first).intValue();
        int intValue2 = ((Integer) d5.second).intValue();
        boolean equals = "video/dolby-vision".equals(c1530q.f15478n);
        int i5 = 8;
        String str = this.f3155b;
        if (equals) {
            if ("video/avc".equals(str)) {
                intValue2 = 0;
                intValue = 8;
            } else if ("video/hevc".equals(str)) {
                intValue2 = 0;
                intValue = 2;
            }
        }
        if (!this.f3161h && intValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f3157d;
        if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
        }
        if (x1.y.f16720a <= 23 && "video/x-vnd.on2.vp9".equals(str) && codecProfileLevelArr.length == 0) {
            int intValue3 = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : videoCapabilities.getBitrateRange().getUpper().intValue();
            if (intValue3 >= 180000000) {
                i5 = 1024;
            } else if (intValue3 >= 120000000) {
                i5 = 512;
            } else if (intValue3 >= 60000000) {
                i5 = 256;
            } else if (intValue3 >= 30000000) {
                i5 = 128;
            } else if (intValue3 >= 18000000) {
                i5 = 64;
            } else if (intValue3 >= 12000000) {
                i5 = 32;
            } else if (intValue3 >= 7200000) {
                i5 = 16;
            } else if (intValue3 < 3600000) {
                i5 = intValue3 >= 1800000 ? 4 : intValue3 >= 800000 ? 2 : 1;
            }
            MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
            codecProfileLevel.profile = 1;
            codecProfileLevel.level = i5;
            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : codecProfileLevelArr) {
            if (codecProfileLevel2.profile == intValue && (codecProfileLevel2.level >= intValue2 || !z4)) {
                if ("video/hevc".equals(str) && 2 == intValue) {
                    String str2 = x1.y.f16721b;
                    if (!"sailfish".equals(str2) && !"marlin".equals(str2)) {
                    }
                }
                return true;
            }
        }
        g("codec.profileLevel, " + c1530q.f15474j + ", " + this.f3156c);
        return false;
    }

    public final boolean d(C1530q c1530q) {
        int i5;
        String str = c1530q.f15478n;
        String str2 = this.f3155b;
        if (!(str2.equals(str) || str2.equals(C.b(c1530q))) || !c(c1530q, true)) {
            return false;
        }
        if (this.f3161h) {
            int i6 = c1530q.f15484t;
            if (i6 > 0 && (i5 = c1530q.f15485u) > 0) {
                if (x1.y.f16720a >= 21) {
                    return f(i6, i5, c1530q.f15486v);
                }
                r2 = i6 * i5 <= C.j();
                if (!r2) {
                    g("legacyFrameSize, " + i6 + "x" + i5);
                }
            }
            return r2;
        }
        int i7 = x1.y.f16720a;
        if (i7 < 21) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f3157d;
        int i8 = c1530q.f15457C;
        if (i8 != -1) {
            if (codecCapabilities == null) {
                g("sampleRate.caps");
            } else {
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    g("sampleRate.aCaps");
                } else if (!audioCapabilities.isSampleRateSupported(i8)) {
                    g("sampleRate.support, " + i8);
                }
            }
            return false;
        }
        int i9 = c1530q.f15456B;
        if (i9 == -1) {
            return true;
        }
        if (codecCapabilities == null) {
            g("channelCount.caps");
        } else {
            MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities2 == null) {
                g("channelCount.aCaps");
            } else {
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && ((i7 < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                    int i10 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
                    x1.c.x("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + this.f3154a + ", [" + maxInputChannelCount + " to " + i10 + "]");
                    maxInputChannelCount = i10;
                }
                if (maxInputChannelCount >= i9) {
                    return true;
                }
                g("channelCount.support, " + i9);
            }
        }
        return false;
    }

    public final boolean e(C1530q c1530q) {
        if (this.f3161h) {
            return this.f3158e;
        }
        Pair d5 = C.d(c1530q);
        return d5 != null && ((Integer) d5.first).intValue() == 42;
    }

    public final boolean f(int i5, int i6, double d5) {
        Boolean bool;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f3157d;
        if (codecCapabilities == null) {
            g("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            g("sizeAndRate.vCaps");
            return false;
        }
        int i7 = x1.y.f16720a;
        if (i7 >= 29) {
            int a5 = (i7 < 29 || ((bool = m4.l.f12698l) != null && bool.booleanValue())) ? 0 : o.a(videoCapabilities, i5, i6, d5);
            if (a5 == 2) {
                return true;
            }
            if (a5 == 1) {
                g("sizeAndRate.cover, " + i5 + "x" + i6 + "@" + d5);
                return false;
            }
        }
        if (!a(videoCapabilities, i5, i6, d5)) {
            if (i5 < i6) {
                String str = this.f3154a;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(x1.y.f16721b)) && a(videoCapabilities, i6, i5, d5)) {
                    x1.c.l("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i5 + "x" + i6 + "@" + d5) + "] [" + str + ", " + this.f3155b + "] [" + x1.y.f16724e + "]");
                }
            }
            g("sizeAndRate.support, " + i5 + "x" + i6 + "@" + d5);
            return false;
        }
        return true;
    }

    public final void g(String str) {
        x1.c.l("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f3154a + ", " + this.f3155b + "] [" + x1.y.f16724e + "]");
    }

    public final String toString() {
        return this.f3154a;
    }
}
