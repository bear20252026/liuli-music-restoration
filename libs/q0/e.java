package q0;

import Z.n;
import android.view.KeyEvent;

/* loaded from: classes.dex */
public final class e extends n implements d {

    /* renamed from: A, reason: collision with root package name */
    public B3.c f13956A;

    /* renamed from: B, reason: collision with root package name */
    public B3.c f13957B;

    @Override // q0.d
    public final boolean X(KeyEvent keyEvent) {
        B3.c cVar = this.f13956A;
        if (cVar != null) {
            return ((Boolean) cVar.invoke(new b(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // q0.d
    public final boolean o(KeyEvent keyEvent) {
        B3.c cVar = this.f13957B;
        if (cVar != null) {
            return ((Boolean) cVar.invoke(new b(keyEvent))).booleanValue();
        }
        return false;
    }
}
