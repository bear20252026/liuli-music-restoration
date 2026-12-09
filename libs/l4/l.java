package l4;

import java.io.IOException;
import r4.C1392h;

/* loaded from: classes.dex */
public final class l extends h4.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f11439e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11440f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1392h f11441g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f11442h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, p pVar, int i5, C1392h c1392h, int i6, boolean z4) {
        super(str, true);
        this.f11439e = pVar;
        this.f11440f = i5;
        this.f11441g = c1392h;
        this.f11442h = i6;
    }

    @Override // h4.a
    public final long a() {
        try {
            A a5 = this.f11439e.f11476y;
            C1392h c1392h = this.f11441g;
            int i5 = this.f11442h;
            a5.getClass();
            C3.l.f(c1392h, "source");
            c1392h.l(i5);
            this.f11439e.f11462L.j(this.f11440f, 9);
            synchronized (this.f11439e) {
                this.f11439e.f11464N.remove(Integer.valueOf(this.f11440f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
