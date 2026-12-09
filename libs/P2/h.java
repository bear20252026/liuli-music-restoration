package P2;

import K3.o;
import android.webkit.MimeTypeMap;
import d.F;
import java.io.File;
import r4.n;
import r4.y;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class h implements g {

    /* renamed from: a, reason: collision with root package name */
    public final File f6425a;

    public h(File file) {
        this.f6425a = file;
    }

    @Override // P2.g
    public final Object a(InterfaceC1488d interfaceC1488d) {
        String str = y.f14190o;
        File file = this.f6425a;
        M2.m mVar = new M2.m(F.w(file), n.f14170a, null, null);
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String name = file.getName();
        C3.l.e(name, "getName(...)");
        return new m(mVar, singleton.getMimeTypeFromExtension(o.I0(name, '.', "")), M2.f.f5431p);
    }
}
