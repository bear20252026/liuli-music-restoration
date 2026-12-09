package f4;

import C3.l;
import K3.m;
import K3.o;
import e4.D;
import e4.E;
import e4.q;
import e4.s;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import l4.C0985b;
import p3.AbstractC1291E;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import r4.H;
import r4.InterfaceC1394j;
import r4.x;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f9556a;

    /* renamed from: b, reason: collision with root package name */
    public static final q f9557b = AbstractC1291E.v(new String[0]);

    /* renamed from: c, reason: collision with root package name */
    public static final E f9558c;

    /* renamed from: d, reason: collision with root package name */
    public static final x f9559d;

    /* renamed from: e, reason: collision with root package name */
    public static final TimeZone f9560e;

    /* renamed from: f, reason: collision with root package name */
    public static final m f9561f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f9562g;

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0106, code lost:
    
        continue;
     */
    /* JADX WARN: Type inference failed for: r12v0, types: [r4.h, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [r4.h, java.lang.Object, r4.j] */
    static {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.b.<clinit>():void");
    }

    public static final boolean a(s sVar, s sVar2) {
        l.f(sVar, "<this>");
        l.f(sVar2, "other");
        return l.a(sVar.f9439d, sVar2.f9439d) && sVar.f9440e == sVar2.f9440e && l.a(sVar.f9436a, sVar2.f9436a);
    }

    public static final int b(long j5, TimeUnit timeUnit) {
        if (j5 < 0) {
            throw new IllegalStateException("timeout".concat(" < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null".toString());
        }
        long millis = timeUnit.toMillis(j5);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException("timeout".concat(" too large.").toString());
        }
        if (millis != 0 || j5 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException("timeout".concat(" too small.").toString());
    }

    public static final void c(long j5, long j6, long j7) {
        if ((j6 | j7) < 0 || j6 > j5 || j5 - j6 < j7) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void d(Closeable closeable) {
        l.f(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e5) {
            throw e5;
        } catch (Exception unused) {
        }
    }

    public static final void e(Socket socket) {
        l.f(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e5) {
            throw e5;
        } catch (RuntimeException e6) {
            if (!l.a(e6.getMessage(), "bio == null")) {
                throw e6;
            }
        } catch (Exception unused) {
        }
    }

    public static final int f(int i5, int i6, String str, String str2) {
        l.f(str, "<this>");
        while (i5 < i6) {
            if (o.k0(str2, str.charAt(i5))) {
                return i5;
            }
            i5++;
        }
        return i6;
    }

    public static final int g(String str, char c5, int i5, int i6) {
        l.f(str, "<this>");
        while (i5 < i6) {
            if (str.charAt(i5) == c5) {
                return i5;
            }
            i5++;
        }
        return i6;
    }

    public static final boolean h(H h5, TimeUnit timeUnit) {
        l.f(h5, "<this>");
        l.f(timeUnit, "timeUnit");
        try {
            return u(h5, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String i(String str, Object... objArr) {
        l.f(str, "format");
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
    }

    public static final boolean j(String[] strArr, String[] strArr2, Comparator comparator) {
        l.f(strArr, "<this>");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                C3.b h5 = l.h(strArr2);
                while (h5.hasNext()) {
                    if (comparator.compare(str, (String) h5.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long k(D d5) {
        String a5 = d5.f9323s.a("Content-Length");
        if (a5 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(a5);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List l(Object... objArr) {
        l.f(objArr, "elements");
        Object[] objArr2 = (Object[]) objArr.clone();
        List unmodifiableList = Collections.unmodifiableList(AbstractC1307o.W(Arrays.copyOf(objArr2, objArr2.length)));
        l.e(unmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return unmodifiableList;
    }

    public static final int m(String str) {
        int length = str.length();
        for (int i5 = 0; i5 < length; i5++) {
            char charAt = str.charAt(i5);
            if (l.g(charAt, 31) <= 0 || l.g(charAt, 127) >= 0) {
                return i5;
            }
        }
        return -1;
    }

    public static final int n(int i5, int i6, String str) {
        while (i5 < i6) {
            char charAt = str.charAt(i5);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i5;
            }
            i5++;
        }
        return i6;
    }

    public static final int o(int i5, int i6, String str) {
        int i7 = i6 - 1;
        if (i5 <= i7) {
            while (true) {
                char charAt = str.charAt(i7);
                if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                    return i7 + 1;
                }
                if (i7 == i5) {
                    break;
                }
                i7--;
            }
        }
        return i5;
    }

    public static final String[] p(String[] strArr, String[] strArr2, Comparator comparator) {
        l.f(strArr2, "other");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i5]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i5++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean q(String str) {
        l.f(str, "name");
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int r(char c5) {
        if ('0' <= c5 && c5 < ':') {
            return c5 - '0';
        }
        if ('a' <= c5 && c5 < 'g') {
            return c5 - 'W';
        }
        if ('A' > c5 || c5 >= 'G') {
            return -1;
        }
        return c5 - '7';
    }

    public static final Charset s(InterfaceC1394j interfaceC1394j, Charset charset) {
        Charset charset2;
        l.f(interfaceC1394j, "<this>");
        l.f(charset, "default");
        int L4 = interfaceC1394j.L(f9559d);
        if (L4 == -1) {
            return charset;
        }
        if (L4 == 0) {
            Charset charset3 = StandardCharsets.UTF_8;
            l.e(charset3, "UTF_8");
            return charset3;
        }
        if (L4 == 1) {
            Charset charset4 = StandardCharsets.UTF_16BE;
            l.e(charset4, "UTF_16BE");
            return charset4;
        }
        if (L4 == 2) {
            Charset charset5 = StandardCharsets.UTF_16LE;
            l.e(charset5, "UTF_16LE");
            return charset5;
        }
        if (L4 == 3) {
            Charset charset6 = K3.a.f4666a;
            charset2 = K3.a.f4668c;
            if (charset2 == null) {
                charset2 = Charset.forName("UTF-32BE");
                l.e(charset2, "forName(...)");
                K3.a.f4668c = charset2;
            }
        } else {
            if (L4 != 4) {
                throw new AssertionError();
            }
            Charset charset7 = K3.a.f4666a;
            charset2 = K3.a.f4667b;
            if (charset2 == null) {
                charset2 = Charset.forName("UTF-32LE");
                l.e(charset2, "forName(...)");
                K3.a.f4667b = charset2;
            }
        }
        return charset2;
    }

    public static final int t(InterfaceC1394j interfaceC1394j) {
        l.f(interfaceC1394j, "<this>");
        return (interfaceC1394j.readByte() & 255) | ((interfaceC1394j.readByte() & 255) << 16) | ((interfaceC1394j.readByte() & 255) << 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6, types: [r4.h, java.lang.Object] */
    public static final boolean u(H h5, int i5, TimeUnit timeUnit) {
        l.f(h5, "<this>");
        l.f(timeUnit, "timeUnit");
        long nanoTime = System.nanoTime();
        long c5 = h5.a().e() ? h5.a().c() - nanoTime : Long.MAX_VALUE;
        h5.a().d(Math.min(c5, timeUnit.toNanos(i5)) + nanoTime);
        try {
            ?? obj = new Object();
            while (h5.G(obj, 8192L) != -1) {
                obj.b();
            }
            if (c5 == Long.MAX_VALUE) {
                h5.a().a();
            } else {
                h5.a().d(nanoTime + c5);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (c5 == Long.MAX_VALUE) {
                h5.a().a();
            } else {
                h5.a().d(nanoTime + c5);
            }
            return false;
        } catch (Throwable th) {
            if (c5 == Long.MAX_VALUE) {
                h5.a().a();
            } else {
                h5.a().d(nanoTime + c5);
            }
            throw th;
        }
    }

    public static final q v(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0985b c0985b = (C0985b) it.next();
            String q5 = c0985b.f11407a.q();
            String q6 = c0985b.f11408b.q();
            arrayList.add(q5);
            arrayList.add(o.N0(q6).toString());
        }
        return new q((String[]) arrayList.toArray(new String[0]));
    }

    public static final String w(s sVar, boolean z4) {
        l.f(sVar, "<this>");
        String str = sVar.f9439d;
        if (o.l0(str, ":")) {
            str = "[" + str + ']';
        }
        int i5 = sVar.f9440e;
        if (!z4) {
            String str2 = sVar.f9436a;
            l.f(str2, "scheme");
            if (i5 == (str2.equals("http") ? 80 : str2.equals("https") ? 443 : -1)) {
                return str;
            }
        }
        return str + ':' + i5;
    }

    public static final List x(List list) {
        l.f(list, "<this>");
        List unmodifiableList = Collections.unmodifiableList(AbstractC1306n.G0(list));
        l.e(unmodifiableList, "unmodifiableList(toMutableList())");
        return unmodifiableList;
    }

    public static final int y(int i5, String str) {
        if (str == null) {
            return i5;
        }
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i5;
        }
    }

    public static final String z(int i5, int i6, String str) {
        int n5 = n(i5, i6, str);
        String substring = str.substring(n5, o(n5, i6, str));
        l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }
}
