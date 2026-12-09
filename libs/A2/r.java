package A2;

import android.content.Context;
import android.os.Bundle;
import android.os.Messenger;
import android.service.media.MediaBrowserService;

/* loaded from: classes.dex */
public final class r extends MediaBrowserService {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ AbstractC0027p f289n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ AbstractC0028q f290o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0029s f291p;

    public r(C0029s c0029s, Context context) {
        this.f291p = c0029s;
        this.f290o = c0029s;
        this.f289n = c0029s;
        attachBaseContext(context);
    }

    @Override // android.service.media.MediaBrowserService
    public final MediaBrowserService.BrowserRoot onGetRoot(String str, int i5, Bundle bundle) {
        Bundle bundle2;
        E.v vVar;
        e0.a(bundle);
        Bundle bundle3 = bundle == null ? null : new Bundle(bundle);
        AbstractC0027p abstractC0027p = this.f289n;
        C c5 = abstractC0027p.f271d;
        int i6 = -1;
        if (bundle3 == null || bundle3.getInt("extra_client_version", 0) == 0) {
            bundle2 = null;
        } else {
            bundle3.remove("extra_client_version");
            abstractC0027p.f270c = new Messenger(c5.f145t);
            bundle2 = new Bundle();
            bundle2.putInt("extra_service_version", 2);
            bundle2.putBinder("extra_messenger", abstractC0027p.f270c.getBinder());
            d0 d0Var = c5.f146u;
            if (d0Var != null) {
                InterfaceC0017f a5 = d0Var.a();
                bundle2.putBinder("extra_session_binder", a5 == null ? null : a5.asBinder());
            } else {
                abstractC0027p.f268a.add(bundle2);
            }
            i6 = bundle3.getInt("extra_calling_pid", -1);
            bundle3.remove("extra_calling_pid");
        }
        C0026o c0026o = new C0026o(abstractC0027p.f271d, str, i6, i5, null);
        c5.f144s = c0026o;
        E.v a6 = c5.a(bundle3);
        c5.f144s = null;
        if (a6 == null) {
            vVar = null;
        } else {
            if (abstractC0027p.f270c != null) {
                c5.f142q.add(c0026o);
            }
            Bundle bundle4 = (Bundle) a6.f1835p;
            if (bundle2 == null) {
                bundle2 = bundle4;
            } else if (bundle4 != null) {
                bundle2.putAll(bundle4);
            }
            vVar = new E.v(bundle2);
        }
        if (vVar == null) {
            return null;
        }
        return new MediaBrowserService.BrowserRoot((String) vVar.f1834o, (Bundle) vVar.f1835p);
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadChildren(String str, MediaBrowserService.Result result) {
        C0032v c0032v = new C0032v(result);
        AbstractC0027p abstractC0027p = this.f289n;
        abstractC0027p.getClass();
        C c5 = abstractC0027p.f271d;
        c5.f144s = c5.f141p;
        c0032v.E(null);
        c5.f144s = null;
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadItem(String str, MediaBrowserService.Result result) {
        C0032v c0032v = new C0032v(result);
        C c5 = this.f290o.f283e;
        c5.f144s = c5.f141p;
        c0032v.E(null);
        c5.f144s = null;
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadChildren(String str, MediaBrowserService.Result result, Bundle bundle) {
        e0.a(bundle);
        C0029s c0029s = this.f291p;
        C c5 = c0029s.f304f;
        C0026o c0026o = c5.f141p;
        C0032v c0032v = new C0032v(result);
        c5.f144s = c0026o;
        c0032v.E(null);
        c5.f144s = null;
        c0029s.f304f.f144s = null;
    }
}
