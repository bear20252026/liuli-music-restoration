package P2;

import A2.C0032v;
import K3.o;
import android.graphics.Bitmap;
import android.webkit.MimeTypeMap;
import d.F;
import e1.AbstractC0672c;
import e4.A;
import e4.C;
import e4.C0692d;
import e4.D;
import e4.q;
import e4.v;
import e4.z;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import r4.B;
import r4.C1395k;
import r4.n;
import r4.y;

/* loaded from: classes.dex */
public final class l implements g {

    /* renamed from: f, reason: collision with root package name */
    public static final C0692d f6438f = new C0692d(true, true, -1, -1, false, false, false, -1, -1, false, false, false, null);

    /* renamed from: g, reason: collision with root package name */
    public static final C0692d f6439g = new C0692d(true, false, -1, -1, false, false, false, -1, -1, true, false, false, null);

    /* renamed from: a, reason: collision with root package name */
    public final String f6440a;

    /* renamed from: b, reason: collision with root package name */
    public final V2.m f6441b;

    /* renamed from: c, reason: collision with root package name */
    public final o3.g f6442c;

    /* renamed from: d, reason: collision with root package name */
    public final o3.g f6443d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f6444e;

    public l(String str, V2.m mVar, o3.g gVar, o3.g gVar2, boolean z4) {
        this.f6440a = str;
        this.f6441b = mVar;
        this.f6442c = gVar;
        this.f6443d = gVar2;
        this.f6444e = z4;
    }

