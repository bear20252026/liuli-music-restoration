package d;

import Q1.C0439k;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import c3.C0580I;
import c3.f0;
import e4.AbstractC0691c;
import f1.AbstractC0703a;
import g0.C0743u;
import g0.I;
import g0.K;
import g0.S;
import g0.V;
import j3.C0853D;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import l2.InterfaceC0951f;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import p.C1268t;
import p2.C1286h;
import p3.AbstractC1308p;
import r2.C1382b;
import r4.C1389e;
import r4.C1395k;
import s2.C1484a;
import t2.C1506e;
import u1.C1530q;
import u2.C1539a;
import v.AbstractC1557c;
import w1.C1658b;
import z2.InterfaceC1921x;

/* loaded from: classes.dex */
public class F implements S, InterfaceC0951f, n2.k, InterfaceC1921x {

    /* renamed from: o, reason: collision with root package name */
    public static F f9068o;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9069n;

    public /* synthetic */ F(int i5) {
        this.f9069n = i5;
    }

    public static g0.D B(o3.j[] jVarArr, long j5, long j6, int i5) {
        ArrayList arrayList = new ArrayList(jVarArr.length);
        for (o3.j jVar : jVarArr) {
            arrayList.add(new C0743u(((C0743u) jVar.f13146o).f9689a));
        }
        ArrayList arrayList2 = new ArrayList(jVarArr.length);
        for (o3.j jVar2 : jVarArr) {
            arrayList2.add(Float.valueOf(((Number) jVar2.f13145n).floatValue()));
        }
        return new g0.D(arrayList, arrayList2, j5, j6, i5);
    }

