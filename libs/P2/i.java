package P2;

import android.net.Uri;
import o3.o;

/* loaded from: classes.dex */
public final class i implements f {

    /* renamed from: a, reason: collision with root package name */
    public final o3.g f6426a;

    /* renamed from: b, reason: collision with root package name */
    public final o3.g f6427b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f6428c;

    public i(o3.g gVar, o oVar, boolean z4) {
        this.f6426a = gVar;
        this.f6427b = oVar;
        this.f6428c = z4;
    }

    @Override // P2.f
    public final g a(Object obj, V2.m mVar) {
        Uri uri = (Uri) obj;
        if (C3.l.a(uri.getScheme(), "http") || C3.l.a(uri.getScheme(), "https")) {
            return new l(uri.toString(), mVar, this.f6426a, this.f6427b, this.f6428c);
        }
        return null;
    }
}
