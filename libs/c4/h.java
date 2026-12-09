package c4;

import I1.A;
import b4.AbstractC0551c;

/* loaded from: classes.dex */
public final class h extends e {

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0551c f8943c;

    /* renamed from: d, reason: collision with root package name */
    public int f8944d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(A a5, AbstractC0551c abstractC0551c) {
        super(a5);
        C3.l.f(abstractC0551c, "json");
        this.f8943c = abstractC0551c;
    }

    @Override // c4.e
    public final void e() {
        this.f8939a = true;
        this.f8944d++;
    }

    @Override // c4.e
    public final void f() {
        this.f8939a = false;
        l("\n");
        int i5 = this.f8944d;
        for (int i6 = 0; i6 < i5; i6++) {
            l(this.f8943c.f8697a.f8730g);
        }
    }

    @Override // c4.e
    public final void g() {
        if (this.f8939a) {
            this.f8939a = false;
        } else {
            f();
        }
    }

    @Override // c4.e
    public final void o() {
        i(' ');
    }

    @Override // c4.e
    public final void p() {
        this.f8944d--;
    }
}