    public static g0.D C(List list) {
        return new g0.D(list, null, 0L, 9187343241974906880L, 0);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [g3.n, java.lang.Object, g3.w] */
    public static g3.w D(f0 f0Var) {
        C0580I listIterator = f0Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((u1.G) listIterator.next()).f14964b == null) {
                UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
                ?? obj = new Object();
                obj.m(unsupportedOperationException);
                return obj;
            }
        }
        return AbstractC0691c.v(f0Var);
    }

    public static K E(List list, long j5, float f5, int i5) {
        if ((i5 & 2) != 0) {
            j5 = 9205357640488583168L;
        }
        long j6 = j5;
        if ((i5 & 4) != 0) {
            f5 = Float.POSITIVE_INFINITY;
        }
        return new K(list, j6, f5, 0);
    }

    public static V F(List list) {
        return new V(9205357640488583168L, list);
    }

    public static g0.D G(List list, float f5, float f6, int i5) {
        if ((i5 & 2) != 0) {
            f5 = 0.0f;
        }
        if ((i5 & 4) != 0) {
            f6 = Float.POSITIVE_INFINITY;
        }
        return new g0.D(list, null, e3.d.r(0.0f, f5), e3.d.r(0.0f, f6), 0);
    }

    public static g0.D H(o3.j[] jVarArr) {
        return B((o3.j[]) Arrays.copyOf(jVarArr, jVarArr.length), e3.d.r(0.0f, 0.0f), e3.d.r(0.0f, Float.POSITIVE_INFINITY), 0);
    }

    public static final String k(byte[] bArr, byte[][] bArr2, int i5) {
        int i6;
        boolean z4;
        int i7;
        int i8;
        int i9 = -1;
        byte[] bArr3 = PublicSuffixDatabase.f13168e;
        int length = bArr.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = (i10 + length) / 2;
            while (i11 > i9 && bArr[i11] != 10) {
                i11 += i9;
            }
            int i12 = i11 + 1;
            int i13 = 1;
            while (true) {
                i6 = i12 + i13;
                if (bArr[i6] == 10) {
                    break;
                }
                i13++;
            }
            int i14 = i6 - i12;
            int i15 = i5;
            boolean z5 = false;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (z5) {
                    i7 = 46;
                    z4 = false;
                } else {
                    byte b5 = bArr2[i15][i16];
                    byte[] bArr4 = f4.b.f9556a;
                    int i18 = b5 & 255;
                    z4 = z5;
                    i7 = i18;
                }
                byte b6 = bArr[i12 + i17];
                byte[] bArr5 = f4.b.f9556a;
                i8 = i7 - (b6 & 255);
                if (i8 != 0) {
                    break;
                }
                i17++;
                i16++;
                if (i17 == i14) {
                    break;
                }
                if (bArr2[i15].length != i16) {
                    z5 = z4;
                } else {
                    if (i15 == bArr2.length - 1) {
                        break;
                    }
                    i15++;
                    z5 = true;
                    i16 = -1;
                }
            }
            if (i8 >= 0) {
                if (i8 <= 0) {
                    int i19 = i14 - i17;
                    int length2 = bArr2[i15].length - i16;
                    int length3 = bArr2.length;
                    for (int i20 = i15 + 1; i20 < length3; i20++) {
                        length2 += bArr2[i20].length;
                    }
                    if (length2 >= i19) {
                        if (length2 <= i19) {
                            Charset charset = StandardCharsets.UTF_8;
                            C3.l.e(charset, "UTF_8");
                            return new String(bArr, i12, i14, charset);
                        }
                    }
                }
                i10 = i6 + 1;
                i9 = -1;
            }
            length = i11;
            i9 = -1;
        }
        return null;
    }

    public static final float[] l() {
        float[] fArr = C1268t.f13486s;
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[91];
        C1268t.f13486s = fArr2;
        return fArr2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, r4.e] */
    public static final void m(C1389e c1389e, long j5, boolean z4) {
        C1389e c1389e2;
        ReentrantLock reentrantLock = C1389e.f14143h;
        if (C1389e.f14147l == null) {
            C1389e.f14147l = new Object();
            Thread thread = new Thread("Okio Watchdog");
            thread.setDaemon(true);
            thread.start();
        }
        long nanoTime = System.nanoTime();
        if (j5 != 0 && z4) {
            c1389e.f14150g = Math.min(j5, c1389e.c() - nanoTime) + nanoTime;
        } else if (j5 != 0) {
            c1389e.f14150g = j5 + nanoTime;
        } else {
            if (!z4) {
                throw new AssertionError();
            }
            c1389e.f14150g = c1389e.c();
        }
        long j6 = c1389e.f14150g - nanoTime;
        C1389e c1389e3 = C1389e.f14147l;
        C3.l.c(c1389e3);
        while (true) {
            c1389e2 = c1389e3.f14149f;
            if (c1389e2 == null || j6 < c1389e2.f14150g - nanoTime) {
                break;
            }
            C3.l.c(c1389e2);
            c1389e3 = c1389e2;
        }
        c1389e.f14149f = c1389e2;
        c1389e3.f14149f = c1389e;
        if (c1389e3 == C1389e.f14147l) {
            C1389e.f14144i.signal();
        }
    }

    public static final boolean n(r4.y yVar) {
        r4.y yVar2 = s4.e.f14710e;
        yVar.getClass();
        C1395k c1395k = s4.c.f14702a;
        C1395k c1395k2 = yVar.f14191n;
        int k5 = C1395k.k(c1395k2, c1395k);
        if (k5 == -1) {
            k5 = C1395k.k(c1395k2, s4.c.f14703b);
        }
        if (k5 != -1) {
            c1395k2 = C1395k.o(c1395k2, k5 + 1, 0, 2);
        } else if (yVar.g() != null && c1395k2.d() == 2) {
            c1395k2 = C1395k.f14155q;
        }
        return !K3.v.Y(true, c1395k2.q(), ".class");
    }

    public static ArrayList o(List list) {
        C3.l.f(list, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((e4.y) obj) != e4.y.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1308p.c0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((e4.y) it.next()).f9501n);
        }
        return arrayList2;
    }

    public static C1389e p() {
        C1389e c1389e = C1389e.f14147l;
        C3.l.c(c1389e);
        C1389e c1389e2 = c1389e.f14149f;
        if (c1389e2 == null) {
            long nanoTime = System.nanoTime();
            C1389e.f14144i.await(C1389e.f14145j, TimeUnit.MILLISECONDS);
            C1389e c1389e3 = C1389e.f14147l;
            C3.l.c(c1389e3);
            if (c1389e3.f14149f != null || System.nanoTime() - nanoTime < C1389e.f14146k) {
                return null;
            }
            return C1389e.f14147l;
        }
        long nanoTime2 = c1389e2.f14150g - System.nanoTime();
        if (nanoTime2 > 0) {
            C1389e.f14144i.await(nanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        C1389e c1389e4 = C1389e.f14147l;
        C3.l.c(c1389e4);
        c1389e4.f14149f = c1389e2.f14149f;
        c1389e2.f14149f = null;
        c1389e2.f14148e = 2;
        return c1389e2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [r4.h, java.lang.Object] */
    public static byte[] q(List list) {
        C3.l.f(list, "protocols");
        ?? obj = new Object();
        Iterator it = o(list).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            obj.Q(str.length());
            obj.X(str);
        }
        return obj.x(obj.f14154o);
    }

    public static C1395k r(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = i5 * 2;
            bArr[i5] = (byte) (s4.b.a(str.charAt(i6 + 1)) + (s4.b.a(str.charAt(i6)) << 4));
        }
        return new C1395k(bArr);
    }

    public static byte[] s(long j5, List list) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1658b c1658b = (C1658b) it.next();
            Bundle b5 = c1658b.b();
            Bitmap bitmap = c1658b.f16144d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                x1.c.i(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                b5.putByteArray(C1658b.f16137w, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(b5);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j5);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    public static C1395k t(String str) {
        C3.l.f(str, "<this>");
        byte[] bytes = str.getBytes(K3.a.f4666a);
        C3.l.e(bytes, "getBytes(...)");
        C1395k c1395k = new C1395k(bytes);
        c1395k.f14158p = str;
        return c1395k;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [r4.h, java.lang.Object] */
    public static r4.y v(String str, boolean z4) {
        C3.l.f(str, "<this>");
        C1395k c1395k = s4.c.f14702a;
        ?? obj = new Object();
        obj.X(str);
        return s4.c.d(obj, z4);
    }

    public static r4.y w(File file) {
        String str = r4.y.f14190o;
        String file2 = file.toString();
        C3.l.e(file2, "toString(...)");
        return v(file2, false);
    }

    public static g0.D y(List list) {
        return new g0.D(list, null, e3.d.r(0.0f, 0.0f), e3.d.r(Float.POSITIVE_INFINITY, 0.0f), 0);
    }

    public static boolean z() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public boolean A(CharSequence charSequence) {
        return false;
    }

    @Override // n2.k
    public int a(C1530q c1530q) {
        switch (this.f9069n) {
            case 17:
                String str = c1530q.f15478n;
                if (str != null) {
                    char c5 = 65535;
                    switch (str.hashCode()) {
                        case -1351681404:
                            if (str.equals("application/dvbsubs")) {
                                c5 = 0;
                                break;
                            }
                            break;
                        case -1248334819:
                            if (str.equals("application/pgs")) {
                                c5 = 1;
                                break;
                            }
                            break;
                        case -1026075066:
                            if (str.equals("application/x-mp4-vtt")) {
                                c5 = 2;
                                break;
                            }
                            break;
                        case -1004728940:
                            if (str.equals("text/vtt")) {
                                c5 = 3;
                                break;
                            }
                            break;
                        case 691401887:
                            if (str.equals("application/x-quicktime-tx3g")) {
                                c5 = 4;
                                break;
                            }
                            break;
                        case 822864842:
                            if (str.equals("text/x-ssa")) {
                                c5 = 5;
                                break;
                            }
                            break;
                        case 1668750253:
                            if (str.equals("application/x-subrip")) {
                                c5 = 6;
                                break;
                            }
                            break;
                        case 1693976202:
                            if (str.equals("application/ttml+xml")) {
                                c5 = 7;
                                break;
                            }
                            break;
                    }
                    switch (c5) {
                        case 0:
                        case 1:
                        case 2:
                        case 4:
                            return 2;
                        case 3:
                        case AbstractC1557c.f15657f /* 5 */:
                        case AbstractC1557c.f15655d /* 6 */:
                        case 7:
                            return 1;
                    }
                }
                throw new IllegalArgumentException(AbstractC0703a.h("Unsupported MIME type: ", str));
            default:
                return 1;
        }
    }

    @Override // l2.InterfaceC0951f
    public Q1.C c() {
        return new Q1.t(-9223372036854775807L);
    }

    @Override // g0.S
    public I d(long j5, T0.k kVar, T0.b bVar) {
        return new g0.G(e3.f.f(0L, j5));
    }

    @Override // n2.k
    public boolean f(C1530q c1530q) {
        switch (this.f9069n) {
            case 17:
                String str = c1530q.f15478n;
                return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
            default:
                return false;
        }
    }

    @Override // n2.k
    public n2.m g(C1530q c1530q) {
        n2.m c1286h;
        switch (this.f9069n) {
            case 17:
                String str = c1530q.f15478n;
                if (str != null) {
                    List list = c1530q.f15481q;
                    char c5 = 65535;
                    switch (str.hashCode()) {
                        case -1351681404:
                            if (str.equals("application/dvbsubs")) {
                                c5 = 0;
                                break;
                            }
                            break;
                        case -1248334819:
                            if (str.equals("application/pgs")) {
                                c5 = 1;
                                break;
                            }
                            break;
                        case -1026075066:
                            if (str.equals("application/x-mp4-vtt")) {
                                c5 = 2;
                                break;
                            }
                            break;
                        case -1004728940:
                            if (str.equals("text/vtt")) {
                                c5 = 3;
                                break;
                            }
                            break;
                        case 691401887:
                            if (str.equals("application/x-quicktime-tx3g")) {
                                c5 = 4;
                                break;
                            }
                            break;
                        case 822864842:
                            if (str.equals("text/x-ssa")) {
                                c5 = 5;
                                break;
                            }
                            break;
                        case 1668750253:
                            if (str.equals("application/x-subrip")) {
                                c5 = 6;
                                break;
                            }
                            break;
                        case 1693976202:
                            if (str.equals("application/ttml+xml")) {
                                c5 = 7;
                                break;
                            }
                            break;
                    }
                    switch (c5) {
                        case 0:
                            c1286h = new C1286h(list);
                            break;
                        case 1:
                            return new D2.a(8);
                        case 2:
                            return new Q1.y(1);
                        case 3:
                            return new C0853D(5);
                        case 4:
                            c1286h = new C1539a(list);
                            break;
                        case AbstractC1557c.f15657f /* 5 */:
                            c1286h = new C1382b(list);
                            break;
                        case AbstractC1557c.f15655d /* 6 */:
                            return new C1484a();
                        case 7:
                            return new C1506e();
                    }
                    return c1286h;
                }
                throw new IllegalArgumentException(AbstractC0703a.h("Unsupported MIME type: ", str));
            default:
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
        }
    }

    @Override // l2.InterfaceC0951f
    public long h(C0439k c0439k) {
        return -1L;
    }

    @Override // l2.InterfaceC0951f
    public void j(long j5) {
    }

    public String toString() {
        switch (this.f9069n) {
            case 3:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }

    public Signature[] x(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
