package P2;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.nio.ByteBuffer;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class a implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6415a;

    public /* synthetic */ a(int i5) {
        this.f6415a = i5;
    }

    @Override // P2.f
    public final g a(Object obj, V2.m mVar) {
        switch (this.f6415a) {
            case 0:
                Uri uri = (Uri) obj;
                if (Z2.e.d(uri)) {
                    return new b(uri, mVar, 0);
                }
                return null;
            case 1:
                return new c((Bitmap) obj, mVar, 0);
            case 2:
                return new c((ByteBuffer) obj, mVar, 1);
            case 3:
                Uri uri2 = (Uri) obj;
                if (C3.l.a(uri2.getScheme(), "content")) {
                    return new b(uri2, mVar, 1);
                }
                return null;
            case 4:
                return new c((Drawable) obj, mVar, 2);
            case AbstractC1557c.f15657f /* 5 */:
                return new h((File) obj);
            default:
                Uri uri3 = (Uri) obj;
                if (C3.l.a(uri3.getScheme(), "android.resource")) {
                    return new b(uri3, mVar, 2);
                }
                return null;
        }
    }
}
