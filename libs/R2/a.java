package R2;

import V2.m;
import java.io.File;

/* loaded from: classes.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f6945a;

    public a(boolean z4) {
        this.f6945a = z4;
    }

    @Override // R2.b
    public final String a(Object obj, m mVar) {
        File file = (File) obj;
        if (!this.f6945a) {
            return file.getPath();
        }
        return file.getPath() + ':' + file.lastModified();
    }
}
