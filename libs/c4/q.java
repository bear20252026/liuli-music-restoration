package c4;

import b4.C;
import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import javax.net.ssl.SSLSocket;
import o3.AbstractC1226a;
import o3.z;
import r3.C1384a;
import s3.C1494j;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;
import u3.AbstractC1540a;
import u3.AbstractC1542c;
import u3.AbstractC1546g;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public int f8962a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f8963b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f8964c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f8965d;

    public q(b4.k kVar, u uVar) {
        C3.l.f(uVar, "lexer");
        this.f8965d = uVar;
        this.f8963b = kVar.f8726c;
        this.f8964c = kVar.f8737n;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(c4.q r11, o3.C1227b r12, s3.InterfaceC1488d r13) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c4.q.a(c4.q, o3.b, s3.d):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, D1.x0] */
    public e4.k b(SSLSocket sSLSocket) {
        e4.k kVar;
        int i5;
        boolean z4;
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        int i6 = this.f8962a;
        List list = (List) this.f8965d;
        int size = list.size();
        while (true) {
            if (i6 >= size) {
                kVar = null;
                break;
            }
            kVar = (e4.k) list.get(i6);
            if (kVar.b(sSLSocket)) {
                this.f8962a = i6 + 1;
                break;
            }
            i6++;
        }
        if (kVar == null) {
            StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb.append(this.f8964c);
            sb.append(", modes=");
            sb.append(list);
            sb.append(", supported protocols=");
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            C3.l.c(enabledProtocols2);
            String arrays = Arrays.toString(enabledProtocols2);
            C3.l.e(arrays, "toString(this)");
            sb.append(arrays);
            throw new UnknownServiceException(sb.toString());
        }
        int i7 = this.f8962a;
        int size2 = list.size();
        while (true) {
            i5 = 0;
            if (i7 >= size2) {
                z4 = false;
                break;
            }
            if (((e4.k) list.get(i7)).b(sSLSocket)) {
                z4 = true;
                break;
            }
            i7++;
        }
        this.f8963b = z4;
        boolean z5 = this.f8964c;
        String[] strArr = kVar.f9401c;
        if (strArr != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            C3.l.e(enabledCipherSuites2, "sslSocket.enabledCipherSuites");
            enabledCipherSuites = f4.b.p(enabledCipherSuites2, strArr, e4.j.f9378c);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        String[] strArr2 = kVar.f9402d;
        if (strArr2 != null) {
            String[] enabledProtocols3 = sSLSocket.getEnabledProtocols();
            C3.l.e(enabledProtocols3, "sslSocket.enabledProtocols");
            enabledProtocols = f4.b.p(enabledProtocols3, strArr2, C1384a.f14106o);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        C3.l.e(supportedCipherSuites, "supportedCipherSuites");
        e4.i iVar = e4.j.f9378c;
        byte[] bArr = f4.b.f9556a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i5 >= length) {
                i5 = -1;
                break;
            }
            if (iVar.compare(supportedCipherSuites[i5], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i5++;
        }
        if (z5 && i5 != -1) {
            C3.l.e(enabledCipherSuites, "cipherSuitesIntersection");
            String str = supportedCipherSuites[i5];
            C3.l.e(str, "supportedCipherSuites[indexOfFallbackScsv]");
            Object[] copyOf = Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            C3.l.e(copyOf, "copyOf(this, newSize)");
            enabledCipherSuites = (String[]) copyOf;
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        ?? obj = new Object();
        obj.f1751b = kVar.f9399a;
        obj.f1750a = strArr;
        obj.f1753d = strArr2;
        obj.f1752c = kVar.f9400b;
        C3.l.e(enabledCipherSuites, "cipherSuitesIntersection");
        obj.c((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        C3.l.e(enabledProtocols, "tlsVersionsIntersection");
        obj.g((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length));
        e4.k a5 = obj.a();
        if (a5.c() != null) {
            sSLSocket.setEnabledProtocols(a5.f9402d);
        }
        if (a5.a() != null) {
            sSLSocket.setEnabledCipherSuites(a5.f9401c);
        }
        return kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [s3.d, java.lang.Object, o3.b] */
    public b4.m c() {
        b4.m xVar;
        Object obj;
        Object c5;
        u uVar = (u) this.f8965d;
        byte u4 = uVar.u();
        if (u4 == 1) {
            return e(true);
        }
        if (u4 == 0) {
            return e(false);
        }
        if (u4 != 6) {
            if (u4 == 8) {
                return d();
            }
            u.q(uVar, "Cannot read Json element because of unexpected ".concat(m.n(u4)), 0, null, 6);
            throw null;
        }
        int i5 = this.f8962a + 1;
        this.f8962a = i5;
        if (i5 == 200) {
            o oVar = new o(this, null);
            z zVar = z.f13166a;
            t3.a aVar = AbstractC1226a.f13134a;
            ?? obj2 = new Object();
            obj2.f13135n = oVar;
            obj2.f13136o = zVar;
            obj2.f13137p = obj2;
            t3.a aVar2 = AbstractC1226a.f13134a;
            obj2.f13138q = aVar2;
            while (true) {
                obj = obj2.f13138q;
                InterfaceC1488d interfaceC1488d = obj2.f13137p;
                if (interfaceC1488d == null) {
                    break;
                }
                if (C3.l.a(aVar2, obj)) {
                    try {
                        B3.f fVar = obj2.f13135n;
                        Object obj3 = obj2.f13136o;
                        if (fVar instanceof AbstractC1540a) {
                            C3.z.d(3, fVar);
                            c5 = fVar.c(obj2, obj3, interfaceC1488d);
                        } else {
                            C3.l.f(fVar, "<this>");
                            InterfaceC1493i context = interfaceC1488d.getContext();
                            Object abstractC1546g = context == C1494j.f14697n ? new AbstractC1546g(interfaceC1488d) : new AbstractC1542c(interfaceC1488d, context);
                            C3.z.d(3, fVar);
                            c5 = fVar.c(obj2, obj3, abstractC1546g);
                        }
                        if (c5 != t3.a.f14864n) {
                            interfaceC1488d.resumeWith(c5);
                        }
                    } catch (Throwable th) {
                        interfaceC1488d.resumeWith(e3.d.J(th));
                    }
                } else {
                    obj2.f13138q = aVar2;
                    interfaceC1488d.resumeWith(obj);
                }
            }
            e3.d.a0(obj);
            xVar = (b4.m) obj;
        } else {
            byte h5 = uVar.h((byte) 6);
            if (uVar.u() == 4) {
                u.q(uVar, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                if (!uVar.b()) {
                    break;
                }
                String l5 = this.f8963b ? uVar.l() : uVar.k();
                uVar.h((byte) 5);
                linkedHashMap.put(l5, c());
                h5 = uVar.g();
                if (h5 != 4) {
                    if (h5 != 7) {
                        u.q(uVar, "Expected end of the object or comma", 0, null, 6);
                        throw null;
                    }
                }
            }
            if (h5 == 6) {
                uVar.h((byte) 7);
            } else if (h5 == 4) {
                if (!this.f8964c) {
                    m.i(uVar, "object");
                    throw null;
                }
                uVar.h((byte) 7);
            }
            xVar = new b4.x(linkedHashMap);
        }
        this.f8962a--;
        return xVar;
    }

    public b4.e d() {
        u uVar = (u) this.f8965d;
        byte g5 = uVar.g();
        if (uVar.u() == 4) {
            u.q(uVar, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (uVar.b()) {
            arrayList.add(c());
            g5 = uVar.g();
            if (g5 != 4) {
                boolean z4 = g5 == 9;
                int i5 = uVar.f8984o;
                if (!z4) {
                    u.q(uVar, "Expected end of the array or comma", i5, null, 4);
                    throw null;
                }
            }
        }
        if (g5 == 8) {
            uVar.h((byte) 9);
        } else if (g5 == 4) {
            if (!this.f8964c) {
                m.i(uVar, "array");
                throw null;
            }
            uVar.h((byte) 9);
        }
        return new b4.e(arrayList);
    }

    public C e(boolean z4) {
        boolean z5 = this.f8963b;
        u uVar = (u) this.f8965d;
        String l5 = (z5 || !z4) ? uVar.l() : uVar.k();
        return (z4 || !C3.l.a(l5, "null")) ? new b4.r(l5, z4) : b4.u.INSTANCE;
    }

    public q(List list) {
        C3.l.f(list, "connectionSpecs");
        this.f8965d = list;
    }
}
