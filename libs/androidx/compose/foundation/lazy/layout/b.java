package androidx.compose.foundation.lazy.layout;

import B2.C0056u;
import B3.e;
import B3.f;
import C.C0090o;
import C2.l;
import C3.m;
import N.C0364m;
import N.C0372q;
import N.G;
import N.InterfaceC0341a0;
import N.U0;
import N.V;
import Z.o;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Arrays;
import java.util.LinkedHashMap;
import o3.z;
import w0.AbstractC1629X;
import w0.a0;
import x.AbstractC1688I;
import x.AbstractC1698T;
import x.C1687H;
import x.C1723x;
import x.RunnableC1700a;

/* loaded from: classes.dex */
public final class b extends m implements f {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1687H f8378o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ o f8379p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ e f8380q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ U0 f8381r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(C1687H c1687h, o oVar, e eVar, InterfaceC0341a0 interfaceC0341a0) {
        super(3);
        this.f8378o = c1687h;
        this.f8379p = oVar;
        this.f8380q = eVar;
        this.f8381r = interfaceC0341a0;
    }

    /* JADX WARN: Type inference failed for: r2v25, types: [w0.d0, java.lang.Object, j3.D] */
    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        o i5;
        W.c cVar = (W.c) obj;
        C0372q c0372q = (C0372q) obj2;
        ((Number) obj3).intValue();
        Object N4 = c0372q.N();
        V v4 = C0364m.f5651a;
        if (N4 == v4) {
            N4 = new C1723x(cVar, new C0090o((InterfaceC0341a0) this.f8381r, 8));
            c0372q.h0(N4);
        }
        C1723x c1723x = (C1723x) N4;
        Object N5 = c0372q.N();
        if (N5 == v4) {
            ?? obj4 = new Object();
            obj4.f10393n = c1723x;
            obj4.f10394o = new LinkedHashMap();
            N5 = new a0(obj4);
            c0372q.h0(N5);
        }
        a0 a0Var = (a0) N5;
        C1687H c1687h = this.f8378o;
        if (c1687h != null) {
            c0372q.X(205264983);
            Object obj5 = c1687h.f16537a;
            if (obj5 == null) {
                c0372q.X(6622915);
                obj5 = AbstractC1698T.f16573a;
                if (obj5 != null) {
                    c0372q.X(1213893039);
                    c0372q.q(false);
                } else {
                    c0372q.X(1213931944);
                    View view = (View) c0372q.l(AndroidCompositionLocals_androidKt.f8494f);
                    boolean g5 = c0372q.g(view);
                    Object N6 = c0372q.N();
                    if (g5 || N6 == v4) {
                        N6 = new RunnableC1700a(view);
                        c0372q.h0(N6);
                    }
                    obj5 = (RunnableC1700a) N6;
                    c0372q.q(false);
                }
            } else {
                c0372q.X(6621830);
            }
            c0372q.q(false);
            Object obj6 = obj5;
            Object[] objArr = {c1687h, c1723x, a0Var, obj6};
            boolean g6 = c0372q.g(c1687h) | c0372q.i(c1723x) | c0372q.i(a0Var) | c0372q.i(obj6);
            Object N7 = c0372q.N();
            if (g6 || N7 == v4) {
                C0056u c0056u = new C0056u(c1687h, c1723x, a0Var, obj6, 5);
                c0372q.h0(c0056u);
                N7 = c0056u;
            }
            B3.c cVar2 = (B3.c) N7;
            boolean z4 = false;
            for (Object obj7 : Arrays.copyOf(objArr, 4)) {
                z4 |= c0372q.g(obj7);
            }
            Object N8 = c0372q.N();
            if (z4 || N8 == v4) {
                c0372q.h0(new G(cVar2));
            }
            c0372q.q(false);
        } else {
            c0372q.X(205858881);
            c0372q.q(false);
        }
        int i6 = AbstractC1688I.f16542b;
        o oVar = this.f8379p;
        if (c1687h != null && (i5 = oVar.i(new TraversablePrefetchStateModifierElement(c1687h))) != null) {
            oVar = i5;
        }
        boolean g7 = c0372q.g(c1723x);
        e eVar = this.f8380q;
        boolean g8 = g7 | c0372q.g(eVar);
        Object N9 = c0372q.N();
        if (g8 || N9 == v4) {
            N9 = new l(c1723x, 13, eVar);
            c0372q.h0(N9);
        }
        AbstractC1629X.c(a0Var, oVar, (e) N9, c0372q, 8);
        return z.f13166a;
    }
}
