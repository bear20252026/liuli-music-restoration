package z2;

import A2.C0013b;
import A2.C0032v;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import c3.AbstractC0582K;
import c3.AbstractC0586O;
import c3.C0580I;
import f1.AbstractC0703a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import u1.C1513A;
import u1.C1518e;
import u1.C1531s;
import u1.C1534v;
import u1.C1535w;
import u1.C1538z;
import v.AbstractC1557c;

/* renamed from: z2.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1913t {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0586O f18238a;

    static {
        int i5 = AbstractC0586O.f8813p;
        Object[] objArr = new Object[32];
        objArr[0] = "android.media.metadata.TITLE";
        objArr[1] = "android.media.metadata.ARTIST";
        objArr[2] = "android.media.metadata.DURATION";
        objArr[3] = "android.media.metadata.ALBUM";
        objArr[4] = "android.media.metadata.AUTHOR";
        objArr[5] = "android.media.metadata.WRITER";
        System.arraycopy(new String[]{"android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"}, 0, objArr, 6, 26);
        f18238a = AbstractC0586O.j(32, objArr);
    }

    public static long a(A2.r0 r0Var, A2.S s5, long j5) {
        long j6 = r0Var == null ? 0L : r0Var.f294p;
        long c5 = c(r0Var, s5, j5);
        long d5 = d(s5);
        return d5 == -9223372036854775807L ? Math.max(c5, j6) : x1.y.j(j6, c5, d5);
    }

    public static byte[] b(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static long c(A2.r0 r0Var, A2.S s5, long j5) {
        if (r0Var == null) {
            return 0L;
        }
        long j6 = r0Var.f293o;
        if (r0Var.f292n == 3) {
            j6 = Math.max(0L, j6 + (r0Var.f295q * ((float) ((j5 == -9223372036854775807L ? null : Long.valueOf(j5)) != null ? r3.longValue() : SystemClock.elapsedRealtime() - r0Var.f299u))));
        }
        long j7 = j6;
        long d5 = d(s5);
        return d5 == -9223372036854775807L ? Math.max(0L, j7) : x1.y.j(j7, 0L, d5);
    }

    public static long d(A2.S s5) {
        if (s5 == null || !s5.f178n.containsKey("android.media.metadata.DURATION")) {
            return -9223372036854775807L;
        }
        long a5 = s5.a("android.media.metadata.DURATION");
        if (a5 <= 0) {
            return -9223372036854775807L;
        }
        return a5;
    }

    public static long e(int i5) {
        switch (i5) {
            case 0:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case 4:
                return 4L;
            case AbstractC1557c.f15657f /* 5 */:
                return 5L;
            case AbstractC1557c.f15655d /* 6 */:
                return 6L;
            default:
                throw new IllegalArgumentException(AbstractC0703a.g("Unrecognized FolderType: ", i5));
        }
    }

    public static int f(long j5) {
        if (j5 == 0) {
            return 0;
        }
        if (j5 == 1) {
            return 1;
        }
        if (j5 == 2) {
            return 2;
        }
        if (j5 == 3) {
            return 3;
        }
        if (j5 == 4) {
            return 4;
        }
        if (j5 == 5) {
            return 5;
        }
        return j5 == 6 ? 6 : 0;
    }

    public static A2.Q g(u1.G g5, Bitmap bitmap) {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        Bundle bundle;
        char c5;
        CharSequence charSequence4;
        String str = g5.f14963a.equals("") ? null : g5.f14963a;
        Bitmap bitmap2 = bitmap != null ? bitmap : null;
        u1.J j5 = g5.f14966d;
        Bundle bundle2 = j5.I;
        if (bundle2 != null) {
            bundle2 = new Bundle(bundle2);
        }
        Integer num = j5.f15061p;
        boolean z4 = (num == null || num.intValue() == -1) ? false : true;
        Integer num2 = j5.H;
        boolean z5 = num2 != null;
        if (z4 || z5) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            if (z4) {
                num.getClass();
                bundle2.putLong("android.media.extra.BT_FOLDER_TYPE", e(num.intValue()));
            }
            if (z5) {
                num2.getClass();
                bundle2.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num2.intValue());
            }
        }
        CharSequence charSequence5 = j5.f15046a;
        CharSequence charSequence6 = j5.f15050e;
        if (charSequence6 != null) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putCharSequence("androidx.media3.mediadescriptioncompat.title", charSequence5);
            CharSequence charSequence7 = j5.f15051f;
            charSequence = j5.f15052g;
            bundle = bundle2;
            charSequence2 = charSequence6;
            charSequence3 = charSequence7;
        } else {
            CharSequence[] charSequenceArr = new CharSequence[3];
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 3; i5 < i7; i7 = 3) {
                String[] strArr = A2.S.f177q;
                if (i6 < strArr.length) {
                    int i8 = i6 + 1;
                    String str2 = strArr[i6];
                    str2.getClass();
                    switch (str2.hashCode()) {
                        case -1853648227:
                            if (str2.equals("android.media.metadata.ARTIST")) {
                                c5 = 0;
                                break;
                            }
                            break;
                        case -1224124471:
                            if (str2.equals("android.media.metadata.WRITER")) {
                                c5 = 1;
                                break;
                            }
                            break;
                        case 1684534006:
                            if (str2.equals("android.media.metadata.COMPOSER")) {
                                c5 = 2;
                                break;
                            }
                            break;
                        case 1879671865:
                            if (str2.equals("android.media.metadata.ALBUM")) {
                                c5 = 3;
                                break;
                            }
                            break;
                        case 1897146402:
                            if (str2.equals("android.media.metadata.TITLE")) {
                                c5 = 4;
                                break;
                            }
                            break;
                        case 1965214221:
                            if (str2.equals("android.media.metadata.ALBUM_ARTIST")) {
                                c5 = 5;
                                break;
                            }
                            break;
                    }
                    c5 = 65535;
                    switch (c5) {
                        case 0:
                            charSequence4 = j5.f15047b;
                            break;
                        case 1:
                            charSequence4 = j5.f15071z;
                            break;
                        case 2:
                            charSequence4 = j5.f15039A;
                            break;
                        case 3:
                            charSequence4 = j5.f15048c;
                            break;
                        case 4:
                            charSequence4 = charSequence5;
                            break;
                        case AbstractC1557c.f15657f /* 5 */:
                            charSequence4 = j5.f15049d;
                            break;
                        default:
                            charSequence4 = null;
                            break;
                    }
                    if (!TextUtils.isEmpty(charSequence4)) {
                        charSequenceArr[i5] = charSequence4;
                        i5++;
                    }
                    i6 = i8;
                } else {
                    CharSequence charSequence8 = charSequenceArr[0];
                    CharSequence charSequence9 = charSequenceArr[1];
                    charSequence = charSequenceArr[2];
                    charSequence2 = charSequence8;
                    charSequence3 = charSequence9;
                    bundle = bundle2;
                }
            }
            CharSequence charSequence82 = charSequenceArr[0];
            CharSequence charSequence92 = charSequenceArr[1];
            charSequence = charSequenceArr[2];
            charSequence2 = charSequence82;
            charSequence3 = charSequence92;
            bundle = bundle2;
        }
        return new A2.Q(str, charSequence2, charSequence3, charSequence, bitmap2, j5.f15058m, bundle, g5.f14968f.f14932a);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [u1.w, u1.x] */
    public static u1.G h(A2.Q q5) {
        q5.getClass();
        C1534v c1534v = new C1534v();
        C0580I c0580i = AbstractC0582K.f8806o;
        c3.f0 f0Var = c3.f0.f8859r;
        Collections.emptyList();
        C1538z c1538z = new C1538z();
        u1.C c5 = u1.C.f14928d;
        String str = q5.f167n;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        B2.C c6 = new B2.C(20);
        c6.f450o = q5.f174u;
        u1.C c7 = new u1.C(c6);
        u1.J j5 = j(q5, 0);
        ?? c1535w = new C1535w(c1534v);
        C1513A c1513a = new C1513A(c1538z);
        if (j5 == null) {
            j5 = u1.J.f15004J;
        }
        return new u1.G(str2, c1535w, null, c1513a, j5, c7);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [u1.w, u1.x] */
    public static u1.G i(String str, A2.S s5, int i5) {
        u1.C c5;
        C1534v c1534v = new C1534v();
        C0580I c0580i = AbstractC0582K.f8806o;
        c3.f0 f0Var = c3.f0.f8859r;
        Collections.emptyList();
        c3.f0 f0Var2 = c3.f0.f8859r;
        C1538z c1538z = new C1538z();
        u1.C c6 = u1.C.f14928d;
        if (str == null) {
            str = null;
        }
        CharSequence charSequence = s5.f178n.getCharSequence("android.media.metadata.MEDIA_URI");
        String charSequence2 = charSequence != null ? charSequence.toString() : null;
        if (charSequence2 != null) {
            B2.C c7 = new B2.C(20);
            c7.f450o = Uri.parse(charSequence2);
            c5 = new u1.C(c7);
        } else {
            c5 = c6;
        }
        u1.J k5 = k(s5, i5);
        if (str == null) {
            str = "";
        }
        return new u1.G(str, new C1535w(c1534v), null, new C1513A(c1538z), k5 != null ? k5 : u1.J.f15004J, c5);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [u1.I, java.lang.Object] */
    public static u1.J j(A2.Q q5, int i5) {
        A2.s0 s0Var;
        byte[] bArr;
        if (q5 == null) {
            return u1.J.f15004J;
        }
        ?? obj = new Object();
        obj.f14983f = q5.f169p;
        obj.f14984g = q5.f170q;
        obj.f14990m = q5.f172s;
        switch (i5) {
            case 1:
            case 2:
            case 3:
            case 4:
            case AbstractC1557c.f15657f /* 5 */:
            case AbstractC1557c.f15655d /* 6 */:
                s0Var = new A2.s0(-1.0f, i5);
                break;
            default:
                s0Var = null;
                break;
        }
        obj.f14986i = q(s0Var);
        Bitmap bitmap = q5.f171r;
        if (bitmap != null) {
            try {
                bArr = b(bitmap);
            } catch (IOException e5) {
                x1.c.y("LegacyConversions", "Failed to convert iconBitmap to artworkData", e5);
                bArr = null;
            }
            obj.f(bArr, 3);
        }
        Bundle bundle = q5.f173t;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        if (bundle2 != null && bundle2.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            obj.f14993p = Integer.valueOf(f(bundle2.getLong("android.media.extra.BT_FOLDER_TYPE")));
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        obj.f14994q = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            obj.f14977G = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        CharSequence charSequence = q5.f168o;
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            obj.f14978a = charSequence;
        } else {
            obj.f14978a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            obj.f14982e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            obj.H = bundle2;
        }
        obj.f14995r = Boolean.TRUE;
        return new u1.J(obj);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [u1.I, java.lang.Object] */
    public static u1.J k(A2.S s5, int i5) {
        A2.s0 s0Var;
        A2.s0 s0Var2;
        A2.s0 s0Var3;
        String str;
        if (s5 == null) {
            return u1.J.f15004J;
        }
        ?? obj = new Object();
        Bundle bundle = s5.f178n;
        CharSequence charSequence = bundle.getCharSequence("android.media.metadata.TITLE");
        CharSequence charSequence2 = bundle.getCharSequence("android.media.metadata.DISPLAY_TITLE");
        obj.f14978a = charSequence != null ? charSequence : charSequence2;
        Bitmap bitmap = null;
        if (charSequence == null) {
            charSequence2 = null;
        }
        obj.f14982e = charSequence2;
        obj.f14983f = bundle.getCharSequence("android.media.metadata.DISPLAY_SUBTITLE");
        obj.f14984g = bundle.getCharSequence("android.media.metadata.DISPLAY_DESCRIPTION");
        obj.f14979b = bundle.getCharSequence("android.media.metadata.ARTIST");
        obj.f14980c = bundle.getCharSequence("android.media.metadata.ALBUM");
        obj.f14981d = bundle.getCharSequence("android.media.metadata.ALBUM_ARTIST");
        try {
            s0Var = A2.s0.a(bundle.getParcelable("android.media.metadata.RATING"));
        } catch (Exception e5) {
            Log.w("MediaMetadata", "Failed to retrieve a key as Rating.", e5);
            s0Var = null;
        }
        obj.f14987j = q(s0Var);
        if (bundle.containsKey("android.media.metadata.DURATION")) {
            long a5 = s5.a("android.media.metadata.DURATION");
            if (a5 >= 0) {
                obj.i(Long.valueOf(a5));
            }
        }
        try {
            s0Var2 = A2.s0.a(bundle.getParcelable("android.media.metadata.USER_RATING"));
        } catch (Exception e6) {
            Log.w("MediaMetadata", "Failed to retrieve a key as Rating.", e6);
            s0Var2 = null;
        }
        u1.Y q5 = q(s0Var2);
        if (q5 != null) {
            obj.f14986i = q5;
        } else {
            switch (i5) {
                case 1:
                case 2:
                case 3:
                case 4:
                case AbstractC1557c.f15657f /* 5 */:
                case AbstractC1557c.f15655d /* 6 */:
                    s0Var3 = new A2.s0(-1.0f, i5);
                    break;
                default:
                    s0Var3 = null;
                    break;
            }
            obj.f14986i = q(s0Var3);
        }
        if (bundle.containsKey("android.media.metadata.YEAR")) {
            obj.f14996s = Integer.valueOf((int) s5.a("android.media.metadata.YEAR"));
        }
        String[] strArr = {"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ALBUM_ART_URI"};
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 < 2) {
                String str2 = strArr[i7];
                if (bundle.containsKey(str2)) {
                    CharSequence charSequence3 = bundle.getCharSequence(str2);
                    if (charSequence3 != null) {
                        str = charSequence3.toString();
                    }
                } else {
                    i7++;
                }
            }
        }
        str = null;
        if (str != null) {
            obj.f14990m = Uri.parse(str);
        }
        String[] strArr2 = {"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ALBUM_ART"};
        while (true) {
            if (i6 < 2) {
                String str3 = strArr2[i6];
                if (bundle.containsKey(str3)) {
                    try {
                        bitmap = (Bitmap) bundle.getParcelable(str3);
                    } catch (Exception e7) {
                        Log.w("MediaMetadata", "Failed to retrieve a key as Bitmap.", e7);
                    }
                } else {
                    i6++;
                }
            }
        }
        if (bitmap != null) {
            try {
                obj.f(b(bitmap), 3);
            } catch (IOException e8) {
                x1.c.y("LegacyConversions", "Failed to convert artworkBitmap to artworkData", e8);
            }
        }
        boolean containsKey = bundle.containsKey("android.media.metadata.BT_FOLDER_TYPE");
        obj.f14994q = Boolean.valueOf(containsKey);
        if (containsKey) {
            obj.f14993p = Integer.valueOf(f(s5.a("android.media.metadata.BT_FOLDER_TYPE")));
        }
        if (bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            obj.f14977G = Integer.valueOf((int) s5.a("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
        }
        obj.f14995r = Boolean.TRUE;
        Bundle bundle2 = new Bundle(bundle);
        c3.u0 it = f18238a.iterator();
        while (it.hasNext()) {
            bundle2.remove((String) it.next());
        }
        if (!bundle2.isEmpty()) {
            obj.H = bundle2;
        }
        return new u1.J(obj);
    }

    public static A2.S l(u1.J j5, String str, Uri uri, long j6, Bitmap bitmap) {
        Long l5;
        C0032v c0032v = new C0032v(3);
        c0032v.z("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = j5.f15046a;
        if (charSequence != null) {
            c0032v.A(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = j5.f15050e;
        if (charSequence2 != null) {
            c0032v.A(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = j5.f15051f;
        if (charSequence3 != null) {
            c0032v.A(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = j5.f15052g;
        if (charSequence4 != null) {
            c0032v.A(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = j5.f15047b;
        if (charSequence5 != null) {
            c0032v.A(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = j5.f15048c;
        if (charSequence6 != null) {
            c0032v.A(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = j5.f15049d;
        if (charSequence7 != null) {
            c0032v.A(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        if (j5.f15065t != null) {
            c0032v.w(r4.intValue(), "android.media.metadata.YEAR");
        }
        if (uri != null) {
            c0032v.z("android.media.metadata.MEDIA_URI", uri.toString());
        }
        Uri uri2 = j5.f15058m;
        if (uri2 != null) {
            c0032v.z("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            c0032v.z("android.media.metadata.ALBUM_ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            c0032v.v("android.media.metadata.DISPLAY_ICON", bitmap);
            c0032v.v("android.media.metadata.ALBUM_ART", bitmap);
        }
        Integer num = j5.f15061p;
        if (num != null && num.intValue() != -1) {
            c0032v.w(e(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j6 == -9223372036854775807L && (l5 = j5.f15053h) != null) {
            j6 = l5.longValue();
        }
        if (j6 != -9223372036854775807L) {
            c0032v.w(j6, "android.media.metadata.DURATION");
        }
        A2.s0 r5 = r(j5.f15054i);
        if (r5 != null) {
            c0032v.y("android.media.metadata.USER_RATING", r5);
        }
        A2.s0 r6 = r(j5.f15055j);
        if (r6 != null) {
            c0032v.y("android.media.metadata.RATING", r6);
        }
        if (j5.H != null) {
            c0032v.w(r4.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        Bundle bundle = j5.I;
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    c0032v.A((CharSequence) obj, str2);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    c0032v.w(((Number) obj).longValue(), str2);
                }
            }
        }
        return new A2.S((Bundle) c0032v.f311n);
    }

    public static u1.P m(A2.r0 r0Var) {
        if (r0Var == null || r0Var.f292n != 7) {
            return null;
        }
        CharSequence charSequence = r0Var.f298t;
        String charSequence2 = charSequence != null ? charSequence.toString() : null;
        int t4 = t(r0Var.f297s);
        if (t4 == -5) {
            t4 = 2000;
        } else if (t4 == -1) {
            t4 = 1000;
        }
        int i5 = t4;
        Bundle bundle = r0Var.f302x;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        return new u1.P(charSequence2, null, i5, bundle, SystemClock.elapsedRealtime());
    }

    public static int n(int i5) {
        if (i5 == 0) {
            return 0;
        }
        int i6 = 1;
        if (i5 != 1) {
            i6 = 2;
            if (i5 != 2) {
                x1.c.x("LegacyConversions", "Unrecognized RepeatMode: " + i5 + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                return 0;
            }
        }
        return i6;
    }

    public static int o(r1 r1Var) {
        if (r1Var.n() != null) {
            return 7;
        }
        int e5 = r1Var.e();
        boolean N4 = x1.y.N(r1Var, true);
        if (e5 == 1) {
            return 0;
        }
        if (e5 == 2) {
            return N4 ? 2 : 6;
        }
        if (e5 == 3) {
            return N4 ? 2 : 3;
        }
        if (e5 == 4) {
            return 1;
        }
        throw new IllegalArgumentException(AbstractC0703a.g("Unrecognized State: ", e5));
    }

    public static long p(int i5) {
        if (i5 == -1) {
            return -1L;
        }
        return i5;
    }

    public static u1.Y q(A2.s0 s0Var) {
        if (s0Var == null) {
            return null;
        }
        boolean z4 = false;
        float f5 = s0Var.f306o;
        int i5 = s0Var.f305n;
        switch (i5) {
            case 1:
                if (!s0Var.e()) {
                    return new C1531s();
                }
                if (i5 == 1) {
                    z4 = f5 == 1.0f;
                }
                return new C1531s(z4);
            case 2:
                if (!s0Var.e()) {
                    return new u1.b0();
                }
                if (i5 == 2) {
                    z4 = f5 == 1.0f;
                }
                return new u1.b0(z4);
            case 3:
                return s0Var.e() ? new u1.Z(s0Var.d(), 3) : new u1.Z(3);
            case 4:
                return s0Var.e() ? new u1.Z(s0Var.d(), 4) : new u1.Z(4);
            case AbstractC1557c.f15657f /* 5 */:
                return s0Var.e() ? new u1.Z(s0Var.d(), 5) : new u1.Z(5);
            case AbstractC1557c.f15655d /* 6 */:
                if (!s0Var.e()) {
                    return new u1.O();
                }
                if (i5 != 6 || !s0Var.e()) {
                    f5 = -1.0f;
                }
                return new u1.O(f5);
            default:
                return null;
        }
    }

    public static A2.s0 r(u1.Y y2) {
        if (y2 == null) {
            return null;
        }
        int x4 = x(y2);
        if (!y2.b()) {
            switch (x4) {
                case 1:
                case 2:
                case 3:
                case 4:
                case AbstractC1557c.f15657f /* 5 */:
                case AbstractC1557c.f15655d /* 6 */:
                    return new A2.s0(-1.0f, x4);
                default:
                    return null;
            }
        }
        switch (x4) {
            case 1:
                return new A2.s0(((C1531s) y2).f15505c ? 1.0f : 0.0f, 1);
            case 2:
                return new A2.s0(((u1.b0) y2).f15161c ? 1.0f : 0.0f, 2);
            case 3:
            case 4:
            case AbstractC1557c.f15657f /* 5 */:
                return A2.s0.h(((u1.Z) y2).f15121c, x4);
            case AbstractC1557c.f15655d /* 6 */:
                return A2.s0.g(((u1.O) y2).f15079b);
            default:
                return null;
        }
    }

    public static int s(int i5) {
        if (i5 == -1 || i5 == 0) {
            return 0;
        }
        int i6 = 1;
        if (i5 != 1) {
            i6 = 2;
            if (i5 != 2 && i5 != 3) {
                x1.c.x("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i5 + " was converted to `Player.REPEAT_MODE_OFF`");
                return 0;
            }
        }
        return i6;
    }

    public static int t(int i5) {
        switch (i5) {
            case 1:
                return -2;
            case 2:
                return -6;
            case 3:
                return -102;
            case 4:
                return -103;
            case AbstractC1557c.f15657f /* 5 */:
                return -104;
            case AbstractC1557c.f15655d /* 6 */:
                return -105;
            case 7:
                return -106;
            case 8:
                return -110;
            case AbstractC1557c.f15654c /* 9 */:
                return -107;
            case AbstractC1557c.f15656e /* 10 */:
                return 1;
            case 11:
                return -109;
            default:
                return -1;
        }
    }

    public static boolean u(int i5) {
        if (i5 == -1 || i5 == 0) {
            return false;
        }
        if (i5 == 1 || i5 == 2) {
            return true;
        }
        throw new IllegalArgumentException(AbstractC0703a.g("Unrecognized ShuffleMode: ", i5));
    }

    public static void v(g3.w wVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z4 = false;
        long j5 = 3000;
        while (true) {
            try {
                try {
                    wVar.get(j5, TimeUnit.MILLISECONDS);
                    if (z4) {
                        return;
                    } else {
                        return;
                    }
                } catch (InterruptedException unused) {
                    z4 = true;
                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    if (elapsedRealtime2 >= 3000) {
                        throw new TimeoutException();
                    }
                    j5 = 3000 - elapsedRealtime2;
                }
            } finally {
                if (z4) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public static int w(C1518e c1518e) {
        int i5 = 1;
        int i6 = C0013b.f202b;
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        builder.setContentType(c1518e.f15180a);
        builder.setFlags(c1518e.f15181b);
        builder.setUsage(c1518e.f15182c);
        AudioAttributes build = builder.build();
        build.getClass();
        int flags = build.getFlags();
        int usage = build.getUsage();
        if ((flags & 1) != 1) {
            if ((flags & 4) != 4) {
                switch (usage) {
                    case 0:
                    case 1:
                    case 12:
                    case 14:
                    case 15:
                    case 16:
                    default:
                        i5 = 3;
                        break;
                    case 2:
                        i5 = 0;
                        break;
                    case 3:
                        i5 = 8;
                        break;
                    case 4:
                        i5 = 4;
                        break;
                    case AbstractC1557c.f15657f /* 5 */:
                    case 7:
                    case 8:
                    case AbstractC1557c.f15654c /* 9 */:
                    case AbstractC1557c.f15656e /* 10 */:
                        i5 = 5;
                        break;
                    case AbstractC1557c.f15655d /* 6 */:
                        i5 = 2;
                        break;
                    case 11:
                        i5 = 10;
                        break;
                    case 13:
                        break;
                }
            } else {
                i5 = 6;
            }
        } else {
            i5 = 7;
        }
        if (i5 == Integer.MIN_VALUE) {
            return 3;
        }
        return i5;
    }

    public static int x(u1.Y y2) {
        if (y2 instanceof C1531s) {
            return 1;
        }
        if (y2 instanceof u1.b0) {
            return 2;
        }
        if (!(y2 instanceof u1.Z)) {
            return y2 instanceof u1.O ? 6 : 0;
        }
        int i5 = ((u1.Z) y2).f15120b;
        int i6 = 3;
        if (i5 != 3) {
            i6 = 4;
            if (i5 != 4) {
                i6 = 5;
                if (i5 != 5) {
                    return 0;
                }
            }
        }
        return i6;
    }

    public static boolean y(long j5, long j6) {
        return (j5 & j6) != 0;
    }
}
