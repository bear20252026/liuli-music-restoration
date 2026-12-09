package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public final class h extends h4.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11426e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f11427f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f11428g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(String str, p pVar, Object obj, int i5) {
        super(str, true);
        this.f11426e = i5;
        this.f11427f = pVar;
        this.f11428g = obj;
    }

    @Override // h4.a
    public final long a() {
        switch (this.f11426e) {
            case 0:
                p pVar = this.f11427f;
                pVar.f11466o.a(pVar, (B) ((C3.w) this.f11428g).f1301n);
                return -1L;
            default:
                try {
                    this.f11427f.f11466o.b((x) this.f11428g);
                } catch (IOException e5) {
                    m4.n nVar = m4.n.f12702a;
                    m4.n nVar2 = m4.n.f12702a;
                    String str = "Http2Connection.Listener failure for " + this.f11427f.f11468q;
                    nVar2.getClass();
                    m4.n.i(4, str, e5);
                    try {
                        ((x) this.f11428g).c(2, e5);
                    } catch (IOException unused) {
                    }
                }
                return -1L;
        }
    }
}
