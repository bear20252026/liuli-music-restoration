package m4;

import B1.s;
import B2.a0;
import B2.d0;
import C.C0076h;
import C.L;
import C3.x;
import H0.C0205f;
import H0.I;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.C0387y;
import N.InterfaceC0341a0;
import N.V;
import N0.y;
import N3.InterfaceC0417w;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC0524t;
import d.C0625C;
import d.InterfaceC0626D;
import d.t;
import e.AbstractC0653f;
import e.C0656i;
import e.C0657j;
import f0.C0699c;
import f1.AbstractC0703a;
import g0.C0743u;
import g0.U;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import o3.z;
import s0.AbstractC1480o;
import s0.C1473h;
import s0.q;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: b, reason: collision with root package name */
    public static C1025e f12688b;

    /* renamed from: c, reason: collision with root package name */
    public static C1025e f12689c;

    /* renamed from: d, reason: collision with root package name */
    public static C1025e f12690d;

    /* renamed from: e, reason: collision with root package name */
    public static C1025e f12691e;

    /* renamed from: f, reason: collision with root package name */
    public static C1025e f12692f;

    /* renamed from: g, reason: collision with root package name */
    public static C1025e f12693g;

    /* renamed from: h, reason: collision with root package name */
    public static C1025e f12694h;

    /* renamed from: i, reason: collision with root package name */
    public static C1025e f12695i;

    /* renamed from: j, reason: collision with root package name */
    public static C1025e f12696j;

    /* renamed from: k, reason: collision with root package name */
    public static C1025e f12697k;

    /* renamed from: l, reason: collision with root package name */
    public static Boolean f12698l;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12699a;

    public /* synthetic */ l(int i5) {
        this.f12699a = i5;
    }

    public static M0.k A() {
        return M0.k.f5263t;
    }

    public static final C0205f B(y yVar, int i5) {
        C0205f c0205f = yVar.f5906a;
        long j5 = yVar.f5907b;
        return c0205f.subSequence(I.d(j5), Math.min(I.d(j5) + i5, yVar.f5906a.f2873a.length()));
    }

    public static final C0205f C(y yVar, int i5) {
        C0205f c0205f = yVar.f5906a;
        long j5 = yVar.f5907b;
        return c0205f.subSequence(Math.max(0, I.e(j5) - i5), I.e(j5));
    }

    public static final C1025e D() {
        C1025e c1025e = f12689c;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("AutoMirrored.Rounded.VolumeUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(3.0f, 10.0f);
        cVar.w(4.0f);
        cVar.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        cVar.o(3.0f);
        cVar.q(3.29f, 3.29f);
        cVar.l(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
        cVar.p(12.0f, 6.41f);
        cVar.l(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
        cVar.p(7.0f, 9.0f);
        cVar.p(4.0f, 9.0f);
        cVar.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        cVar.j();
        cVar.r(16.5f, 12.0f);
        cVar.l(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        cVar.w(8.05f);
        cVar.l(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        cVar.j();
        cVar.r(14.0f, 4.45f);
        cVar.w(0.2f);
        cVar.l(0.0f, 0.38f, 0.25f, 0.71f, 0.6f, 0.85f);
        cVar.k(17.18f, 6.53f, 19.0f, 9.06f, 19.0f, 12.0f);
        cVar.t(-1.82f, 5.47f, -4.4f, 6.5f);
        cVar.l(-0.36f, 0.14f, -0.6f, 0.47f, -0.6f, 0.85f);
        cVar.w(0.2f);
        cVar.l(0.0f, 0.63f, 0.63f, 1.07f, 1.21f, 0.85f);
        cVar.k(18.6f, 19.11f, 21.0f, 15.84f, 21.0f, 12.0f);
        cVar.t(-2.4f, -7.11f, -5.79f, -8.4f);
        cVar.l(-0.58f, -0.23f, -1.21f, 0.22f, -1.21f, 0.85f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f12689c = b5;
        return b5;
    }

    public static final boolean E(C1473h c1473h) {
        List list = c1473h.f14623a;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (!AbstractC1480o.e(((q) list.get(i5)).f14646i, 2)) {
                return false;
            }
        }
        return true;
    }

    public static MappedByteBuffer F(Context context, Uri uri) {
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    openFileDescriptor.close();
                    return map;
                } finally {
                }
            } catch (Throwable th) {
                try {
                    openFileDescriptor.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static final long G(float f5, long j5) {
        return (Float.isNaN(f5) || f5 >= 1.0f) ? j5 : C0743u.c(C0743u.e(j5) * f5, j5);
    }

    public static final long H(long j5) {
        return (Math.round(C0699c.e(j5)) & 4294967295L) | (Math.round(C0699c.d(j5)) << 32);
    }

    public static final long a(int i5, int i6) {
        return (i6 & 4294967295L) | (i5 << 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [e.i, java.lang.Object, d.t] */
    public static final void b(boolean z4, B3.e eVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-642000585);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.h(z4) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(eVar) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            InterfaceC0341a0 U4 = C0346d.U(eVar, c0372q);
            c0372q.Y(-723524056);
            c0372q.Y(-3687241);
            Object N4 = c0372q.N();
            V v4 = C0364m.f5651a;
            if (N4 == v4) {
                C0387y c0387y = new C0387y(C0346d.B(c0372q));
                c0372q.h0(c0387y);
                N4 = c0387y;
            }
            c0372q.q(false);
            InterfaceC0417w interfaceC0417w = ((C0387y) N4).f5790n;
            c0372q.q(false);
            c0372q.Y(-1071578902);
            Object N5 = c0372q.N();
            Object obj = N5;
            if (N5 == v4) {
                B3.e eVar2 = (B3.e) U4.getValue();
                ?? tVar = new t(z4);
                tVar.f9191d = interfaceC0417w;
                tVar.f9192e = eVar2;
                c0372q.h0(tVar);
                obj = tVar;
            }
            C0656i c0656i = (C0656i) obj;
            c0372q.q(false);
            B3.e eVar3 = (B3.e) U4.getValue();
            c0372q.Y(-1071578713);
            boolean g5 = c0372q.g(eVar3) | c0372q.g(interfaceC0417w);
            Object N6 = c0372q.N();
            if (g5 || N6 == v4) {
                c0656i.f9192e = (B3.e) U4.getValue();
                c0656i.f9191d = interfaceC0417w;
                c0372q.h0(z.f13166a);
            }
            c0372q.q(false);
            Boolean valueOf = Boolean.valueOf(z4);
            c0372q.Y(-1071578541);
            boolean g6 = c0372q.g(c0656i) | c0372q.h(z4);
            Object N7 = c0372q.N();
            if (g6 || N7 == v4) {
                N7 = new C0657j(c0656i, z4, null);
                c0372q.h0(N7);
            }
            c0372q.q(false);
            C0346d.e((B3.e) N7, c0372q, valueOf);
            InterfaceC0626D a5 = AbstractC0653f.a(c0372q);
            if (a5 == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner".toString());
            }
            C0625C a6 = a5.a();
            InterfaceC0524t interfaceC0524t = (InterfaceC0524t) c0372q.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            c0372q.Y(-1071578150);
            boolean g7 = c0372q.g(a6) | c0372q.g(interfaceC0524t) | c0372q.g(c0656i);
            Object N8 = c0372q.N();
            if (g7 || N8 == v4) {
                N8 = new C0076h(a6, interfaceC0524t, c0656i, 9);
                c0372q.h0(N8);
            }
            c0372q.q(false);
            C0346d.d(interfaceC0524t, a6, (B3.c) N8, c0372q);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new L(z4, eVar, i5, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:10:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(s0.z r7, s3.InterfaceC1488d r8) {
        /*
            boolean r0 = r8 instanceof G.C0191u
            if (r0 == 0) goto L13
            r0 = r8
            G.u r0 = (G.C0191u) r0
            int r1 = r0.f2665p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2665p = r1
            goto L18
        L13:
            G.u r0 = new G.u
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f2664o
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f2665p
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            s0.z r7 = r0.f2663n
            e3.d.a0(r8)
            goto L41
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            e3.d.a0(r8)
        L34:
            s0.i r8 = s0.EnumC1474i.f14627o
            r0.f2663n = r7
            r0.f2665p = r3
            java.lang.Object r8 = r7.c(r8, r0)
            if (r8 != r1) goto L41
            goto L5d
        L41:
            s0.h r8 = (s0.C1473h) r8
            java.util.List r2 = r8.f14623a
            int r4 = r2.size()
            r5 = 0
        L4a:
            if (r5 >= r4) goto L5c
            java.lang.Object r6 = r2.get(r5)
            s0.q r6 = (s0.q) r6
            boolean r6 = s0.AbstractC1480o.a(r6)
            if (r6 != 0) goto L59
            goto L34
        L59:
            int r5 = r5 + 1
            goto L4a
        L5c:
            r1 = r8
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: m4.l.c(s0.z, s3.d):java.lang.Object");
    }

    public static final void d(int i5, List list) {
        int size = list.size();
        if (i5 < 0 || i5 >= size) {
            throw new IndexOutOfBoundsException("Index " + i5 + " is out of bounds. The list has " + size + " elements.");
        }
    }

    public static final void e(int i5, int i6, List list) {
        int size = list.size();
        if (i5 > i6) {
            throw new IllegalArgumentException("Indices are out of order. fromIndex (" + i5 + ") is greater than toIndex (" + i6 + ").");
        }
        if (i5 < 0) {
            throw new IndexOutOfBoundsException(s.g("fromIndex (", i5, ") is less than 0."));
        }
        if (i6 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i6 + ") is more than than the list size (" + size + ')');
    }

    public static final K3.j f(Matcher matcher, int i5, CharSequence charSequence) {
        if (matcher.find(i5)) {
            return new K3.j(matcher, charSequence);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object g(s0.z r11, A2.C0032v r12, G.C0182k r13, s0.C1473h r14, s3.InterfaceC1488d r15) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m4.l.g(s0.z, A2.v, G.k, s0.h, s3.d):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00aa A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:12:0x002b, B:13:0x00a2, B:15:0x00aa, B:17:0x00b6, B:19:0x00c2, B:21:0x00c5, B:24:0x00c8, B:28:0x00cc, B:32:0x0041, B:34:0x0065, B:36:0x0069, B:40:0x0087, B:46:0x004b), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cc A[Catch: CancellationException -> 0x0030, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:12:0x002b, B:13:0x00a2, B:15:0x00aa, B:17:0x00b6, B:19:0x00c2, B:21:0x00c5, B:24:0x00c8, B:28:0x00cc, B:32:0x0041, B:34:0x0065, B:36:0x0069, B:40:0x0087, B:46:0x004b), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069 A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:12:0x002b, B:13:0x00a2, B:15:0x00aa, B:17:0x00b6, B:19:0x00c2, B:21:0x00c5, B:24:0x00c8, B:28:0x00cc, B:32:0x0041, B:34:0x0065, B:36:0x0069, B:40:0x0087, B:46:0x004b), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(s0.z r11, C.InterfaceC0100t0 r12, s0.C1473h r13, s3.InterfaceC1488d r14) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m4.l.h(s0.z, C.t0, s0.h, s3.d):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r7v4, types: [C3.w, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object i(androidx.lifecycle.J r6, s3.InterfaceC1488d r7) {
        /*
            boolean r0 = r7 instanceof Z2.b
            if (r0 == 0) goto L13
            r0 = r7
            Z2.b r0 = (Z2.b) r0
            int r1 = r0.f8007q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8007q = r1
            goto L18
        L13:
            Z2.b r0 = new Z2.b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f8006p
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f8007q
            o3.z r3 = o3.z.f13166a
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            C3.w r6 = r0.f8005o
            androidx.lifecycle.J r0 = r0.f8004n
            e3.d.a0(r7)     // Catch: java.lang.Throwable -> L2d
            goto L71
        L2d:
            r7 = move-exception
            goto L80
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            e3.d.a0(r7)
            androidx.lifecycle.o r7 = r6.j()
            androidx.lifecycle.o r2 = androidx.lifecycle.EnumC0520o.f8580q
            int r7 = r7.compareTo(r2)
            if (r7 < 0) goto L47
            return r3
        L47:
            C3.w r7 = new C3.w
            r7.<init>()
            r0.f8004n = r6     // Catch: java.lang.Throwable -> L7b
            r0.f8005o = r7     // Catch: java.lang.Throwable -> L7b
            r0.f8007q = r4     // Catch: java.lang.Throwable -> L7b
            N3.h r2 = new N3.h     // Catch: java.lang.Throwable -> L7b
            s3.d r0 = e4.l.F(r0)     // Catch: java.lang.Throwable -> L7b
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> L7b
            r2.t()     // Catch: java.lang.Throwable -> L7b
            Z2.c r0 = new Z2.c     // Catch: java.lang.Throwable -> L7b
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L7b
            r7.f1301n = r0     // Catch: java.lang.Throwable -> L7b
            r6.a(r0)     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r0 = r2.s()     // Catch: java.lang.Throwable -> L7b
            if (r0 != r1) goto L6f
            return r1
        L6f:
            r0 = r6
            r6 = r7
        L71:
            java.lang.Object r6 = r6.f1301n
            androidx.lifecycle.s r6 = (androidx.lifecycle.InterfaceC0523s) r6
            if (r6 == 0) goto L7a
            r0.n(r6)
        L7a:
            return r3
        L7b:
            r0 = move-exception
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
        L80:
            java.lang.Object r6 = r6.f1301n
            androidx.lifecycle.s r6 = (androidx.lifecycle.InterfaceC0523s) r6
            if (r6 == 0) goto L89
            r0.n(r6)
        L89:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: m4.l.i(androidx.lifecycle.J, s3.d):java.lang.Object");
    }

    public static String j(int i5, int i6, String str) {
        if (i5 < 0) {
            return q0.c.Q("%s (%s) must not be negative", str, Integer.valueOf(i5));
        }
        if (i6 >= 0) {
            return q0.c.Q("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i5), Integer.valueOf(i6));
        }
        throw new IllegalArgumentException(AbstractC0703a.g("negative size: ", i6));
    }

    public static void k(boolean z4, String str, long j5) {
        if (!z4) {
            throw new IllegalArgumentException(q0.c.Q(str, Long.valueOf(j5)));
        }
    }

    public static void l(int i5, int i6) {
        String Q4;
        if (i5 < 0 || i5 >= i6) {
            if (i5 < 0) {
                Q4 = q0.c.Q("%s (%s) must not be negative", "index", Integer.valueOf(i5));
            } else {
                if (i6 < 0) {
                    throw new IllegalArgumentException(AbstractC0703a.g("negative size: ", i6));
                }
                Q4 = q0.c.Q("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i5), Integer.valueOf(i6));
            }
            throw new IndexOutOfBoundsException(Q4);
        }
    }

    public static void m(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void n(int i5, int i6) {
        if (i5 < 0 || i5 > i6) {
            throw new IndexOutOfBoundsException(j(i5, i6, "index"));
        }
    }

    public static void o(int i5, int i6, int i7) {
        if (i5 < 0 || i6 < i5 || i6 > i7) {
            throw new IndexOutOfBoundsException((i5 < 0 || i5 > i7) ? j(i5, i7, "start index") : (i6 < 0 || i6 > i7) ? j(i6, i7, "end index") : q0.c.Q("end index (%s) must not be less than start index (%s)", Integer.valueOf(i6), Integer.valueOf(i5)));
        }
    }

    public static final int p(W3.a aVar) {
        int hashCode = aVar.getDescriptor().b().hashCode();
        int e5 = aVar.getDescriptor().e();
        for (int i5 = 0; i5 < e5; i5++) {
            hashCode = (hashCode * 31) + aVar.getDescriptor().f(i5).hashCode();
        }
        return hashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x0125, code lost:
    
        if (r14 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x00d9, code lost:
    
        if (r14 == false) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0198 A[Catch: NoSuchFieldException -> 0x01b0, TryCatch #4 {NoSuchFieldException -> 0x01b0, blocks: (B:80:0x018a, B:82:0x0198, B:91:0x01b8, B:87:0x01ad), top: B:79:0x018a }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b8 A[Catch: NoSuchFieldException -> 0x01b0, TRY_LEAVE, TryCatch #4 {NoSuchFieldException -> 0x01b0, blocks: (B:80:0x018a, B:82:0x0198, B:91:0x01b8, B:87:0x01ad), top: B:79:0x018a }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ca A[Catch: NoSuchFieldException -> 0x01cd, TRY_LEAVE, TryCatch #1 {NoSuchFieldException -> 0x01cd, blocks: (B:95:0x01bf, B:96:0x01c6, B:98:0x01ca), top: B:94:0x01bf }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0202  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String q(java.lang.Object r18, java.util.LinkedHashMap r19) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m4.l.q(java.lang.Object, java.util.LinkedHashMap):java.lang.String");
    }

    public static final C1025e r() {
        C1025e c1025e = f12690d;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Add", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(18.0f, 13.0f);
        cVar.o(-5.0f);
        cVar.w(5.0f);
        cVar.l(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        cVar.t(-1.0f, -0.45f, -1.0f, -1.0f);
        cVar.w(-5.0f);
        cVar.n(6.0f);
        cVar.l(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        cVar.t(0.45f, -1.0f, 1.0f, -1.0f);
        cVar.o(5.0f);
        cVar.v(6.0f);
        cVar.l(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        cVar.t(1.0f, 0.45f, 1.0f, 1.0f);
        cVar.w(5.0f);
        cVar.o(5.0f);
        cVar.l(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        cVar.t(-0.45f, 1.0f, -1.0f, 1.0f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f12690d = b5;
        return b5;
    }

    public static final C1025e s() {
        C1025e c1025e = f12688b;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("AutoMirrored.Rounded.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(19.0f, 11.0f);
        cVar.n(7.83f);
        cVar.q(4.88f, -4.88f);
        cVar.l(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        cVar.l(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        cVar.q(-6.59f, 6.59f);
        cVar.l(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        cVar.q(6.59f, 6.59f);
        cVar.l(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        cVar.l(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        cVar.p(7.83f, 13.0f);
        cVar.n(19.0f);
        cVar.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        cVar.t(-0.45f, -1.0f, -1.0f, -1.0f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f12688b = b5;
        return b5;
    }

    public static final C1025e t() {
        C1025e c1025e = f12692f;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c cVar = new L1.c(3);
        cVar.r(3.0f, 17.46f);
        cVar.w(3.04f);
        cVar.l(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        cVar.o(3.04f);
        cVar.l(0.13f, 0.0f, 0.26f, -0.05f, 0.35f, -0.15f);
        cVar.p(17.81f, 9.94f);
        cVar.q(-3.75f, -3.75f);
        cVar.p(3.15f, 17.1f);
        cVar.l(-0.1f, 0.1f, -0.15f, 0.22f, -0.15f, 0.36f);
        cVar.j();
        cVar.r(20.71f, 7.04f);
        cVar.l(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        cVar.q(-2.34f, -2.34f);
        cVar.l(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        cVar.q(-1.83f, 1.83f);
        cVar.q(3.75f, 3.75f);
        cVar.q(1.83f, -1.83f);
        cVar.j();
        C1024d.a(c1024d, cVar.f4874n, u4);
        C1025e b5 = c1024d.b();
        f12692f = b5;
        return b5;
    }

    public static final Class u(I3.b bVar) {
        C3.l.f(bVar, "<this>");
        Class a5 = ((C3.e) bVar).a();
        C3.l.d(a5, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return a5;
    }

    public static final Class v(I3.b bVar) {
        C3.l.f(bVar, "<this>");
        Class a5 = ((C3.e) bVar).a();
        if (!a5.isPrimitive()) {
            return a5;
        }
        String name = a5.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? a5 : Double.class;
            case 104431:
                return !name.equals("int") ? a5 : Integer.class;
            case 3039496:
                return !name.equals("byte") ? a5 : Byte.class;
            case 3052374:
                return !name.equals("char") ? a5 : Character.class;
            case 3327612:
                return !name.equals("long") ? a5 : Long.class;
            case 3625364:
                return !name.equals("void") ? a5 : Void.class;
            case 64711720:
                return !name.equals("boolean") ? a5 : Boolean.class;
            case 97526364:
                return !name.equals("float") ? a5 : Float.class;
            case 109413500:
                return !name.equals("short") ? a5 : Short.class;
            default:
                return a5;
        }
    }

    public static String w(Class cls) {
        LinkedHashMap linkedHashMap = d0.f575b;
        String str = (String) linkedHashMap.get(cls);
        if (str == null) {
            a0 a0Var = (a0) cls.getAnnotation(a0.class);
            str = a0Var != null ? a0Var.value() : null;
            if (str == null || str.length() <= 0) {
                throw new IllegalArgumentException("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()).toString());
            }
            linkedHashMap.put(cls, str);
        }
        C3.l.c(str);
        return str;
    }

    public static final Object x(F0.i iVar, F0.t tVar) {
        Object obj = iVar.f2153n.get(tVar);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public static final C1025e y() {
        C1025e c1025e = f12695i;
        if (c1025e != null) {
            return c1025e;
        }
        C1024d c1024d = new C1024d("Rounded.Person", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i5 = AbstractC1017F.f11676a;
        U u4 = new U(C0743u.f9682b);
        L1.c b5 = s.b(12.0f, 12.0f);
        b5.l(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        b5.t(-1.79f, -4.0f, -4.0f, -4.0f);
        b5.t(-4.0f, 1.79f, -4.0f, 4.0f);
        b5.t(1.79f, 4.0f, 4.0f, 4.0f);
        b5.j();
        b5.r(12.0f, 14.0f);
        b5.l(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        b5.w(1.0f);
        b5.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        b5.o(14.0f);
        b5.l(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        b5.w(-1.0f);
        b5.l(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        b5.j();
        C1024d.a(c1024d, b5.f4874n, u4);
        C1025e b6 = c1024d.b();
        f12695i = b6;
        return b6;
    }

    public static final C0205f z(y yVar) {
        C0205f c0205f = yVar.f5906a;
        c0205f.getClass();
        long j5 = yVar.f5907b;
        return c0205f.subSequence(I.e(j5), I.d(j5));
    }

    public int hashCode() {
        switch (this.f12699a) {
            case 25:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.f12699a) {
            case 25:
                String b5 = x.a(getClass()).b();
                C3.l.c(b5);
                return b5;
            default:
                return super.toString();
        }
    }
}
