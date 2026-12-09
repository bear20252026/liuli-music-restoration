package A2;

import android.media.session.MediaSessionManager;

/* renamed from: A2.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0031u extends C0029s {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C f309g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0031u(C c5) {
        super(c5);
        this.f309g = c5;
    }

    @Override // A2.AbstractC0027p
    public final k0 a() {
        MediaSessionManager.RemoteUserInfo currentBrowserInfo;
        C c5 = this.f309g;
        C0026o c0026o = c5.f144s;
        if (c0026o == null) {
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
        if (c0026o != c5.f141p) {
            return c0026o.f264d;
        }
        r rVar = this.f269b;
        rVar.getClass();
        currentBrowserInfo = rVar.getCurrentBrowserInfo();
        return new k0(currentBrowserInfo);
    }
}
