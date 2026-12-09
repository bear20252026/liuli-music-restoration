package K2;

import C3.l;
import android.content.Context;
import com.liuli.music.App;
import d.F;
import i3.ServiceLocator;
import java.io.File;
import o3.C1231f;
import p3.AbstractC1291E;
import r4.y;
import z3.h;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4625a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static l f4626b;

    public static final l a(Context context) {
        l lVar = f4626b;
        if (lVar == null) {
            synchronized (f4625a) {
                try {
                    lVar = f4626b;
                    if (lVar == null) {
                        Object applicationContext = context.getApplicationContext();
                        f fVar = applicationContext instanceof f ? (f) applicationContext : null;
                        if (fVar != null) {
                            final App app = (App) fVar;
                            B0.b bVar = new B0.b(app);
                            bVar.f344e = new C1231f(ServiceLocator.e().getClient());
                            final int i5 = 0;
                            bVar.f342c = AbstractC1291E.u(new B3.a() { // from class: i3.a
                                @Override // B3.a
                                public final Object a() {
                                    App app2 = app;
                                    switch (i5) {
                                        case 0:
                                            int i6 = App.f9004n;
                                            T2.a aVar = new T2.a(app2);
                                            aVar.f7218b = 0.2d;
                                            return aVar.a();
                                        default:
                                            int i7 = App.f9004n;
                                            N2.a aVar2 = new N2.a();
                                            File cacheDir = app2.getCacheDir();
                                            l.e(cacheDir, "getCacheDir(...)");
                                            File E4 = h.E(cacheDir);
                                            String str = y.f14190o;
                                            aVar2.f5972a = F.w(E4);
                                            aVar2.f5974c = 0.0d;
                                            aVar2.f5977f = 209715200L;
                                            return aVar2.a();
                                    }
                                }
                            });
                            final int i6 = 1;
                            bVar.f343d = AbstractC1291E.u(new B3.a() { // from class: i3.a
                                @Override // B3.a
                                public final Object a() {
                                    App app2 = app;
                                    switch (i6) {
                                        case 0:
                                            int i62 = App.f9004n;
                                            T2.a aVar = new T2.a(app2);
                                            aVar.f7218b = 0.2d;
                                            return aVar.a();
                                        default:
                                            int i7 = App.f9004n;
                                            N2.a aVar2 = new N2.a();
                                            File cacheDir = app2.getCacheDir();
                                            l.e(cacheDir, "getCacheDir(...)");
                                            File E4 = h.E(cacheDir);
                                            String str = y.f14190o;
                                            aVar2.f5972a = F.w(E4);
                                            aVar2.f5974c = 0.0d;
                                            aVar2.f5977f = 209715200L;
                                            return aVar2.a();
                                    }
                                }
                            });
                            Z2.i iVar = (Z2.i) bVar.f345f;
                            bVar.f345f = new Z2.i(iVar.f8021a, iVar.f8022b, false, iVar.f8024d, iVar.f8025e);
                            Y2.a aVar = new Y2.a(220);
                            V2.c cVar = (V2.c) bVar.f341b;
                            bVar.f341b = new V2.c(cVar.f7356a, cVar.f7357b, cVar.f7358c, cVar.f7359d, aVar, cVar.f7361f, cVar.f7362g, cVar.f7363h, cVar.f7364i, cVar.f7365j, cVar.f7366k, cVar.f7367l, cVar.f7368m, cVar.f7369n, cVar.f7370o);
                            lVar = bVar.f();
                        } else {
                            lVar = new B0.b(context).f();
                        }
                        f4626b = lVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return lVar;
    }
}
