package F1;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* renamed from: F1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0155i extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final ContentResolver f2429a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f2430b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0157k f2431c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0155i(C0157k c0157k, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.f2431c = c0157k;
        this.f2429a = contentResolver;
        this.f2430b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z4) {
        C0157k c0157k = this.f2431c;
        c0157k.a(C0152f.c(c0157k.f2434a, c0157k.f2442i, c0157k.f2441h));
    }
}
