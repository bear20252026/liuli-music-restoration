package h1;

import android.os.Build;
import android.view.View;
import c1.C0563c;
import java.util.Objects;

/* loaded from: classes.dex */
public class Q {

    /* renamed from: b, reason: collision with root package name */
    public static final U f9910b;

    /* renamed from: a, reason: collision with root package name */
    public final U f9911a;

    static {
        int i5 = Build.VERSION.SDK_INT;
        f9910b = (i5 >= 30 ? new I() : i5 >= 29 ? new C0784H() : new C0783G()).b().f9913a.a().f9913a.b().f9913a.c();
    }

    public Q(U u4) {
        this.f9911a = u4;
    }

    public U a() {
        return this.f9911a;
    }

    public U b() {
        return this.f9911a;
    }

    public U c() {
        return this.f9911a;
    }

    public void d(View view) {
    }

    public C0789e e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q5 = (Q) obj;
        return n() == q5.n() && m() == q5.m() && Objects.equals(k(), q5.k()) && Objects.equals(i(), q5.i()) && Objects.equals(e(), q5.e());
    }

    public C0563c f(int i5) {
        return C0563c.f8766e;
    }

    public C0563c g(int i5) {
        if ((i5 & 8) == 0) {
            return C0563c.f8766e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public C0563c h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(n()), Boolean.valueOf(m()), k(), i(), e());
    }

    public C0563c i() {
        return C0563c.f8766e;
    }

    public C0563c j() {
        return k();
    }

    public C0563c k() {
        return C0563c.f8766e;
    }

    public C0563c l() {
        return k();
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public boolean o(int i5) {
        return true;
    }

    public void p(C0563c[] c0563cArr) {
    }

    public void q(U u4) {
    }

    public void r(C0563c c0563c) {
    }
}
