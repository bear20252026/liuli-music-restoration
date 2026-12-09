package z0;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* loaded from: classes.dex */
public final class f1 extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P3.k f17529a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(P3.g gVar, Handler handler) {
        super(handler);
        this.f17529a = gVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z4, Uri uri) {
        this.f17529a.p(o3.z.f13166a);
    }
}
