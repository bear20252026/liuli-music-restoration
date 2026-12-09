package b3;

import m4.l;

/* renamed from: b3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0542a implements InterfaceC0547f {
    public int a(CharSequence charSequence, int i5) {
        int length = charSequence.length();
        l.n(i5, length);
        while (i5 < length) {
            if (b(charSequence.charAt(i5))) {
                return i5;
            }
            i5++;
        }
        return -1;
    }

    @Override // b3.InterfaceC0547f
    public final boolean apply(Object obj) {
        return b(((Character) obj).charValue());
    }

    public abstract boolean b(char c5);
}
