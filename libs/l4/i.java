package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public final class i extends h4.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11429e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f11430f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f11431g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f11432h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(String str, p pVar, int i5, int i6, int i7) {
        super(str, true);
        this.f11429e = i7;
        this.f11430f = pVar;
        this.f11431g = i5;
        this.f11432h = i6;
    }

    @Override // h4.a
    public final long a() {
        switch (this.f11429e) {
            case 0:
                int i5 = this.f11431g;
                int i6 = this.f11432h;
                p pVar = this.f11430f;
                pVar.getClass();
                try {
                    pVar.f11462L.i(i5, i6, true);
                    return -1L;
                } catch (IOException e5) {
                    pVar.b(2, 2, e5);
                    return -1L;
                }
            case 1:
                A a5 = this.f11430f.f11476y;
                int i7 = this.f11432h;
                a5.getClass();
                B1.s.o(i7, "errorCode");
                synchronized (this.f11430f) {
                    this.f11430f.f11464N.remove(Integer.valueOf(this.f11431g));
                }
                return -1L;
            default:
                p pVar2 = this.f11430f;
                try {
                    int i8 = this.f11431g;
                    int i9 = this.f11432h;
                    pVar2.getClass();
                    B1.s.o(i9, "statusCode");
                    pVar2.f11462L.j(i8, i9);
                    return -1L;
                } catch (IOException e6) {
                    pVar2.b(2, 2, e6);
                    return -1L;
                }
        }
    }
}
