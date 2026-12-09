package g3;

/* loaded from: classes.dex */
public final class g extends e3.g {
    @Override // e3.g
    public final C0756d A(n nVar) {
        C0756d c0756d;
        C0756d c0756d2 = C0756d.f9748d;
        synchronized (nVar) {
            c0756d = nVar.f9773o;
            if (c0756d != c0756d2) {
                nVar.f9773o = c0756d2;
            }
        }
        return c0756d;
    }

    @Override // e3.g
    public final m B(n nVar) {
        m mVar;
        m mVar2 = m.f9765c;
        synchronized (nVar) {
            mVar = nVar.f9774p;
            if (mVar != mVar2) {
                nVar.f9774p = mVar2;
            }
        }
        return mVar;
    }

    @Override // e3.g
    public final void G(m mVar, m mVar2) {
        mVar.f9767b = mVar2;
    }

    @Override // e3.g
    public final void H(m mVar, Thread thread) {
        mVar.f9766a = thread;
    }

    @Override // e3.g
    public final boolean q(n nVar, C0756d c0756d, C0756d c0756d2) {
        synchronized (nVar) {
            try {
                if (nVar.f9773o != c0756d) {
                    return false;
                }
                nVar.f9773o = c0756d2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // e3.g
    public final boolean r(n nVar, Object obj, Object obj2) {
        synchronized (nVar) {
            try {
                if (nVar.f9772n != obj) {
                    return false;
                }
                nVar.f9772n = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // e3.g
    public final boolean s(n nVar, m mVar, m mVar2) {
        synchronized (nVar) {
            try {
                if (nVar.f9774p != mVar) {
                    return false;
                }
                nVar.f9774p = mVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
