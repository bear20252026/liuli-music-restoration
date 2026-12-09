package c4;

/* loaded from: classes.dex */
public final class v extends u {
    @Override // c4.u
    public final boolean b() {
        char charAt;
        int x4 = x();
        String str = (String) this.f8987r;
        return (x4 >= str.length() || x4 == -1 || (charAt = str.charAt(x4)) == ',' || charAt == ':' || charAt == ']' || charAt == '}') ? false : true;
    }

    @Override // c4.u
    public final byte g() {
        int x4 = x();
        String str = (String) this.f8987r;
        if (x4 >= str.length() || x4 == -1) {
            return (byte) 10;
        }
        this.f8984o = x4 + 1;
        return m.e(str.charAt(x4));
    }

    @Override // c4.u
    public final void i(char c5) {
        int x4 = x();
        String str = (String) this.f8987r;
        if (x4 >= str.length() || x4 == -1) {
            this.f8984o = -1;
            A(c5);
            throw null;
        }
        char charAt = str.charAt(x4);
        this.f8984o = x4 + 1;
        if (charAt == c5) {
            return;
        }
        A(c5);
        throw null;
    }

    @Override // c4.u
    public final byte u() {
        int x4 = x();
        String str = (String) this.f8987r;
        if (x4 >= str.length() || x4 == -1) {
            return (byte) 10;
        }
        this.f8984o = x4;
        return m.e(str.charAt(x4));
    }

    @Override // c4.u
    public final int x() {
        int i5;
        int i6 = this.f8984o;
        if (i6 == -1) {
            return i6;
        }
        while (true) {
            String str = (String) this.f8987r;
            if (i6 >= str.length()) {
                break;
            }
            char charAt = str.charAt(i6);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                if (charAt != '/' || (i5 = i6 + 1) >= str.length()) {
                    break;
                }
                char charAt2 = str.charAt(i5);
                if (charAt2 == '*') {
                    int s02 = K3.o.s0(str, "*/", i6 + 2, false, 4);
                    if (s02 == -1) {
                        this.f8984o = str.length();
                        u.q(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6);
                        throw null;
                    }
                    i6 = s02 + 2;
                } else {
                    if (charAt2 != '/') {
                        break;
                    }
                    i6 = K3.o.r0(str, '\n', i6 + 2, false, 4);
                    if (i6 == -1) {
                        i6 = str.length();
                    }
                }
            }
            i6++;
        }
        this.f8984o = i6;
        return i6;
    }
}
