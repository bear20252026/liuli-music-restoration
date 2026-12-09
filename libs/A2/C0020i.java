package A2;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Messenger;
import android.os.Process;
import m.C0993G;
import m.C1000e;

/* renamed from: A2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0020i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f225a;

    /* renamed from: b, reason: collision with root package name */
    public final MediaBrowser f226b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f227c;

    /* renamed from: d, reason: collision with root package name */
    public final HandlerC0018g f228d = new HandlerC0018g(this);

    /* renamed from: e, reason: collision with root package name */
    public final C1000e f229e = new C0993G(0);

    /* renamed from: f, reason: collision with root package name */
    public E.v f230f;

    /* renamed from: g, reason: collision with root package name */
    public Messenger f231g;

    /* renamed from: h, reason: collision with root package name */
    public d0 f232h;

    /* JADX WARN: Type inference failed for: r0v1, types: [m.e, m.G] */
    public C0020i(Context context, ComponentName componentName, B2.C c5) {
        this.f225a = context;
        Bundle bundle = new Bundle();
        this.f227c = bundle;
        bundle.putInt("extra_client_version", 1);
        bundle.putInt("extra_calling_pid", Process.myPid());
        c5.f451p = this;
        C0019h c0019h = (C0019h) c5.f450o;
        c0019h.getClass();
        this.f226b = new MediaBrowser(context, componentName, c0019h, bundle);
    }
}
