package J;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import g0.AbstractC0727d;
import i0.InterfaceC0811d;
import java.util.LinkedHashMap;
import y0.AbstractC1753f;

/* renamed from: J.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0217b extends x implements s {

    /* renamed from: K, reason: collision with root package name */
    public r f3273K;

    /* renamed from: L, reason: collision with root package name */
    public t f3274L;

    @Override // Z.n
    public final void I0() {
        r rVar = this.f3273K;
        if (rVar != null) {
            p0();
            E.v vVar = rVar.f3323q;
            t tVar = (t) ((LinkedHashMap) vVar.f1834o).get(this);
            if (tVar != null) {
                tVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) vVar.f1834o;
                t tVar2 = (t) linkedHashMap.get(this);
                if (tVar2 != null) {
                }
                linkedHashMap.remove(this);
                rVar.f3322p.add(tVar);
            }
        }
    }

    @Override // J.x
    public final void P0(u.n nVar, long j5, float f5) {
        r rVar = this.f3273K;
        if (rVar == null) {
            rVar = B.a(B.b((View) AbstractC1753f.i(this, AndroidCompositionLocals_androidKt.f8494f)));
            this.f3273K = rVar;
            C3.l.c(rVar);
        }
        t a5 = rVar.a(this);
        a5.b(nVar, this.f3339B, j5, E3.a.g0(f5), this.f3341D.a(), ((h) this.f3342E.a()).f3291d, new A.b(12, this));
        this.f3274L = a5;
        AbstractC1753f.m(this);
    }

    @Override // J.x
    public final void Q0(InterfaceC0811d interfaceC0811d) {
        g0.r I = interfaceC0811d.H().I();
        t tVar = this.f3274L;
        if (tVar != null) {
            tVar.e(this.H, this.f3341D.a(), ((h) this.f3342E.a()).f3291d);
            tVar.draw(AbstractC0727d.a(I));
        }
    }

    @Override // J.x
    public final void S0(u.n nVar) {
        t tVar = this.f3274L;
        if (tVar != null) {
            tVar.d();
        }
    }

    @Override // J.s
    public final void p0() {
        this.f3274L = null;
        AbstractC1753f.m(this);
    }
}
