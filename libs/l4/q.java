package l4;

import G.C0182k;
import e4.D;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import p3.AbstractC1304l;
import r4.F;
import r4.H;

/* loaded from: classes.dex */
public final class q implements j4.d {

    /* renamed from: g, reason: collision with root package name */
    public static final List f11478g = f4.b.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: h, reason: collision with root package name */
    public static final List f11479h = f4.b.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: a, reason: collision with root package name */
    public final i4.j f11480a;

    /* renamed from: b, reason: collision with root package name */
    public final j4.f f11481b;

    /* renamed from: c, reason: collision with root package name */
    public final p f11482c;

    /* renamed from: d, reason: collision with root package name */
    public volatile x f11483d;

    /* renamed from: e, reason: collision with root package name */
    public final e4.y f11484e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f11485f;

    public q(e4.x xVar, i4.j jVar, j4.f fVar, p pVar) {
        C3.l.f(xVar, "client");
        C3.l.f(jVar, "connection");
        C3.l.f(pVar, "http2Connection");
        this.f11480a = jVar;
        this.f11481b = fVar;
        this.f11482c = pVar;
        e4.y yVar = e4.y.H2_PRIOR_KNOWLEDGE;
        this.f11484e = xVar.f9475E.contains(yVar) ? yVar : e4.y.HTTP_2;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0114 A[Catch: all -> 0x00dc, TRY_LEAVE, TryCatch #2 {all -> 0x00dc, blocks: (B:33:0x00cf, B:35:0x00d6, B:36:0x00df, B:38:0x00e3, B:40:0x00fa, B:42:0x0102, B:46:0x010e, B:48:0x0114, B:80:0x01a6, B:81:0x01ab), top: B:32:0x00cf, outer: #0 }] */
    @Override // j4.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(e4.A r19) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l4.q.a(e4.A):void");
    }

    @Override // j4.d
    public final long b(D d5) {
        if (j4.e.a(d5)) {
            return f4.b.k(d5);
        }
        return 0L;
    }

    @Override // j4.d
    public final void c() {
        x xVar = this.f11483d;
        C3.l.c(xVar);
        xVar.f().close();
    }

    @Override // j4.d
    public final void cancel() {
        this.f11485f = true;
        x xVar = this.f11483d;
        if (xVar != null) {
            xVar.e(9);
        }
    }

    @Override // j4.d
    public final void d() {
        this.f11482c.flush();
    }

    @Override // j4.d
    public final H e(D d5) {
        x xVar = this.f11483d;
        C3.l.c(xVar);
        return xVar.f11516i;
    }

    @Override // j4.d
    public final e4.C f(boolean z4) {
        e4.q qVar;
        x xVar = this.f11483d;
        if (xVar == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (xVar) {
            xVar.f11518k.h();
            while (xVar.f11514g.isEmpty() && xVar.f11520m == 0) {
                try {
                    xVar.k();
                } catch (Throwable th) {
                    xVar.f11518k.l();
                    throw th;
                }
            }
            xVar.f11518k.l();
            if (!(!xVar.f11514g.isEmpty())) {
                IOException iOException = xVar.f11521n;
                if (iOException != null) {
                    throw iOException;
                }
                int i5 = xVar.f11520m;
                B1.s.n(i5);
                throw new C(i5);
            }
            Object removeFirst = xVar.f11514g.removeFirst();
            C3.l.e(removeFirst, "headersQueue.removeFirst()");
            qVar = (e4.q) removeFirst;
        }
        e4.y yVar = this.f11484e;
        C3.l.f(yVar, "protocol");
        ArrayList arrayList = new ArrayList(20);
        int size = qVar.size();
        C0182k c0182k = null;
        for (int i6 = 0; i6 < size; i6++) {
            String d5 = qVar.d(i6);
            String g5 = qVar.g(i6);
            if (C3.l.a(d5, ":status")) {
                c0182k = e3.f.x("HTTP/1.1 " + g5);
            } else if (!f11479h.contains(d5)) {
                C3.l.f(d5, "name");
                C3.l.f(g5, "value");
                arrayList.add(d5);
                arrayList.add(K3.o.N0(g5).toString());
            }
        }
        if (c0182k == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        e4.C c5 = new e4.C();
        c5.f9305b = yVar;
        c5.f9306c = c0182k.f2630o;
        c5.f9307d = (String) c0182k.f2632q;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        L1.c cVar = new L1.c(2);
        ArrayList arrayList2 = cVar.f4874n;
        C3.l.f(arrayList2, "<this>");
        C3.l.f(strArr, "elements");
        arrayList2.addAll(AbstractC1304l.C(strArr));
        c5.f9309f = cVar;
        if (z4 && c5.f9306c == 100) {
            return null;
        }
        return c5;
    }

    @Override // j4.d
    public final F g(e4.A a5, long j5) {
        C3.l.f(a5, "request");
        x xVar = this.f11483d;
        C3.l.c(xVar);
        return xVar.f();
    }

    @Override // j4.d
    public final i4.j h() {
        return this.f11480a;
    }
}
