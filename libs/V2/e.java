package V2;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class e extends j {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f7386a;

    /* renamed from: b, reason: collision with root package name */
    public final i f7387b;

    /* renamed from: c, reason: collision with root package name */
    public final Throwable f7388c;

    public e(Drawable drawable, i iVar, Throwable th) {
        this.f7386a = drawable;
        this.f7387b = iVar;
        this.f7388c = th;
    }

    @Override // V2.j
    public final Drawable a() {
        return this.f7386a;
    }

    @Override // V2.j
    public final i b() {
        return this.f7387b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (C3.l.a(this.f7386a, eVar.f7386a)) {
                if (C3.l.a(this.f7387b, eVar.f7387b) && C3.l.a(this.f7388c, eVar.f7388c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Drawable drawable = this.f7386a;
        return this.f7388c.hashCode() + ((this.f7387b.hashCode() + ((drawable != null ? drawable.hashCode() : 0) * 31)) * 31);
    }
}
