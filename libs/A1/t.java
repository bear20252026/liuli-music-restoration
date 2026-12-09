package A1;

import android.net.Uri;
import b3.InterfaceC0547f;
import c3.k0;
import f1.AbstractC0703a;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class t extends AbstractC0002c {

    /* renamed from: A, reason: collision with root package name */
    public HttpURLConnection f111A;

    /* renamed from: B, reason: collision with root package name */
    public InputStream f112B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f113C;

    /* renamed from: D, reason: collision with root package name */
    public int f114D;

    /* renamed from: E, reason: collision with root package name */
    public long f115E;

    /* renamed from: F, reason: collision with root package name */
    public long f116F;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f117r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f118s;

    /* renamed from: t, reason: collision with root package name */
    public final int f119t;

    /* renamed from: u, reason: collision with root package name */
    public final int f120u;

    /* renamed from: v, reason: collision with root package name */
    public final String f121v;

    /* renamed from: w, reason: collision with root package name */
    public final E.v f122w;

    /* renamed from: x, reason: collision with root package name */
    public final E.v f123x;

    /* renamed from: y, reason: collision with root package name */
    public final InterfaceC0547f f124y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f125z;

    public t(String str, int i5, int i6, boolean z4, E.v vVar) {
        super(true);
        this.f121v = str;
        this.f119t = i5;
        this.f120u = i6;
        this.f117r = z4;
        this.f118s = false;
        this.f122w = vVar;
        this.f124y = null;
        this.f123x = new E.v(2);
        this.f125z = false;
    }

    public static void w(HttpURLConnection httpURLConnection, long j5) {
        if (httpURLConnection != null && x1.y.f16720a <= 20) {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (j5 == -1) {
                    if (inputStream.read() == -1) {
                        return;
                    }
                } else if (j5 <= 2048) {
                    return;
                }
                String name = inputStream.getClass().getName();
                if (!"com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) && !"com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                    return;
                }
                Class<? super Object> superclass = inputStream.getClass().getSuperclass();
                superclass.getClass();
                Method declaredMethod = superclass.getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            } catch (Exception unused) {
            }
        }
    }

    @Override // A1.InterfaceC0007h
    public final void close() {
        try {
            InputStream inputStream = this.f112B;
            if (inputStream != null) {
                long j5 = this.f115E;
                long j6 = -1;
                if (j5 != -1) {
                    j6 = j5 - this.f116F;
                }
                w(this.f111A, j6);
                try {
                    inputStream.close();
                } catch (IOException e5) {
                    int i5 = x1.y.f16720a;
                    throw new z(2000, 3, e5);
                }
            }
        } finally {
            this.f112B = null;
            s();
            if (this.f113C) {
                this.f113C = false;
                p();
            }
        }
    }

    @Override // A1.InterfaceC0007h
    public final Map d() {
        HttpURLConnection httpURLConnection = this.f111A;
        return httpURLConnection == null ? k0.f8881t : new s(httpURLConnection.getHeaderFields());
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x014d A[Catch: IOException -> 0x0158, TRY_LEAVE, TryCatch #3 {IOException -> 0x0158, blocks: (B:26:0x0145, B:28:0x014d), top: B:25:0x0145 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01bd  */
    @Override // A1.InterfaceC0007h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long g(A1.o r24) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A1.t.g(A1.o):long");
    }

    @Override // A1.InterfaceC0007h
    public final Uri h() {
        HttpURLConnection httpURLConnection = this.f111A;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // u1.InterfaceC1523j
    public final int n(byte[] bArr, int i5, int i6) {
        if (i6 == 0) {
            return 0;
        }
        try {
            long j5 = this.f115E;
            if (j5 != -1) {
                long j6 = j5 - this.f116F;
                if (j6 != 0) {
                    i6 = (int) Math.min(i6, j6);
                }
                return -1;
            }
            InputStream inputStream = this.f112B;
            int i7 = x1.y.f16720a;
            int read = inputStream.read(bArr, i5, i6);
            if (read == -1) {
                return -1;
            }
            this.f116F += read;
            k(read);
            return read;
        } catch (IOException e5) {
            int i8 = x1.y.f16720a;
            throw z.b(2, e5);
        }
    }

    public final void s() {
        HttpURLConnection httpURLConnection = this.f111A;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e5) {
                x1.c.o("DefaultHttpDataSource", "Unexpected error while disconnecting", e5);
            }
            this.f111A = null;
        }
    }

    public final URL t(URL url, String str) {
        if (str == null) {
            throw new z("Null location redirect", 2001);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new z(AbstractC0703a.h("Unsupported protocol redirect: ", protocol), 2001);
            }
            if (this.f117r || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.f118s) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e5) {
                    throw new z(2001, 1, e5);
                }
            }
            throw new z("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", 2001);
        } catch (MalformedURLException e6) {
            throw new z(2001, 1, e6);
        }
    }

    public final HttpURLConnection u(o oVar) {
        HttpURLConnection v4;
        o oVar2 = oVar;
        URL url = new URL(oVar2.f83a.toString());
        int i5 = 0;
        boolean z4 = (oVar2.f91i & 1) == 1;
        boolean z5 = this.f117r;
        boolean z6 = this.f125z;
        int i6 = oVar2.f85c;
        byte[] bArr = oVar2.f86d;
        long j5 = oVar2.f88f;
        long j6 = oVar2.f89g;
        if (!z5 && !this.f118s && !z6) {
            return v(url, i6, bArr, j5, j6, z4, true, oVar2.f87e);
        }
        URL url2 = url;
        byte[] bArr2 = bArr;
        int i7 = i6;
        while (true) {
            int i8 = i5 + 1;
            if (i5 > 20) {
                throw new z(2001, 1, new NoRouteToHostException(AbstractC0703a.g("Too many redirects: ", i8)));
            }
            Map map = oVar2.f87e;
            int i9 = i7;
            long j7 = j6;
            URL url3 = url2;
            long j8 = j5;
            v4 = v(url2, i7, bArr2, j5, j6, z4, false, map);
            int responseCode = v4.getResponseCode();
            String headerField = v4.getHeaderField("Location");
            if ((i9 == 1 || i9 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                v4.disconnect();
                url2 = t(url3, headerField);
                i7 = i9;
            } else {
                if (i9 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                v4.disconnect();
                if (z6 && responseCode == 302) {
                    i7 = i9;
                } else {
                    bArr2 = null;
                    i7 = 1;
                }
                url2 = t(url3, headerField);
            }
            oVar2 = oVar;
            i5 = i8;
            j6 = j7;
            j5 = j8;
        }
        return v4;
    }

    public final HttpURLConnection v(URL url, int i5, byte[] bArr, long j5, long j6, boolean z4, boolean z5, Map map) {
        String sb;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f119t);
        httpURLConnection.setReadTimeout(this.f120u);
        HashMap hashMap = new HashMap();
        E.v vVar = this.f122w;
        if (vVar != null) {
            hashMap.putAll(vVar.y());
        }
        hashMap.putAll(this.f123x.y());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = C.f11a;
        if (j5 == 0 && j6 == -1) {
            sb = null;
        } else {
            StringBuilder sb2 = new StringBuilder("bytes=");
            sb2.append(j5);
            sb2.append("-");
            if (j6 != -1) {
                sb2.append((j5 + j6) - 1);
            }
            sb = sb2.toString();
        }
        if (sb != null) {
            httpURLConnection.setRequestProperty("Range", sb);
        }
        String str2 = this.f121v;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str2);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z4 ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z5);
        httpURLConnection.setDoOutput(bArr != null);
        int i6 = o.f82k;
        if (i5 == 1) {
            str = "GET";
        } else if (i5 == 2) {
            str = "POST";
        } else {
            if (i5 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr != null) {
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            httpURLConnection.connect();
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    public final void x(long j5) {
        if (j5 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j5 > 0) {
            int min = (int) Math.min(j5, 4096);
            InputStream inputStream = this.f112B;
            int i5 = x1.y.f16720a;
            int read = inputStream.read(bArr, 0, min);
            if (Thread.currentThread().isInterrupted()) {
                throw new z(2000, 1, new InterruptedIOException());
            }
            if (read == -1) {
                throw new z();
            }
            j5 -= read;
            k(read);
        }
    }
}
