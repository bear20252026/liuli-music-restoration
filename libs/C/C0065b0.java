package C;

import android.view.KeyEvent;
import q0.C1357a;

/* renamed from: C.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0065b0 implements InterfaceC0063a0 {

    /* renamed from: n, reason: collision with root package name */
    public B3.c f847n;

    @Override // C.InterfaceC0063a0
    public int k(KeyEvent keyEvent) {
        q0.b bVar = new q0.b(keyEvent);
        B3.c cVar = this.f847n;
        if (!((Boolean) cVar.invoke(bVar)).booleanValue() || !keyEvent.isShiftPressed()) {
            if (((Boolean) cVar.invoke(new q0.b(keyEvent))).booleanValue()) {
                long B4 = q0.c.B(keyEvent);
                if (!(C1357a.a(B4, AbstractC0096r0.f992b) ? true : C1357a.a(B4, AbstractC0096r0.f1007q))) {
                    if (!C1357a.a(B4, AbstractC0096r0.f994d)) {
                        if (!C1357a.a(B4, AbstractC0096r0.f996f)) {
                            if (C1357a.a(B4, AbstractC0096r0.f991a)) {
                                return 26;
                            }
                            if (!C1357a.a(B4, AbstractC0096r0.f995e)) {
                                return C1357a.a(B4, AbstractC0096r0.f997g) ? 46 : 0;
                            }
                        }
                        return 19;
                    }
                    return 18;
                }
                return 17;
            }
            if (keyEvent.isCtrlPressed()) {
                return 0;
            }
            if (keyEvent.isShiftPressed()) {
                long o5 = e3.d.o(keyEvent.getKeyCode());
                if (C1357a.a(o5, AbstractC0096r0.f999i)) {
                    return 27;
                }
                if (C1357a.a(o5, AbstractC0096r0.f1000j)) {
                    return 28;
                }
                if (C1357a.a(o5, AbstractC0096r0.f1001k)) {
                    return 29;
                }
                if (C1357a.a(o5, AbstractC0096r0.f1002l)) {
                    return 30;
                }
                if (C1357a.a(o5, AbstractC0096r0.f1003m)) {
                    return 31;
                }
                if (C1357a.a(o5, AbstractC0096r0.f1004n)) {
                    return 32;
                }
                if (C1357a.a(o5, AbstractC0096r0.f1005o)) {
                    return 39;
                }
                if (C1357a.a(o5, AbstractC0096r0.f1006p)) {
                    return 40;
                }
                if (!C1357a.a(o5, AbstractC0096r0.f1007q)) {
                    return 0;
                }
            } else {
                long o6 = e3.d.o(keyEvent.getKeyCode());
                if (C1357a.a(o6, AbstractC0096r0.f999i)) {
                    return 1;
                }
                if (C1357a.a(o6, AbstractC0096r0.f1000j)) {
                    return 2;
                }
                if (C1357a.a(o6, AbstractC0096r0.f1001k)) {
                    return 11;
                }
                if (C1357a.a(o6, AbstractC0096r0.f1002l)) {
                    return 12;
                }
                if (C1357a.a(o6, AbstractC0096r0.f1003m)) {
                    return 13;
                }
                if (C1357a.a(o6, AbstractC0096r0.f1004n)) {
                    return 14;
                }
                if (C1357a.a(o6, AbstractC0096r0.f1005o)) {
                    return 7;
                }
                if (C1357a.a(o6, AbstractC0096r0.f1006p)) {
                    return 8;
                }
                if (C1357a.a(o6, AbstractC0096r0.f1008r)) {
                    return 44;
                }
                if (C1357a.a(o6, AbstractC0096r0.f1009s)) {
                    return 20;
                }
                if (C1357a.a(o6, AbstractC0096r0.f1010t)) {
                    return 21;
                }
                if (!C1357a.a(o6, AbstractC0096r0.f1011u)) {
                    if (!C1357a.a(o6, AbstractC0096r0.f1012v)) {
                        if (!C1357a.a(o6, AbstractC0096r0.f1013w)) {
                            return C1357a.a(o6, AbstractC0096r0.f1014x) ? 45 : 0;
                        }
                        return 17;
                    }
                    return 19;
                }
            }
            return 18;
        }
        if (!C1357a.a(e3.d.o(keyEvent.getKeyCode()), AbstractC0096r0.f997g)) {
            return 0;
        }
        return 47;
    }
}
