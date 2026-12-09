package x1;

import android.media.MediaFormat;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import b3.InterfaceC0546e;
import c3.AbstractC0582K;
import c3.C0579H;
import c3.f0;
import f1.AbstractC0703a;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f16664a = {0, 0, 0, 1};

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f16665b = {"", "A", "B", "C"};

    /* renamed from: c, reason: collision with root package name */
    public static final Object f16666c = new Object();

    public static String a(String str, Throwable th) {
        String replace;
        if (th != null) {
            synchronized (f16666c) {
                Throwable th2 = th;
                while (true) {
                    if (th2 == null) {
                        replace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                        break;
                    }
                    try {
                        if (th2 instanceof UnknownHostException) {
                            replace = "UnknownHostException (no network)";
                        } else {
                            th2 = th2.getCause();
                        }
                    } finally {
                    }
                }
            }
        } else {
            replace = null;
        }
        if (TextUtils.isEmpty(replace)) {
            return str;
        }
        return str + "\n  " + replace.replace("\n", "\n  ") + '\n';
    }

    public static String b(int i5, boolean z4, int i6, int i7, int[] iArr, int i8) {
        Object[] objArr = {f16665b[i5], Integer.valueOf(i6), Integer.valueOf(i7), Character.valueOf(z4 ? 'H' : 'L'), Integer.valueOf(i8)};
        int i9 = y.f16720a;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i10 = 0; i10 < length; i10++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i10])));
        }
        return sb.toString();
    }

    public static void c(String str, boolean z4) {
        if (!z4) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void d(boolean z4) {
        if (!z4) {
            throw new IllegalArgumentException();
        }
    }

    public static void e(String str, boolean z4) {
        if (!z4) {
            throw new Exception(str);
        }
    }

    public static void f(int i5, int i6) {
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static void g(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void h(String str, boolean z4) {
        if (!z4) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static void i(boolean z4) {
        if (!z4) {
            throw new IllegalStateException();
        }
    }

    public static void j(Object obj) {
        if (obj == null) {
            throw new IllegalStateException();
        }
    }

    public static void k(Object obj, String str) {
        if (obj == null) {
            throw new IllegalStateException(str);
        }
    }

    public static void l(String str, String str2) {
        synchronized (f16666c) {
            Log.d(str, a(str2, null));
        }
    }

    public static void m(String str, String str2, Exception exc) {
        synchronized (f16666c) {
            Log.d(str, a(str2, exc));
        }
    }

    public static void n(String str, String str2) {
        synchronized (f16666c) {
            Log.e(str, a(str2, null));
        }
    }

    public static void o(String str, String str2, Throwable th) {
        synchronized (f16666c) {
            Log.e(str, a(str2, th));
        }
    }

    public static f0 p(InterfaceC0546e interfaceC0546e, List list) {
        C0579H j5 = AbstractC0582K.j();
        for (int i5 = 0; i5 < list.size(); i5++) {
            Bundle bundle = (Bundle) list.get(i5);
            bundle.getClass();
            j5.a(interfaceC0546e.apply(bundle));
        }
        return j5.h();
    }

    public static String q(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i5 = 0; i5 < attributeCount; i5++) {
            if (xmlPullParser.getAttributeName(i5).equals(str)) {
                return xmlPullParser.getAttributeValue(i5);
            }
        }
        return null;
    }

    public static void r(String str, String str2) {
        synchronized (f16666c) {
            Log.i(str, a(str2, null));
        }
    }

    public static boolean s(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static boolean t(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static void u(MediaFormat mediaFormat, String str, int i5) {
        if (i5 != -1) {
            mediaFormat.setInteger(str, i5);
        }
    }

    public static void v(MediaFormat mediaFormat, List list) {
        for (int i5 = 0; i5 < list.size(); i5++) {
            mediaFormat.setByteBuffer(AbstractC0703a.g("csd-", i5), ByteBuffer.wrap((byte[]) list.get(i5)));
        }
    }

    public static ArrayList w(Collection collection, InterfaceC0546e interfaceC0546e) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) interfaceC0546e.apply(it.next()));
        }
        return arrayList;
    }

    public static void x(String str, String str2) {
        synchronized (f16666c) {
            Log.w(str, a(str2, null));
        }
    }

    public static void y(String str, String str2, Throwable th) {
        synchronized (f16666c) {
            Log.w(str, a(str2, th));
        }
    }
}
