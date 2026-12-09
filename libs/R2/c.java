package R2;

import C3.l;
import V2.m;
import Z2.e;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;

/* loaded from: classes.dex */
public final class c implements b {
    @Override // R2.b
    public final String a(Object obj, m mVar) {
        Uri uri = (Uri) obj;
        if (!l.a(uri.getScheme(), "android.resource")) {
            return uri.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(uri);
        sb.append('-');
        Configuration configuration = mVar.f7468a.getResources().getConfiguration();
        Bitmap.Config[] configArr = e.f8010a;
        sb.append(configuration.uiMode & 48);
        return sb.toString();
    }
}
