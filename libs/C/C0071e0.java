package C;

import android.view.KeyEvent;
import q0.C1357a;

/* renamed from: C.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0071e0 implements InterfaceC0063a0 {
    @Override // C.InterfaceC0063a0
    public final int k(KeyEvent keyEvent) {
        int i5 = 0;
        if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
            long o5 = e3.d.o(keyEvent.getKeyCode());
            if (C1357a.a(o5, AbstractC0096r0.f999i)) {
                i5 = 41;
            } else if (C1357a.a(o5, AbstractC0096r0.f1000j)) {
                i5 = 42;
            } else if (C1357a.a(o5, AbstractC0096r0.f1001k)) {
                i5 = 33;
            } else if (C1357a.a(o5, AbstractC0096r0.f1002l)) {
                i5 = 34;
            }
        } else if (keyEvent.isAltPressed()) {
            long o6 = e3.d.o(keyEvent.getKeyCode());
            if (C1357a.a(o6, AbstractC0096r0.f999i)) {
                i5 = 9;
            } else if (C1357a.a(o6, AbstractC0096r0.f1000j)) {
                i5 = 10;
            } else if (C1357a.a(o6, AbstractC0096r0.f1001k)) {
                i5 = 15;
            } else if (C1357a.a(o6, AbstractC0096r0.f1002l)) {
                i5 = 16;
            }
        }
        return i5 == 0 ? AbstractC0069d0.f854a.k(keyEvent) : i5;
    }
}
