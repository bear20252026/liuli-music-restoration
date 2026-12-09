package Z2;

import K3.o;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import e4.q;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import p3.AbstractC1306n;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final Bitmap.Config[] f8010a = {Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16};

    /* renamed from: b, reason: collision with root package name */
    public static final Bitmap.Config f8011b = Bitmap.Config.HARDWARE;

    /* renamed from: c, reason: collision with root package name */
    public static final q f8012c = new q((String[]) new ArrayList(20).toArray(new String[0]));

    public static final void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e5) {
            throw e5;
        } catch (Exception unused) {
        }
    }

    public static final String b(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || o.u0(str)) {
            return null;
        }
        String L02 = o.L0(o.L0(str, '#'), '?');
        return mimeTypeMap.getMimeTypeFromExtension(o.I0(o.I0(L02, '/', L02), '.', ""));
    }

    public static final File c(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            throw new IllegalStateException("cacheDir == null".toString());
        }
        cacheDir.mkdirs();
        return cacheDir;
    }

    public static final boolean d(Uri uri) {
        return C3.l.a(uri.getScheme(), "file") && C3.l.a((String) AbstractC1306n.n0(uri.getPathSegments()), "android_asset");
    }

    public static final int e(m4.l lVar, W2.f fVar) {
        if (lVar instanceof W2.a) {
            return ((W2.a) lVar).f7661m;
        }
        int ordinal = fVar.ordinal();
        if (ordinal == 0) {
            return Integer.MIN_VALUE;
        }
        if (ordinal == 1) {
            return Integer.MAX_VALUE;
        }
        throw new RuntimeException();
    }
}
