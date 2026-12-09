package z0;

import A2.C0032v;
import Z.n;
import android.view.DragEvent;
import android.view.View;
import androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1;
import c0.C0559c;
import c0.C0560d;
import c0.InterfaceC0557a;
import m.C0996a;
import m.C1001f;
import v.AbstractC1557c;
import y0.AbstractC1753f;
import z0.ViewOnDragListenerC1829l0;

/* renamed from: z0.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnDragListenerC1829l0 implements View.OnDragListener, InterfaceC0557a {

    /* renamed from: a, reason: collision with root package name */
    public final C0560d f17573a = new Z.n();

    /* renamed from: b, reason: collision with root package name */
    public final C1001f f17574b = new C1001f(0);

    /* renamed from: c, reason: collision with root package name */
    public final DragAndDropModifierOnDragListener$modifier$1 f17575c = new y0.Q() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return ViewOnDragListenerC1829l0.this.f17573a.hashCode();
        }

        @Override // y0.Q
        public final n j() {
            return ViewOnDragListenerC1829l0.this.f17573a;
        }

        @Override // y0.Q
        public final /* bridge */ /* synthetic */ void k(n nVar) {
        }
    };

    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, C3.s] */
    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        C0032v c0032v = new C0032v(dragEvent);
        int action = dragEvent.getAction();
        y0.n0 n0Var = y0.n0.f17185n;
        C0560d c0560d = this.f17573a;
        switch (action) {
            case 1:
                c0560d.getClass();
                ?? obj = new Object();
                C0559c c0559c = new C0559c(c0032v, c0560d, obj);
                if (c0559c.invoke(c0560d) == n0Var) {
                    AbstractC1753f.x(c0560d, c0559c);
                }
                boolean z4 = obj.f1297n;
                C1001f c1001f = this.f17574b;
                c1001f.getClass();
                C0996a c0996a = new C0996a(c1001f);
                while (c0996a.hasNext()) {
                    ((C0560d) c0996a.next()).T0(c0032v);
                }
                return z4;
            case 2:
                c0560d.S0(c0032v);
                return false;
            case 3:
                return c0560d.P0(c0032v);
            case 4:
                c0560d.getClass();
                B2.b0 b0Var = new B2.b0(18, c0032v);
                if (b0Var.invoke(c0560d) != n0Var) {
                    return false;
                }
                AbstractC1753f.x(c0560d, b0Var);
                return false;
            case AbstractC1557c.f15657f /* 5 */:
                c0560d.Q0(c0032v);
                return false;
            case AbstractC1557c.f15655d /* 6 */:
                c0560d.R0(c0032v);
                return false;
            default:
                return false;
        }
    }
}