    public static String d(String str, v vVar) {
        String b5;
        String str2 = vVar != null ? vVar.f9447a : null;
        if ((str2 == null || K3.v.g0(false, str2, "text/plain")) && (b5 = Z2.e.b(MimeTypeMap.getSingleton(), str)) != null) {
            return b5;
        }
        if (str2 != null) {
            return o.J0(str2, ';');
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x012e A[Catch: Exception -> 0x00ca, TryCatch #1 {Exception -> 0x00ca, blocks: (B:28:0x0211, B:29:0x0214, B:36:0x0153, B:38:0x0215, B:39:0x021e, B:80:0x0091, B:82:0x009c, B:85:0x00ce, B:87:0x00d2, B:91:0x00eb, B:93:0x013b, B:97:0x0103, B:99:0x010f, B:100:0x0118, B:102:0x00b0, B:104:0x00ba, B:106:0x0122, B:107:0x012d, B:108:0x012e), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01de A[Catch: Exception -> 0x018b, TryCatch #0 {Exception -> 0x018b, blocks: (B:15:0x01d8, B:17:0x01de, B:19:0x01fe, B:20:0x0203, B:23:0x0201, B:24:0x0207, B:25:0x0210, B:41:0x015b, B:44:0x0167, B:46:0x0173, B:47:0x0181, B:49:0x018d, B:51:0x0199, B:53:0x01b4, B:54:0x01b9, B:56:0x01b7, B:57:0x01bd), top: B:40:0x015b }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0207 A[Catch: Exception -> 0x018b, TryCatch #0 {Exception -> 0x018b, blocks: (B:15:0x01d8, B:17:0x01de, B:19:0x01fe, B:20:0x0203, B:23:0x0201, B:24:0x0207, B:25:0x0210, B:41:0x015b, B:44:0x0167, B:46:0x0173, B:47:0x0181, B:49:0x018d, B:51:0x0199, B:53:0x01b4, B:54:0x01b9, B:56:0x01b7, B:57:0x01bd), top: B:40:0x015b }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0215 A[Catch: Exception -> 0x00ca, TryCatch #1 {Exception -> 0x00ca, blocks: (B:28:0x0211, B:29:0x0214, B:36:0x0153, B:38:0x0215, B:39:0x021e, B:80:0x0091, B:82:0x009c, B:85:0x00ce, B:87:0x00d2, B:91:0x00eb, B:93:0x013b, B:97:0x0103, B:99:0x010f, B:100:0x0118, B:102:0x00b0, B:104:0x00ba, B:106:0x0122, B:107:0x012d, B:108:0x012e), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0091 A[Catch: Exception -> 0x00ca, TRY_ENTER, TryCatch #1 {Exception -> 0x00ca, blocks: (B:28:0x0211, B:29:0x0214, B:36:0x0153, B:38:0x0215, B:39:0x021e, B:80:0x0091, B:82:0x009c, B:85:0x00ce, B:87:0x00d2, B:91:0x00eb, B:93:0x013b, B:97:0x0103, B:99:0x010f, B:100:0x0118, B:102:0x00b0, B:104:0x00ba, B:106:0x0122, B:107:0x012d, B:108:0x012e), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x014e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    @Override // P2.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(s3.InterfaceC1488d r14) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.l.a(s3.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(e4.A r5, s3.InterfaceC1488d r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof P2.j
            if (r0 == 0) goto L13
            r0 = r6
            P2.j r0 = (P2.j) r0
            int r1 = r0.f6431p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6431p = r1
            goto L18
        L13:
            P2.j r0 = new P2.j
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f6429n
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f6431p
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            e3.d.a0(r6)
            goto L90
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            e3.d.a0(r6)
            android.graphics.Bitmap$Config[] r6 = Z2.e.f8010a
            android.os.Looper r6 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            boolean r6 = C3.l.a(r6, r2)
            o3.g r2 = r4.f6442c
            if (r6 == 0) goto L63
            V2.m r6 = r4.f6441b
            V2.b r6 = r6.f7482o
            boolean r6 = r6.f7354n
            if (r6 != 0) goto L5d
            java.lang.Object r6 = r2.getValue()
            e4.e r6 = (e4.InterfaceC0693e) r6
            e4.x r6 = (e4.x) r6
            i4.h r5 = r6.a(r5)
            e4.D r5 = r5.f()
            goto L93
        L5d:
            android.os.NetworkOnMainThreadException r5 = new android.os.NetworkOnMainThreadException
            r5.<init>()
            throw r5
        L63:
            java.lang.Object r6 = r2.getValue()
            e4.e r6 = (e4.InterfaceC0693e) r6
            e4.x r6 = (e4.x) r6
            i4.h r5 = r6.a(r5)
            r0.f6431p = r3
            N3.h r6 = new N3.h
            s3.d r0 = e4.l.F(r0)
            r6.<init>(r3, r0)
            r6.t()
            Z2.f r0 = new Z2.f
            r2 = 0
            r0.<init>(r5, r2, r6)
            r5.e(r0)
            r6.w(r0)
            java.lang.Object r6 = r6.s()
            if (r6 != r1) goto L90
            return r1
        L90:
            r5 = r6
            e4.D r5 = (e4.D) r5
        L93:
            boolean r6 = r5.f()
            if (r6 != 0) goto Lbd
            r6 = 304(0x130, float:4.26E-43)
            int r0 = r5.f9321q
            if (r0 == r6) goto Lbd
            M2.n r6 = r5.f9324t
            if (r6 == 0) goto La6
            Z2.e.a(r6)
        La6:
            D0.e r6 = new D0.e
            java.lang.String r1 = "HTTP "
            java.lang.String r2 = ": "
            java.lang.StringBuilder r0 = f1.AbstractC0703a.j(r1, r0, r2)
            java.lang.String r5 = r5.f9320p
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r6.<init>(r5)
            throw r6
        Lbd:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.l.b(e4.A, s3.d):java.lang.Object");
    }

    public final n c() {
        Object value = this.f6443d.getValue();
        C3.l.c(value);
        return ((N2.j) value).f6015a;
    }

    public final A e() {
        z zVar = new z();
        zVar.e(this.f6440a);
        V2.m mVar = this.f6441b;
        q qVar = mVar.f7477j;
        C3.l.f(qVar, "headers");
        zVar.f9504c = qVar.e();
        for (Map.Entry entry : mVar.f7478k.f7494a.entrySet()) {
            Object key = entry.getKey();
            C3.l.d(key, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            Class cls = (Class) key;
            Object value = entry.getValue();
            if (value == null) {
                zVar.f9506e.remove(cls);
            } else {
                if (zVar.f9506e.isEmpty()) {
                    zVar.f9506e = new LinkedHashMap();
                }
                LinkedHashMap linkedHashMap = zVar.f9506e;
                Object cast = cls.cast(value);
                C3.l.c(cast);
                linkedHashMap.put(cls, cast);
            }
        }
        V2.b bVar = mVar.f7481n;
        boolean z4 = bVar.f7354n;
        boolean z5 = mVar.f7482o.f7354n;
        if (!z5 && z4) {
            zVar.b(C0692d.f9360o);
        } else if (!z5 || z4) {
            if (!z5 && !z4) {
                zVar.b(f6439g);
            }
        } else if (bVar.f7355o) {
            zVar.b(C0692d.f9359n);
        } else {
            zVar.b(f6438f);
        }
        return zVar.a();
    }

    public final U2.b f(N2.i iVar) {
        Throwable th;
        U2.b bVar;
        try {
            n c5 = c();
            N2.d dVar = iVar.f6014n;
            if (!(!dVar.f5991o)) {
                throw new IllegalStateException("snapshot is closed".toString());
            }
            B n5 = e3.f.n(c5.l((y) dVar.f5990n.f5983c.get(0)));
            try {
                bVar = new U2.b(n5);
                try {
                    n5.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    n5.close();
                } catch (Throwable th4) {
                    AbstractC0672c.k(th3, th4);
                }
                th = th3;
                bVar = null;
            }
            if (th == null) {
                return bVar;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }

    public final M2.m g(N2.i iVar) {
        N2.d dVar = iVar.f6014n;
        if (!(!dVar.f5991o)) {
            throw new IllegalStateException("snapshot is closed".toString());
        }
        y yVar = (y) dVar.f5990n.f5983c.get(1);
        n c5 = c();
        String str = this.f6441b.f7476i;
        if (str == null) {
            str = this.f6440a;
        }
        return new M2.m(yVar, c5, str, iVar);
    }

    public final N2.i h(N2.i iVar, A a5, D d5, U2.b bVar) {
        C0032v c0032v;
        Throwable th;
        G1.A f5;
        Throwable th2 = null;
        if (!this.f6441b.f7481n.f7355o || (this.f6444e && (a5.a().f9362b || d5.b().f9362b || C3.l.a(d5.f9323s.a("Vary"), "*")))) {
            if (iVar != null) {
                Z2.e.a(iVar);
            }
            return null;
        }
        if (iVar != null) {
            N2.d dVar = iVar.f6014n;
            N2.g gVar = dVar.f5992p;
            synchronized (gVar) {
                dVar.close();
                f5 = gVar.f(dVar.f5990n.f5981a);
            }
            if (f5 != null) {
                c0032v = new C0032v(f5);
            }
            c0032v = null;
        } else {
            N2.j jVar = (N2.j) this.f6443d.getValue();
            if (jVar != null) {
                String str = this.f6441b.f7476i;
                if (str == null) {
                    str = this.f6440a;
                }
                N2.g gVar2 = jVar.f6016b;
                C1395k c1395k = C1395k.f14155q;
                G1.A f6 = gVar2.f(F.t(str).c("SHA-256").e());
                if (f6 != null) {
                    c0032v = new C0032v(f6);
                }
            }
            c0032v = null;
        }
        if (c0032v == null) {
            return null;
        }
        try {
            try {
                if (d5.f9321q != 304 || bVar == null) {
                    r4.A m2 = e3.f.m(c().k(((G1.A) c0032v.f311n).f(0)));
                    try {
                        new U2.b(d5).a(m2);
                        try {
                            m2.close();
                            th = null;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        try {
                            m2.close();
                        } catch (Throwable th5) {
                            AbstractC0672c.k(th4, th5);
                        }
                        th = th4;
                    }
                    if (th != null) {
                        throw th;
                    }
                    r4.A m5 = e3.f.m(c().k(((G1.A) c0032v.f311n).f(1)));
                    try {
                        M2.n nVar = d5.f9324t;
                        C3.l.c(nVar);
                        nVar.i().O(m5);
                        try {
                            m5.close();
                        } catch (Throwable th6) {
                            th2 = th6;
                        }
                    } catch (Throwable th7) {
                        th2 = th7;
                        try {
                            m5.close();
                        } catch (Throwable th8) {
                            AbstractC0672c.k(th2, th8);
                        }
                    }
                    if (th2 != null) {
                        throw th2;
                    }
                } else {
                    C g5 = d5.g();
                    g5.f9309f = m4.d.u(bVar.f7258f, d5.f9323s).e();
                    D a6 = g5.a();
                    r4.A m6 = e3.f.m(c().k(((G1.A) c0032v.f311n).f(0)));
                    try {
                        new U2.b(a6).a(m6);
                        try {
                            m6.close();
                        } catch (Throwable th9) {
                            th2 = th9;
                        }
                    } catch (Throwable th10) {
                        th2 = th10;
                        try {
                            m6.close();
                        } catch (Throwable th11) {
                            AbstractC0672c.k(th2, th11);
                        }
                    }
                    if (th2 != null) {
                        throw th2;
                    }
                }
                N2.i n5 = c0032v.n();
                Z2.e.a(d5);
                return n5;
            } catch (Exception e5) {
                Bitmap.Config[] configArr = Z2.e.f8010a;
                try {
                    ((G1.A) c0032v.f311n).b(false);
                } catch (Exception unused) {
                }
                throw e5;
            }
        } catch (Throwable th12) {
            Z2.e.a(d5);
            throw th12;
        }
    }
}
