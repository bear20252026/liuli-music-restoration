package e;

import g.C0722j;
import o3.z;

/* renamed from: e.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0648a {

    /* renamed from: a, reason: collision with root package name */
    public e3.d f9176a;

    public final void a(C0722j c0722j) {
        z zVar;
        e3.d dVar = this.f9176a;
        if (dVar != null) {
            dVar.R(c0722j);
            zVar = z.f13166a;
        } else {
            zVar = null;
        }
        if (zVar == null) {
            throw new IllegalStateException("Launcher has not been initialized".toString());
        }
    }
}
