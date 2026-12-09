package h4;

import C3.l;
import i4.j;
import i4.k;
import java.io.IOException;
import java.net.Socket;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import l4.p;

/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9951e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f9952f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, Object obj, int i5) {
        super(str, true);
        this.f9951e = i5;
        this.f9952f = obj;
    }

    @Override // h4.a
    public final long a() {
        switch (this.f9951e) {
            case 0:
                ((B3.a) this.f9952f).a();
                return -1L;
            case 1:
                k kVar = (k) this.f9952f;
                long nanoTime = System.nanoTime();
                Iterator it = ((ConcurrentLinkedQueue) kVar.f10211e).iterator();
                int i5 = 0;
                long j5 = Long.MIN_VALUE;
                j jVar = null;
                int i6 = 0;
                while (it.hasNext()) {
                    j jVar2 = (j) it.next();
                    l.e(jVar2, "connection");
                    synchronized (jVar2) {
                        if (kVar.b(jVar2, nanoTime) > 0) {
                            i6++;
                        } else {
                            i5++;
                            long j6 = nanoTime - jVar2.f10206q;
                            if (j6 > j5) {
                                jVar = jVar2;
                                j5 = j6;
                            }
                        }
                    }
                }
                long j7 = kVar.f10207a;
                if (j5 < j7 && i5 <= kVar.f10208b) {
                    if (i5 > 0) {
                        return j7 - j5;
                    }
                    if (i6 > 0) {
                        return j7;
                    }
                    return -1L;
                }
                l.c(jVar);
                synchronized (jVar) {
                    if (!jVar.f10205p.isEmpty()) {
                        return 0L;
                    }
                    if (jVar.f10206q + j5 != nanoTime) {
                        return 0L;
                    }
                    jVar.f10199j = true;
                    ((ConcurrentLinkedQueue) kVar.f10211e).remove(jVar);
                    Socket socket = jVar.f10193d;
                    l.c(socket);
                    f4.b.e(socket);
                    if (!((ConcurrentLinkedQueue) kVar.f10211e).isEmpty()) {
                        return 0L;
                    }
                    ((c) kVar.f10209c).a();
                    return 0L;
                }
            default:
                p pVar = (p) this.f9952f;
                pVar.getClass();
                try {
                    pVar.f11462L.i(2, 0, false);
                    return -1L;
                } catch (IOException e5) {
                    pVar.b(2, 2, e5);
                    return -1L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(k kVar, String str) {
        super(str, true);
        this.f9951e = 1;
        this.f9952f = kVar;
    }
}
