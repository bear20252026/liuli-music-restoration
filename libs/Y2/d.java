package Y2;

import L2.s;
import V2.j;
import V2.p;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class d implements f {

    /* renamed from: a, reason: collision with root package name */
    public final s f7857a;

    /* renamed from: b, reason: collision with root package name */
    public final j f7858b;

    public d(s sVar, j jVar) {
        this.f7857a = sVar;
        this.f7858b = jVar;
    }

    @Override // Y2.f
    public final void a() {
        j jVar = this.f7858b;
        boolean z4 = jVar instanceof p;
        s sVar = this.f7857a;
        if (z4) {
            Drawable drawable = ((p) jVar).f7486a;
            sVar.getClass();
        } else {
            if (!(jVar instanceof V2.e)) {
                throw new RuntimeException();
            }
            Drawable drawable2 = ((V2.e) jVar).f7386a;
            sVar.getClass();
        }
    }
}
