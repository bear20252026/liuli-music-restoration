package Z2;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class j implements h {

    /* renamed from: a, reason: collision with root package name */
    public static final j f8026a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static N2.j f8027b;

    @Override // Z2.h
    public boolean a() {
        boolean z4;
        synchronized (g.f8016a) {
            try {
                int i5 = g.f8018c;
                g.f8018c = i5 + 1;
                if (i5 >= 30 || SystemClock.uptimeMillis() > g.f8019d + 30000) {
                    g.f8018c = 0;
                    g.f8019d = SystemClock.uptimeMillis();
                    String[] list = g.f8017b.list();
                    if (list == null) {
                        list = new String[0];
                    }
                    g.f8020e = list.length < 800;
                }
                z4 = g.f8020e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    @Override // Z2.h
    public boolean b(W2.g gVar) {
        m4.l lVar = gVar.f7673a;
        if ((lVar instanceof W2.a ? ((W2.a) lVar).f7661m : Integer.MAX_VALUE) > 100) {
            m4.l lVar2 = gVar.f7674b;
            if ((lVar2 instanceof W2.a ? ((W2.a) lVar2).f7661m : Integer.MAX_VALUE) > 100) {
                return true;
            }
        }
        return false;
    }
}
