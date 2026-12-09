package o1;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import e4.l;
import f1.AbstractC0703a;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* renamed from: o1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1221g {

    /* renamed from: A, reason: collision with root package name */
    public static final byte[] f13005A;

    /* renamed from: B, reason: collision with root package name */
    public static final String[] f13006B;

    /* renamed from: C, reason: collision with root package name */
    public static final int[] f13007C;

    /* renamed from: D, reason: collision with root package name */
    public static final byte[] f13008D;

    /* renamed from: E, reason: collision with root package name */
    public static final C1218d f13009E;

    /* renamed from: F, reason: collision with root package name */
    public static final C1218d[][] f13010F;

    /* renamed from: G, reason: collision with root package name */
    public static final C1218d[] f13011G;
    public static final HashMap[] H;
    public static final HashMap[] I;

    /* renamed from: J, reason: collision with root package name */
    public static final HashSet f13012J;

    /* renamed from: K, reason: collision with root package name */
    public static final HashMap f13013K;

    /* renamed from: L, reason: collision with root package name */
    public static final Charset f13014L;

    /* renamed from: M, reason: collision with root package name */
    public static final byte[] f13015M;

    /* renamed from: N, reason: collision with root package name */
    public static final byte[] f13016N;

    /* renamed from: l, reason: collision with root package name */
    public static final boolean f13017l = Log.isLoggable("ExifInterface", 3);

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f13018m;

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f13019n;

    /* renamed from: o, reason: collision with root package name */
    public static final byte[] f13020o;

    /* renamed from: p, reason: collision with root package name */
    public static final byte[] f13021p;

    /* renamed from: q, reason: collision with root package name */
    public static final byte[] f13022q;

    /* renamed from: r, reason: collision with root package name */
    public static final byte[] f13023r;

    /* renamed from: s, reason: collision with root package name */
    public static final byte[] f13024s;

    /* renamed from: t, reason: collision with root package name */
    public static final byte[] f13025t;

    /* renamed from: u, reason: collision with root package name */
    public static final byte[] f13026u;

    /* renamed from: v, reason: collision with root package name */
    public static final byte[] f13027v;

    /* renamed from: w, reason: collision with root package name */
    public static final byte[] f13028w;

    /* renamed from: x, reason: collision with root package name */
    public static final byte[] f13029x;

    /* renamed from: y, reason: collision with root package name */
    public static final byte[] f13030y;

    /* renamed from: z, reason: collision with root package name */
    public static final byte[] f13031z;

    /* renamed from: a, reason: collision with root package name */
    public final FileDescriptor f13032a;

    /* renamed from: b, reason: collision with root package name */
    public final AssetManager.AssetInputStream f13033b;

    /* renamed from: c, reason: collision with root package name */
    public int f13034c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap[] f13035d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f13036e;

    /* renamed from: f, reason: collision with root package name */
    public ByteOrder f13037f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f13038g;

    /* renamed from: h, reason: collision with root package name */
    public int f13039h;

    /* renamed from: i, reason: collision with root package name */
    public int f13040i;

    /* renamed from: j, reason: collision with root package name */
    public int f13041j;

    /* renamed from: k, reason: collision with root package name */
    public int f13042k;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        f13018m = new int[]{8, 8, 8};
        f13019n = new int[]{8};
        f13020o = new byte[]{-1, -40, -1};
        f13021p = new byte[]{102, 116, 121, 112};
        f13022q = new byte[]{109, 105, 102, 49};
        f13023r = new byte[]{104, 101, 105, 99};
        f13024s = new byte[]{79, 76, 89, 77, 80, 0};
        f13025t = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        f13026u = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        f13027v = new byte[]{101, 88, 73, 102};
        f13028w = new byte[]{73, 72, 68, 82};
        f13029x = new byte[]{73, 69, 78, 68};
        f13030y = new byte[]{82, 73, 70, 70};
        f13031z = new byte[]{87, 69, 66, 80};
        f13005A = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        f13006B = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f13007C = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        f13008D = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        C1218d[] c1218dArr = {new C1218d(254, 4, "NewSubfileType"), new C1218d(255, 4, "SubfileType"), new C1218d("ImageWidth", 256, 3, 4), new C1218d("ImageLength", 257, 3, 4), new C1218d(258, 3, "BitsPerSample"), new C1218d(259, 3, "Compression"), new C1218d(262, 3, "PhotometricInterpretation"), new C1218d(270, 2, "ImageDescription"), new C1218d(271, 2, "Make"), new C1218d(272, 2, "Model"), new C1218d("StripOffsets", 273, 3, 4), new C1218d(274, 3, "Orientation"), new C1218d(277, 3, "SamplesPerPixel"), new C1218d("RowsPerStrip", 278, 3, 4), new C1218d("StripByteCounts", 279, 3, 4), new C1218d(282, 5, "XResolution"), new C1218d(283, 5, "YResolution"), new C1218d(284, 3, "PlanarConfiguration"), new C1218d(296, 3, "ResolutionUnit"), new C1218d(301, 3, "TransferFunction"), new C1218d(305, 2, "Software"), new C1218d(306, 2, "DateTime"), new C1218d(315, 2, "Artist"), new C1218d(318, 5, "WhitePoint"), new C1218d(319, 5, "PrimaryChromaticities"), new C1218d(330, 4, "SubIFDPointer"), new C1218d(513, 4, "JPEGInterchangeFormat"), new C1218d(514, 4, "JPEGInterchangeFormatLength"), new C1218d(529, 5, "YCbCrCoefficients"), new C1218d(530, 3, "YCbCrSubSampling"), new C1218d(531, 3, "YCbCrPositioning"), new C1218d(532, 5, "ReferenceBlackWhite"), new C1218d(33432, 2, "Copyright"), new C1218d(34665, 4, "ExifIFDPointer"), new C1218d(34853, 4, "GPSInfoIFDPointer"), new C1218d(4, 4, "SensorTopBorder"), new C1218d(5, 4, "SensorLeftBorder"), new C1218d(6, 4, "SensorBottomBorder"), new C1218d(7, 4, "SensorRightBorder"), new C1218d(23, 3, "ISO"), new C1218d(46, 7, "JpgFromRaw"), new C1218d(700, 1, "Xmp")};
        C1218d[] c1218dArr2 = {new C1218d(33434, 5, "ExposureTime"), new C1218d(33437, 5, "FNumber"), new C1218d(34850, 3, "ExposureProgram"), new C1218d(34852, 2, "SpectralSensitivity"), new C1218d(34855, 3, "PhotographicSensitivity"), new C1218d(34856, 7, "OECF"), new C1218d(34864, 3, "SensitivityType"), new C1218d(34865, 4, "StandardOutputSensitivity"), new C1218d(34866, 4, "RecommendedExposureIndex"), new C1218d(34867, 4, "ISOSpeed"), new C1218d(34868, 4, "ISOSpeedLatitudeyyy"), new C1218d(34869, 4, "ISOSpeedLatitudezzz"), new C1218d(36864, 2, "ExifVersion"), new C1218d(36867, 2, "DateTimeOriginal"), new C1218d(36868, 2, "DateTimeDigitized"), new C1218d(36880, 2, "OffsetTime"), new C1218d(36881, 2, "OffsetTimeOriginal"), new C1218d(36882, 2, "OffsetTimeDigitized"), new C1218d(37121, 7, "ComponentsConfiguration"), new C1218d(37122, 5, "CompressedBitsPerPixel"), new C1218d(37377, 10, "ShutterSpeedValue"), new C1218d(37378, 5, "ApertureValue"), new C1218d(37379, 10, "BrightnessValue"), new C1218d(37380, 10, "ExposureBiasValue"), new C1218d(37381, 5, "MaxApertureValue"), new C1218d(37382, 5, "SubjectDistance"), new C1218d(37383, 3, "MeteringMode"), new C1218d(37384, 3, "LightSource"), new C1218d(37385, 3, "Flash"), new C1218d(37386, 5, "FocalLength"), new C1218d(37396, 3, "SubjectArea"), new C1218d(37500, 7, "MakerNote"), new C1218d(37510, 7, "UserComment"), new C1218d(37520, 2, "SubSecTime"), new C1218d(37521, 2, "SubSecTimeOriginal"), new C1218d(37522, 2, "SubSecTimeDigitized"), new C1218d(40960, 7, "FlashpixVersion"), new C1218d(40961, 3, "ColorSpace"), new C1218d("PixelXDimension", 40962, 3, 4), new C1218d("PixelYDimension", 40963, 3, 4), new C1218d(40964, 2, "RelatedSoundFile"), new C1218d(40965, 4, "InteroperabilityIFDPointer"), new C1218d(41483, 5, "FlashEnergy"), new C1218d(41484, 7, "SpatialFrequencyResponse"), new C1218d(41486, 5, "FocalPlaneXResolution"), new C1218d(41487, 5, "FocalPlaneYResolution"), new C1218d(41488, 3, "FocalPlaneResolutionUnit"), new C1218d(41492, 3, "SubjectLocation"), new C1218d(41493, 5, "ExposureIndex"), new C1218d(41495, 3, "SensingMethod"), new C1218d(41728, 7, "FileSource"), new C1218d(41729, 7, "SceneType"), new C1218d(41730, 7, "CFAPattern"), new C1218d(41985, 3, "CustomRendered"), new C1218d(41986, 3, "ExposureMode"), new C1218d(41987, 3, "WhiteBalance"), new C1218d(41988, 5, "DigitalZoomRatio"), new C1218d(41989, 3, "FocalLengthIn35mmFilm"), new C1218d(41990, 3, "SceneCaptureType"), new C1218d(41991, 3, "GainControl"), new C1218d(41992, 3, "Contrast"), new C1218d(41993, 3, "Saturation"), new C1218d(41994, 3, "Sharpness"), new C1218d(41995, 7, "DeviceSettingDescription"), new C1218d(41996, 3, "SubjectDistanceRange"), new C1218d(42016, 2, "ImageUniqueID"), new C1218d(42032, 2, "CameraOwnerName"), new C1218d(42033, 2, "BodySerialNumber"), new C1218d(42034, 5, "LensSpecification"), new C1218d(42035, 2, "LensMake"), new C1218d(42036, 2, "LensModel"), new C1218d(42240, 5, "Gamma"), new C1218d(50706, 1, "DNGVersion"), new C1218d("DefaultCropSize", 50720, 3, 4)};
        C1218d[] c1218dArr3 = {new C1218d(0, 1, "GPSVersionID"), new C1218d(1, 2, "GPSLatitudeRef"), new C1218d("GPSLatitude", 2, 5, 10), new C1218d(3, 2, "GPSLongitudeRef"), new C1218d("GPSLongitude", 4, 5, 10), new C1218d(5, 1, "GPSAltitudeRef"), new C1218d(6, 5, "GPSAltitude"), new C1218d(7, 5, "GPSTimeStamp"), new C1218d(8, 2, "GPSSatellites"), new C1218d(9, 2, "GPSStatus"), new C1218d(10, 2, "GPSMeasureMode"), new C1218d(11, 5, "GPSDOP"), new C1218d(12, 2, "GPSSpeedRef"), new C1218d(13, 5, "GPSSpeed"), new C1218d(14, 2, "GPSTrackRef"), new C1218d(15, 5, "GPSTrack"), new C1218d(16, 2, "GPSImgDirectionRef"), new C1218d(17, 5, "GPSImgDirection"), new C1218d(18, 2, "GPSMapDatum"), new C1218d(19, 2, "GPSDestLatitudeRef"), new C1218d(20, 5, "GPSDestLatitude"), new C1218d(21, 2, "GPSDestLongitudeRef"), new C1218d(22, 5, "GPSDestLongitude"), new C1218d(23, 2, "GPSDestBearingRef"), new C1218d(24, 5, "GPSDestBearing"), new C1218d(25, 2, "GPSDestDistanceRef"), new C1218d(26, 5, "GPSDestDistance"), new C1218d(27, 7, "GPSProcessingMethod"), new C1218d(28, 7, "GPSAreaInformation"), new C1218d(29, 2, "GPSDateStamp"), new C1218d(30, 3, "GPSDifferential"), new C1218d(31, 5, "GPSHPositioningError")};
        C1218d[] c1218dArr4 = {new C1218d(1, 2, "InteroperabilityIndex")};
        C1218d[] c1218dArr5 = {new C1218d(254, 4, "NewSubfileType"), new C1218d(255, 4, "SubfileType"), new C1218d("ThumbnailImageWidth", 256, 3, 4), new C1218d("ThumbnailImageLength", 257, 3, 4), new C1218d(258, 3, "BitsPerSample"), new C1218d(259, 3, "Compression"), new C1218d(262, 3, "PhotometricInterpretation"), new C1218d(270, 2, "ImageDescription"), new C1218d(271, 2, "Make"), new C1218d(272, 2, "Model"), new C1218d("StripOffsets", 273, 3, 4), new C1218d(274, 3, "ThumbnailOrientation"), new C1218d(277, 3, "SamplesPerPixel"), new C1218d("RowsPerStrip", 278, 3, 4), new C1218d("StripByteCounts", 279, 3, 4), new C1218d(282, 5, "XResolution"), new C1218d(283, 5, "YResolution"), new C1218d(284, 3, "PlanarConfiguration"), new C1218d(296, 3, "ResolutionUnit"), new C1218d(301, 3, "TransferFunction"), new C1218d(305, 2, "Software"), new C1218d(306, 2, "DateTime"), new C1218d(315, 2, "Artist"), new C1218d(318, 5, "WhitePoint"), new C1218d(319, 5, "PrimaryChromaticities"), new C1218d(330, 4, "SubIFDPointer"), new C1218d(513, 4, "JPEGInterchangeFormat"), new C1218d(514, 4, "JPEGInterchangeFormatLength"), new C1218d(529, 5, "YCbCrCoefficients"), new C1218d(530, 3, "YCbCrSubSampling"), new C1218d(531, 3, "YCbCrPositioning"), new C1218d(532, 5, "ReferenceBlackWhite"), new C1218d(33432, 2, "Copyright"), new C1218d(34665, 4, "ExifIFDPointer"), new C1218d(34853, 4, "GPSInfoIFDPointer"), new C1218d(50706, 1, "DNGVersion"), new C1218d("DefaultCropSize", 50720, 3, 4)};
        f13009E = new C1218d(273, 3, "StripOffsets");
        f13010F = new C1218d[][]{c1218dArr, c1218dArr2, c1218dArr3, c1218dArr4, c1218dArr5, c1218dArr, new C1218d[]{new C1218d(256, 7, "ThumbnailImage"), new C1218d(8224, 4, "CameraSettingsIFDPointer"), new C1218d(8256, 4, "ImageProcessingIFDPointer")}, new C1218d[]{new C1218d(257, 4, "PreviewImageStart"), new C1218d(258, 4, "PreviewImageLength")}, new C1218d[]{new C1218d(4371, 3, "AspectFrame")}, new C1218d[]{new C1218d(55, 3, "ColorSpace")}};
        f13011G = new C1218d[]{new C1218d(330, 4, "SubIFDPointer"), new C1218d(34665, 4, "ExifIFDPointer"), new C1218d(34853, 4, "GPSInfoIFDPointer"), new C1218d(40965, 4, "InteroperabilityIFDPointer"), new C1218d(8224, 1, "CameraSettingsIFDPointer"), new C1218d(8256, 1, "ImageProcessingIFDPointer")};
        H = new HashMap[10];
        I = new HashMap[10];
        f13012J = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f13013K = new HashMap();
        Charset forName = Charset.forName("US-ASCII");
        f13014L = forName;
        f13015M = "Exif\u0000\u0000".getBytes(forName);
        f13016N = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i5 = 0;
        while (true) {
            C1218d[][] c1218dArr6 = f13010F;
            if (i5 >= c1218dArr6.length) {
                HashMap hashMap = f13013K;
                C1218d[] c1218dArr7 = f13011G;
                hashMap.put(Integer.valueOf(c1218dArr7[0].f12999a), 5);
                hashMap.put(Integer.valueOf(c1218dArr7[1].f12999a), 1);
                hashMap.put(Integer.valueOf(c1218dArr7[2].f12999a), 2);
                hashMap.put(Integer.valueOf(c1218dArr7[3].f12999a), 3);
                hashMap.put(Integer.valueOf(c1218dArr7[4].f12999a), 7);
                hashMap.put(Integer.valueOf(c1218dArr7[5].f12999a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            H[i5] = new HashMap();
            I[i5] = new HashMap();
            for (C1218d c1218d : c1218dArr6[i5]) {
                H[i5].put(Integer.valueOf(c1218d.f12999a), c1218d);
                I[i5].put(c1218d.f13000b, c1218d);
            }
            i5++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ed A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8 A[Catch: all -> 0x005e, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x005e, blocks: (B:6:0x004f, B:8:0x0052, B:10:0x0067, B:16:0x0084, B:18:0x008f, B:19:0x00a5, B:28:0x0096, B:31:0x009e, B:32:0x00a2, B:33:0x00af, B:35:0x00b8, B:37:0x00be, B:39:0x00c4, B:41:0x00ca, B:51:0x00d8), top: B:5:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1221g(java.io.InputStream r10) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.C1221g.<init>(java.io.InputStream):void");
    }

    public static ByteOrder q(C1216b c1216b) {
        short readShort = c1216b.readShort();
        boolean z4 = f13017l;
        if (readShort == 18761) {
            if (z4) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            if (z4) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
    }

    public final void a() {
        String b5 = b("DateTimeOriginal");
        HashMap[] hashMapArr = this.f13035d;
        if (b5 != null && b("DateTime") == null) {
            HashMap hashMap = hashMapArr[0];
            byte[] bytes = b5.concat("\u0000").getBytes(f13014L);
            hashMap.put("DateTime", new C1217c(bytes, 2, bytes.length));
        }
        if (b("ImageWidth") == null) {
            hashMapArr[0].put("ImageWidth", C1217c.a(0L, this.f13037f));
        }
        if (b("ImageLength") == null) {
            hashMapArr[0].put("ImageLength", C1217c.a(0L, this.f13037f));
        }
        if (b("Orientation") == null) {
            hashMapArr[0].put("Orientation", C1217c.a(0L, this.f13037f));
        }
        if (b("LightSource") == null) {
            hashMapArr[1].put("LightSource", C1217c.a(0L, this.f13037f));
        }
    }

    public final String b(String str) {
        C1217c c5 = c(str);
        if (c5 != null) {
            if (!f13012J.contains(str)) {
                return c5.f(this.f13037f);
            }
            if (str.equals("GPSTimeStamp")) {
                int i5 = c5.f12995a;
                if (i5 != 5 && i5 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i5);
                    return null;
                }
                C1219e[] c1219eArr = (C1219e[]) c5.g(this.f13037f);
                if (c1219eArr == null || c1219eArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(c1219eArr));
                    return null;
                }
                C1219e c1219e = c1219eArr[0];
                Integer valueOf = Integer.valueOf((int) (((float) c1219e.f13003a) / ((float) c1219e.f13004b)));
                C1219e c1219e2 = c1219eArr[1];
                Integer valueOf2 = Integer.valueOf((int) (((float) c1219e2.f13003a) / ((float) c1219e2.f13004b)));
                C1219e c1219e3 = c1219eArr[2];
                return String.format("%02d:%02d:%02d", valueOf, valueOf2, Integer.valueOf((int) (((float) c1219e3.f13003a) / ((float) c1219e3.f13004b))));
            }
            try {
                return Double.toString(c5.d(this.f13037f));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final C1217c c(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            if (f13017l) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i5 = 0; i5 < f13010F.length; i5++) {
            C1217c c1217c = (C1217c) this.f13035d[i5].get(str);
            if (c1217c != null) {
                return c1217c;
            }
        }
        return null;
    }

    public final void d(C1220f c1220f) {
        String str;
        String str2;
        String str3;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                AbstractC1223i.a(mediaMetadataRetriever, new C1215a(c1220f));
                String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
                String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
                String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
                String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(extractMetadata3)) {
                    str = mediaMetadataRetriever.extractMetadata(29);
                    str2 = mediaMetadataRetriever.extractMetadata(30);
                    str3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(extractMetadata4)) {
                    str = mediaMetadataRetriever.extractMetadata(18);
                    str2 = mediaMetadataRetriever.extractMetadata(19);
                    str3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                }
                HashMap[] hashMapArr = this.f13035d;
                if (str != null) {
                    hashMapArr[0].put("ImageWidth", C1217c.c(Integer.parseInt(str), this.f13037f));
                }
                if (str2 != null) {
                    hashMapArr[0].put("ImageLength", C1217c.c(Integer.parseInt(str2), this.f13037f));
                }
                if (str3 != null) {
                    int parseInt = Integer.parseInt(str3);
                    hashMapArr[0].put("Orientation", C1217c.c(parseInt != 90 ? parseInt != 180 ? parseInt != 270 ? 1 : 8 : 3 : 6, this.f13037f));
                }
                if (extractMetadata != null && extractMetadata2 != null) {
                    int parseInt2 = Integer.parseInt(extractMetadata);
                    int parseInt3 = Integer.parseInt(extractMetadata2);
                    if (parseInt3 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    c1220f.c(parseInt2);
                    byte[] bArr = new byte[6];
                    c1220f.readFully(bArr);
                    int i5 = parseInt2 + 6;
                    int i6 = parseInt3 - 6;
                    if (!Arrays.equals(bArr, f13015M)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i6];
                    c1220f.readFully(bArr2);
                    this.f13039h = i5;
                    r(bArr2, 0);
                }
                if (f13017l) {
                    Log.d("ExifInterface", "Heif meta: " + str + "x" + str2 + ", rotation " + str3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x009e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x00a1. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x00a4. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0182 A[LOOP:0: B:9:0x0034->B:32:0x0182, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x018a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(o1.C1216b r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.C1221g.e(o1.b, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x00bb, code lost:
    
        if (r8 != null) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012e  */
    /* JADX WARN: Type inference failed for: r8v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int f(java.io.BufferedInputStream r18) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.C1221g.f(java.io.BufferedInputStream):int");
    }

    public final void g(C1220f c1220f) {
        int i5;
        int i6;
        j(c1220f);
        HashMap[] hashMapArr = this.f13035d;
        C1217c c1217c = (C1217c) hashMapArr[1].get("MakerNote");
        if (c1217c != null) {
            C1220f c1220f2 = new C1220f(c1217c.f12998d);
            c1220f2.f12992p = this.f13037f;
            byte[] bArr = f13024s;
            byte[] bArr2 = new byte[bArr.length];
            c1220f2.readFully(bArr2);
            c1220f2.c(0L);
            byte[] bArr3 = f13025t;
            byte[] bArr4 = new byte[bArr3.length];
            c1220f2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c1220f2.c(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c1220f2.c(12L);
            }
            s(c1220f2, 6);
            C1217c c1217c2 = (C1217c) hashMapArr[7].get("PreviewImageStart");
            C1217c c1217c3 = (C1217c) hashMapArr[7].get("PreviewImageLength");
            if (c1217c2 != null && c1217c3 != null) {
                hashMapArr[5].put("JPEGInterchangeFormat", c1217c2);
                hashMapArr[5].put("JPEGInterchangeFormatLength", c1217c3);
            }
            C1217c c1217c4 = (C1217c) hashMapArr[8].get("AspectFrame");
            if (c1217c4 != null) {
                int[] iArr = (int[]) c1217c4.g(this.f13037f);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i7 = iArr[2];
                int i8 = iArr[0];
                if (i7 <= i8 || (i5 = iArr[3]) <= (i6 = iArr[1])) {
                    return;
                }
                int i9 = (i7 - i8) + 1;
                int i10 = (i5 - i6) + 1;
                if (i9 < i10) {
                    int i11 = i9 + i10;
                    i10 = i11 - i10;
                    i9 = i11 - i10;
                }
                C1217c c5 = C1217c.c(i9, this.f13037f);
                C1217c c6 = C1217c.c(i10, this.f13037f);
                hashMapArr[0].put("ImageWidth", c5);
                hashMapArr[0].put("ImageLength", c6);
            }
        }
    }

    public final void h(C1216b c1216b) {
        if (f13017l) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + c1216b);
        }
        c1216b.f12992p = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f13026u;
        c1216b.b(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int readInt = c1216b.readInt();
                byte[] bArr2 = new byte[4];
                c1216b.readFully(bArr2);
                int i5 = length + 8;
                if (i5 == 16 && !Arrays.equals(bArr2, f13028w)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f13029x)) {
                    return;
                }
                if (Arrays.equals(bArr2, f13027v)) {
                    byte[] bArr3 = new byte[readInt];
                    c1216b.readFully(bArr3);
                    int readInt2 = c1216b.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == readInt2) {
                        this.f13039h = i5;
                        r(bArr3, 0);
                        x();
                        u(new C1216b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                }
                int i6 = readInt + 4;
                c1216b.b(i6);
                length = i5 + i6;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void i(C1216b c1216b) {
        boolean z4 = f13017l;
        if (z4) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + c1216b);
        }
        c1216b.b(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        c1216b.readFully(bArr);
        c1216b.readFully(bArr2);
        c1216b.readFully(bArr3);
        int i5 = ByteBuffer.wrap(bArr).getInt();
        int i6 = ByteBuffer.wrap(bArr2).getInt();
        int i7 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i6];
        c1216b.b(i5 - c1216b.f12991o);
        c1216b.readFully(bArr4);
        e(new C1216b(bArr4), i5, 5);
        c1216b.b(i7 - c1216b.f12991o);
        c1216b.f12992p = ByteOrder.BIG_ENDIAN;
        int readInt = c1216b.readInt();
        if (z4) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i8 = 0; i8 < readInt; i8++) {
            int readUnsignedShort = c1216b.readUnsignedShort();
            int readUnsignedShort2 = c1216b.readUnsignedShort();
            if (readUnsignedShort == f13009E.f12999a) {
                short readShort = c1216b.readShort();
                short readShort2 = c1216b.readShort();
                C1217c c5 = C1217c.c(readShort, this.f13037f);
                C1217c c6 = C1217c.c(readShort2, this.f13037f);
                HashMap[] hashMapArr = this.f13035d;
                hashMapArr[0].put("ImageLength", c5);
                hashMapArr[0].put("ImageWidth", c6);
                if (z4) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            c1216b.b(readUnsignedShort2);
        }
    }

    public final void j(C1220f c1220f) {
        o(c1220f);
        s(c1220f, 0);
        w(c1220f, 0);
        w(c1220f, 5);
        w(c1220f, 4);
        x();
        if (this.f13034c == 8) {
            HashMap[] hashMapArr = this.f13035d;
            C1217c c1217c = (C1217c) hashMapArr[1].get("MakerNote");
            if (c1217c != null) {
                C1220f c1220f2 = new C1220f(c1217c.f12998d);
                c1220f2.f12992p = this.f13037f;
                c1220f2.b(6);
                s(c1220f2, 9);
                C1217c c1217c2 = (C1217c) hashMapArr[9].get("ColorSpace");
                if (c1217c2 != null) {
                    hashMapArr[1].put("ColorSpace", c1217c2);
                }
            }
        }
    }

    public final void k(C1220f c1220f) {
        if (f13017l) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + c1220f);
        }
        j(c1220f);
        HashMap[] hashMapArr = this.f13035d;
        C1217c c1217c = (C1217c) hashMapArr[0].get("JpgFromRaw");
        if (c1217c != null) {
            e(new C1216b(c1217c.f12998d), (int) c1217c.f12997c, 5);
        }
        C1217c c1217c2 = (C1217c) hashMapArr[0].get("ISO");
        C1217c c1217c3 = (C1217c) hashMapArr[1].get("PhotographicSensitivity");
        if (c1217c2 == null || c1217c3 != null) {
            return;
        }
        hashMapArr[1].put("PhotographicSensitivity", c1217c2);
    }

    public final void l(C1216b c1216b) {
        if (f13017l) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + c1216b);
        }
        c1216b.f12992p = ByteOrder.LITTLE_ENDIAN;
        c1216b.b(f13030y.length);
        int readInt = c1216b.readInt() + 8;
        byte[] bArr = f13031z;
        c1216b.b(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                c1216b.readFully(bArr2);
                int readInt2 = c1216b.readInt();
                int i5 = length + 8;
                if (Arrays.equals(f13005A, bArr2)) {
                    byte[] bArr3 = new byte[readInt2];
                    c1216b.readFully(bArr3);
                    this.f13039h = i5;
                    r(bArr3, 0);
                    u(new C1216b(bArr3));
                    return;
                }
                if (readInt2 % 2 == 1) {
                    readInt2++;
                }
                length = i5 + readInt2;
                if (length == readInt) {
                    return;
                }
                if (length > readInt) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                c1216b.b(readInt2);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void m(C1216b c1216b, HashMap hashMap) {
        C1217c c1217c = (C1217c) hashMap.get("JPEGInterchangeFormat");
        C1217c c1217c2 = (C1217c) hashMap.get("JPEGInterchangeFormatLength");
        if (c1217c == null || c1217c2 == null) {
            return;
        }
        int e5 = c1217c.e(this.f13037f);
        int e6 = c1217c2.e(this.f13037f);
        if (this.f13034c == 7) {
            e5 += this.f13040i;
        }
        if (e5 > 0 && e6 > 0 && this.f13033b == null && this.f13032a == null) {
            c1216b.b(e5);
            c1216b.readFully(new byte[e6]);
        }
        if (f13017l) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + e5 + ", length: " + e6);
        }
    }

    public final boolean n(HashMap hashMap) {
        C1217c c1217c = (C1217c) hashMap.get("ImageLength");
        C1217c c1217c2 = (C1217c) hashMap.get("ImageWidth");
        if (c1217c == null || c1217c2 == null) {
            return false;
        }
        return c1217c.e(this.f13037f) <= 512 && c1217c2.e(this.f13037f) <= 512;
    }

    public final void o(C1216b c1216b) {
        ByteOrder q5 = q(c1216b);
        this.f13037f = q5;
        c1216b.f12992p = q5;
        int readUnsignedShort = c1216b.readUnsignedShort();
        int i5 = this.f13034c;
        if (i5 != 7 && i5 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = c1216b.readInt();
        if (readInt < 8) {
            throw new IOException(AbstractC0703a.g("Invalid first Ifd offset: ", readInt));
        }
        int i6 = readInt - 8;
        if (i6 > 0) {
            c1216b.b(i6);
        }
    }

    public final void p() {
        int i5 = 0;
        while (true) {
            HashMap[] hashMapArr = this.f13035d;
            if (i5 >= hashMapArr.length) {
                return;
            }
            StringBuilder j5 = AbstractC0703a.j("The size of tag group[", i5, "]: ");
            j5.append(hashMapArr[i5].size());
            Log.d("ExifInterface", j5.toString());
            for (Map.Entry entry : hashMapArr[i5].entrySet()) {
                C1217c c1217c = (C1217c) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + c1217c.toString() + ", tagValue: '" + c1217c.f(this.f13037f) + "'");
            }
            i5++;
        }
    }

    public final void r(byte[] bArr, int i5) {
        C1220f c1220f = new C1220f(bArr);
        o(c1220f);
        s(c1220f, i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0294  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(o1.C1220f r29, int r30) {
        /*
            Method dump skipped, instructions count: 950
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.C1221g.s(o1.f, int):void");
    }

    public final void t(String str, int i5, String str2) {
        HashMap[] hashMapArr = this.f13035d;
        if (hashMapArr[i5].isEmpty() || hashMapArr[i5].get(str) == null) {
            return;
        }
        HashMap hashMap = hashMapArr[i5];
        hashMap.put(str2, hashMap.get(str));
        hashMapArr[i5].remove(str);
    }

    public final void u(C1216b c1216b) {
        C1217c c1217c;
        int e5;
        HashMap hashMap = this.f13035d[4];
        C1217c c1217c2 = (C1217c) hashMap.get("Compression");
        if (c1217c2 == null) {
            m(c1216b, hashMap);
            return;
        }
        int e6 = c1217c2.e(this.f13037f);
        if (e6 != 1) {
            if (e6 == 6) {
                m(c1216b, hashMap);
                return;
            } else if (e6 != 7) {
                return;
            }
        }
        C1217c c1217c3 = (C1217c) hashMap.get("BitsPerSample");
        if (c1217c3 != null) {
            int[] iArr = (int[]) c1217c3.g(this.f13037f);
            int[] iArr2 = f13018m;
            if (Arrays.equals(iArr2, iArr) || (this.f13034c == 3 && (c1217c = (C1217c) hashMap.get("PhotometricInterpretation")) != null && (((e5 = c1217c.e(this.f13037f)) == 1 && Arrays.equals(iArr, f13019n)) || (e5 == 6 && Arrays.equals(iArr, iArr2))))) {
                C1217c c1217c4 = (C1217c) hashMap.get("StripOffsets");
                C1217c c1217c5 = (C1217c) hashMap.get("StripByteCounts");
                if (c1217c4 == null || c1217c5 == null) {
                    return;
                }
                long[] u4 = l.u(c1217c4.g(this.f13037f));
                long[] u5 = l.u(c1217c5.g(this.f13037f));
                if (u4 == null || u4.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (u5 == null || u5.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (u4.length != u5.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j5 = 0;
                for (long j6 : u5) {
                    j5 += j6;
                }
                byte[] bArr = new byte[(int) j5];
                this.f13038g = true;
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < u4.length; i7++) {
                    int i8 = (int) u4[i7];
                    int i9 = (int) u5[i7];
                    if (i7 < u4.length - 1 && i8 + i9 != u4[i7 + 1]) {
                        this.f13038g = false;
                    }
                    int i10 = i8 - i5;
                    if (i10 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    try {
                        c1216b.b(i10);
                        int i11 = i5 + i10;
                        byte[] bArr2 = new byte[i9];
                        try {
                            c1216b.readFully(bArr2);
                            i5 = i11 + i9;
                            System.arraycopy(bArr2, 0, bArr, i6, i9);
                            i6 += i9;
                        } catch (EOFException unused) {
                            Log.d("ExifInterface", "Failed to read " + i9 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d("ExifInterface", "Failed to skip " + i10 + " bytes.");
                        return;
                    }
                }
                if (this.f13038g) {
                    long j7 = u4[0];
                    return;
                }
                return;
            }
        }
        if (f13017l) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void v(int i5, int i6) {
        HashMap[] hashMapArr = this.f13035d;
        boolean isEmpty = hashMapArr[i5].isEmpty();
        boolean z4 = f13017l;
        if (isEmpty || hashMapArr[i6].isEmpty()) {
            if (z4) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        C1217c c1217c = (C1217c) hashMapArr[i5].get("ImageLength");
        C1217c c1217c2 = (C1217c) hashMapArr[i5].get("ImageWidth");
        C1217c c1217c3 = (C1217c) hashMapArr[i6].get("ImageLength");
        C1217c c1217c4 = (C1217c) hashMapArr[i6].get("ImageWidth");
        if (c1217c == null || c1217c2 == null) {
            if (z4) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (c1217c3 == null || c1217c4 == null) {
            if (z4) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int e5 = c1217c.e(this.f13037f);
        int e6 = c1217c2.e(this.f13037f);
        int e7 = c1217c3.e(this.f13037f);
        int e8 = c1217c4.e(this.f13037f);
        if (e5 >= e7 || e6 >= e8) {
            return;
        }
        HashMap hashMap = hashMapArr[i5];
        hashMapArr[i5] = hashMapArr[i6];
        hashMapArr[i6] = hashMap;
    }

    public final void w(C1220f c1220f, int i5) {
        C1217c c5;
        C1217c c6;
        HashMap[] hashMapArr = this.f13035d;
        C1217c c1217c = (C1217c) hashMapArr[i5].get("DefaultCropSize");
        C1217c c1217c2 = (C1217c) hashMapArr[i5].get("SensorTopBorder");
        C1217c c1217c3 = (C1217c) hashMapArr[i5].get("SensorLeftBorder");
        C1217c c1217c4 = (C1217c) hashMapArr[i5].get("SensorBottomBorder");
        C1217c c1217c5 = (C1217c) hashMapArr[i5].get("SensorRightBorder");
        if (c1217c != null) {
            if (c1217c.f12995a == 5) {
                C1219e[] c1219eArr = (C1219e[]) c1217c.g(this.f13037f);
                if (c1219eArr == null || c1219eArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(c1219eArr));
                    return;
                }
                c5 = C1217c.b(c1219eArr[0], this.f13037f);
                c6 = C1217c.b(c1219eArr[1], this.f13037f);
            } else {
                int[] iArr = (int[]) c1217c.g(this.f13037f);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                c5 = C1217c.c(iArr[0], this.f13037f);
                c6 = C1217c.c(iArr[1], this.f13037f);
            }
            hashMapArr[i5].put("ImageWidth", c5);
            hashMapArr[i5].put("ImageLength", c6);
            return;
        }
        if (c1217c2 != null && c1217c3 != null && c1217c4 != null && c1217c5 != null) {
            int e5 = c1217c2.e(this.f13037f);
            int e6 = c1217c4.e(this.f13037f);
            int e7 = c1217c5.e(this.f13037f);
            int e8 = c1217c3.e(this.f13037f);
            if (e6 <= e5 || e7 <= e8) {
                return;
            }
            C1217c c7 = C1217c.c(e6 - e5, this.f13037f);
            C1217c c8 = C1217c.c(e7 - e8, this.f13037f);
            hashMapArr[i5].put("ImageLength", c7);
            hashMapArr[i5].put("ImageWidth", c8);
            return;
        }
        C1217c c1217c6 = (C1217c) hashMapArr[i5].get("ImageLength");
        C1217c c1217c7 = (C1217c) hashMapArr[i5].get("ImageWidth");
        if (c1217c6 == null || c1217c7 == null) {
            C1217c c1217c8 = (C1217c) hashMapArr[i5].get("JPEGInterchangeFormat");
            C1217c c1217c9 = (C1217c) hashMapArr[i5].get("JPEGInterchangeFormatLength");
            if (c1217c8 == null || c1217c9 == null) {
                return;
            }
            int e9 = c1217c8.e(this.f13037f);
            int e10 = c1217c8.e(this.f13037f);
            c1220f.c(e9);
            byte[] bArr = new byte[e10];
            c1220f.readFully(bArr);
            e(new C1216b(bArr), e9, i5);
        }
    }

    public final void x() {
        v(0, 5);
        v(0, 4);
        v(5, 4);
        HashMap[] hashMapArr = this.f13035d;
        C1217c c1217c = (C1217c) hashMapArr[1].get("PixelXDimension");
        C1217c c1217c2 = (C1217c) hashMapArr[1].get("PixelYDimension");
        if (c1217c != null && c1217c2 != null) {
            hashMapArr[0].put("ImageWidth", c1217c);
            hashMapArr[0].put("ImageLength", c1217c2);
        }
        if (hashMapArr[4].isEmpty() && n(hashMapArr[5])) {
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        if (!n(hashMapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        t("ThumbnailOrientation", 0, "Orientation");
        t("ThumbnailImageLength", 0, "ImageLength");
        t("ThumbnailImageWidth", 0, "ImageWidth");
        t("ThumbnailOrientation", 5, "Orientation");
        t("ThumbnailImageLength", 5, "ImageLength");
        t("ThumbnailImageWidth", 5, "ImageWidth");
        t("Orientation", 4, "ThumbnailOrientation");
        t("ImageLength", 4, "ThumbnailImageLength");
        t("ImageWidth", 4, "ThumbnailImageWidth");
    }
}
