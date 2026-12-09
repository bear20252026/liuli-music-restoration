package i4;

import B1.n;
import e4.D;
import e4.t;
import e4.u;
import e4.x;
import java.io.IOException;

/* loaded from: classes.dex */
public final class a implements u {

    /* renamed from: a, reason: collision with root package name */
    public static final a f10145a = new Object();

    @Override // e4.u
    public final D intercept(t tVar) {
        j4.f fVar = (j4.f) tVar;
        h hVar = fVar.f10528a;
        hVar.getClass();
        synchronized (hVar) {
            try {
                if (!hVar.f10173B) {
                    throw new IllegalStateException("released".toString());
                }
                if (!(!hVar.f10172A)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (!(!hVar.f10189z)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        d dVar = hVar.f10185v;
        C3.l.c(dVar);
        x xVar = hVar.f10177n;
        C3.l.f(xVar, "client");
        try {
            n nVar = new n(hVar, dVar, dVar.a(fVar.f10533f, fVar.f10534g, fVar.f10535h, xVar.f9486s, !C3.l.a(fVar.f10532e.f9295b, "GET")).j(xVar, fVar));
            hVar.f10188y = nVar;
            hVar.f10175D = nVar;
            synchronized (hVar) {
                hVar.f10189z = true;
                hVar.f10172A = true;
            }
            if (hVar.f10174C) {
                throw new IOException("Canceled");
            }
            return j4.f.a(fVar, 0, nVar, null, 61).b(fVar.f10532e);
        } catch (l e5) {
            dVar.c(e5.f10213o);
            throw e5;
        } catch (IOException e6) {
            dVar.c(e6);
            throw new l(e6);
        }
    }
}
