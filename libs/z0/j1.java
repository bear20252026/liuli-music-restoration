package z0;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.liuli.music.R;
import java.util.Set;

/* loaded from: classes.dex */
public final class j1 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f17560o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k1 f17561p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.e f17562q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j1(k1 k1Var, B3.e eVar, int i5) {
        super(2);
        this.f17560o = i5;
        this.f17561p = k1Var;
        this.f17562q = eVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f17560o) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    AndroidCompositionLocals_androidKt.a(this.f17561p.f17566n, this.f17562q, c0372q, 0);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    k1 k1Var = this.f17561p;
                    Object tag = k1Var.f17566n.getTag(R.id.inspection_slot_table_set);
                    Set set = (tag instanceof Set) && (!(tag instanceof D3.a) || (tag instanceof D3.f)) ? (Set) tag : null;
                    C1842s c1842s = k1Var.f17566n;
                    if (set == null) {
                        Object parent = c1842s.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof D3.a) && !(tag2 instanceof D3.f))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        set.add(c0372q2.f5682c);
                        c0372q2.f5695p = true;
                        c0372q2.f5667B = true;
                        c0372q2.f5682c.d();
                        c0372q2.f5672G.d();
                        N.G0 g02 = c0372q2.H;
                        N.E0 e02 = g02.f5507a;
                        g02.f5511e = e02.f5497v;
                        g02.f5512f = e02.f5498w;
                    }
                    boolean i5 = c0372q2.i(k1Var);
                    Object N4 = c0372q2.N();
                    N.V v4 = C0364m.f5651a;
                    if (i5 || N4 == v4) {
                        N4 = new h1(k1Var, null);
                        c0372q2.h0(N4);
                    }
                    C0346d.e((B3.e) N4, c0372q2, c1842s);
                    boolean i6 = c0372q2.i(k1Var);
                    Object N5 = c0372q2.N();
                    if (i6 || N5 == v4) {
                        N5 = new i1(k1Var, null);
                        c0372q2.h0(N5);
                    }
                    C0346d.e((B3.e) N5, c0372q2, c1842s);
                    C0346d.a(Y.b.f7829a.a(set), V.f.b(-1193460702, new j1(k1Var, this.f17562q, 0), c0372q2), c0372q2, 56);
                }
                return o3.z.f13166a;
        }
    }
}
