package A2;

import android.media.session.MediaSessionManager;

/* loaded from: classes.dex */
public class Y extends X {
    @Override // A2.X
    public final k0 d() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo;
        currentControllerInfo = this.f188a.getCurrentControllerInfo();
        return new k0(currentControllerInfo);
    }

    @Override // A2.X
    public final void g(k0 k0Var) {
    }
}
