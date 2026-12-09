package Z2;

import N3.G;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final V2.c f8009a;

    static {
        U3.e eVar = G.f6020a;
        O3.e eVar2 = S3.m.f7169a.f6357s;
        U3.d dVar = U3.d.f7299p;
        Y2.c cVar = Y2.e.f7859a;
        W2.d dVar2 = W2.d.f7666p;
        Bitmap.Config config = e.f8011b;
        V2.b bVar = V2.b.f7351p;
        f8009a = new V2.c(eVar2, dVar, dVar, dVar, cVar, dVar2, config, true, false, null, null, null, bVar, bVar, bVar);
    }

    public static final boolean a(V2.i iVar) {
        int ordinal = iVar.f7449i.ordinal();
        if (ordinal == 0) {
            return false;
        }
        if (ordinal != 1) {
            if (ordinal != 2) {
                throw new RuntimeException();
            }
            if (iVar.f7439L.f7372b != null || !(iVar.f7431B instanceof W2.c)) {
                return false;
            }
        }
        return true;
    }

    public static final Drawable b(V2.i iVar, Drawable drawable, Integer num, Drawable drawable2) {
        if (drawable != null) {
            return drawable;
        }
        if (num == null) {
            return drawable2;
        }
        if (num.intValue() == 0) {
            return null;
        }
        return android.support.v4.media.session.b.t(iVar.f7441a, num.intValue());
    }
}
