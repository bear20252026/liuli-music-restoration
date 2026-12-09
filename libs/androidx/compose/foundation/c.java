package androidx.compose.foundation;

import Z.n;
import Z.o;
import u.l;
import y0.Q;
import z0.AbstractC1798K;

/* loaded from: classes.dex */
public abstract class c {
    static {
        int i5 = AbstractC1798K.f17380b;
        new Q() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            public final boolean equals(Object obj) {
                return this == obj;
            }

            public final int hashCode() {
                return System.identityHashCode(this);
            }

            @Override // y0.Q
            public final n j() {
                return new n();
            }

            @Override // y0.Q
            public final /* bridge */ /* synthetic */ void k(n nVar) {
            }
        };
    }

    public static final o a(o oVar, boolean z4, l lVar) {
        return oVar.i(z4 ? new FocusableElement(lVar) : Z.l.f7932b);
    }
}
