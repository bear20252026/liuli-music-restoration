package L2;

import N.C0364m;
import N.C0372q;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* loaded from: classes.dex */
public abstract class E {

    /* renamed from: a, reason: collision with root package name */
    public static final long f4901a = J2.a.O(0, 0, 0, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final W2.e f4902b = new W2.e(W2.g.f7672c);

    public static final V2.i a(Object obj, C0372q c0372q) {
        c0372q.Y(1087186730);
        if (obj instanceof V2.i) {
            V2.i iVar = (V2.i) obj;
            c0372q.q(false);
            return iVar;
        }
        Context context = (Context) c0372q.l(AndroidCompositionLocals_androidKt.f8490b);
        c0372q.Y(-1245195153);
        boolean g5 = c0372q.g(context) | c0372q.g(obj);
        Object N4 = c0372q.N();
        if (g5 || N4 == C0364m.f5651a) {
            V2.h hVar = new V2.h(context);
            hVar.f7406c = obj;
            N4 = hVar.a();
            c0372q.h0(N4);
        }
        V2.i iVar2 = (V2.i) N4;
        c0372q.q(false);
        c0372q.q(false);
        return iVar2;
    }
}
