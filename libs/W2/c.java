package W2;

import C3.l;
import android.content.Context;
import android.util.DisplayMetrics;

/* loaded from: classes.dex */
public final class c implements h {

    /* renamed from: b, reason: collision with root package name */
    public final Context f7663b;

    public c(Context context) {
        this.f7663b = context;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            if (l.a(this.f7663b, ((c) obj).f7663b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7663b.hashCode();
    }

    @Override // W2.h
    public final Object j(K2.i iVar) {
        DisplayMetrics displayMetrics = this.f7663b.getResources().getDisplayMetrics();
        a aVar = new a(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new g(aVar, aVar);
    }
}
