package X0;

/* loaded from: classes.dex */
public final class e extends J2.a {
    @Override // J2.a
    public final boolean F(g gVar, c cVar, c cVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f7826o != cVar) {
                    return false;
                }
                gVar.f7826o = cVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // J2.a
    public final boolean G(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f7825n != obj) {
                    return false;
                }
                gVar.f7825n = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // J2.a
    public final boolean H(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f7827p != fVar) {
                    return false;
                }
                gVar.f7827p = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // J2.a
    public final void q0(f fVar, f fVar2) {
        fVar.f7820b = fVar2;
    }

    @Override // J2.a
    public final void r0(f fVar, Thread thread) {
        fVar.f7819a = thread;
    }
}
