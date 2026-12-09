package c4;

import A2.C0032v;
import B2.C0042f;
import B2.e0;
import G.C0182k;
import Q1.A;
import Q1.K;
import android.app.NotificationManager;
import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.liuli.music.R;
import u1.C1528o;
import w2.C1666E;
import w2.C1668G;
import w2.InterfaceC1662A;

/* loaded from: classes.dex */
public class u implements InterfaceC1662A {

    /* renamed from: n */
    public final /* synthetic */ int f8983n;

    /* renamed from: o */
    public int f8984o;

    /* renamed from: p */
    public final Object f8985p;

    /* renamed from: q */
    public Object f8986q;

    /* renamed from: r */
    public final Object f8987r;

    /* renamed from: s */
    public Object f8988s;

    public u(String str) {
        this.f8983n = 0;
        C3.l.f(str, "source");
        C0182k c0182k = new C0182k(7, (byte) 0);
        c0182k.f2631p = new Object[8];
        int[] iArr = new int[8];
        for (int i5 = 0; i5 < 8; i5++) {
            iArr[i5] = -1;
        }
        c0182k.f2632q = iArr;
        c0182k.f2630o = -1;
        this.f8985p = c0182k;
        this.f8988s = new StringBuilder();
        this.f8987r = str;
    }

    public static /* synthetic */ void q(u uVar, String str, int i5, String str2, int i6) {
        if ((i6 & 2) != 0) {
            i5 = uVar.f8984o;
        }
        if ((i6 & 4) != 0) {
            str2 = "";
        }
        uVar.p(str, i5, str2);
        throw null;
    }

    public void A(char c5) {
        int i5 = this.f8984o;
        if (i5 > 0 && c5 == '\"') {
            try {
                this.f8984o = i5 - 1;
                String l5 = l();
                this.f8984o = i5;
                if (C3.l.a(l5, "null")) {
                    p("Expected string literal but 'null' literal was found", this.f8984o - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.f8984o = i5;
                throw th;
            }
        }
        r(m.e(c5), true);
        throw null;
    }

    public int a(CharSequence charSequence, int i5) {
        int i6 = i5 + 4;
        if (i6 < charSequence.length()) {
            ((StringBuilder) this.f8988s).append((char) (s(charSequence, i5 + 3) + (s(charSequence, i5) << 12) + (s(charSequence, i5 + 1) << 8) + (s(charSequence, i5 + 2) << 4)));
            return i6;
        }
        this.f8984o = i5;
        if (i6 < charSequence.length()) {
            return a(charSequence, this.f8984o);
        }
        q(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public boolean b() {
        int i5 = this.f8984o;
        if (i5 == -1) {
            return false;
        }
        while (true) {
            String str = (String) this.f8987r;
            if (i5 >= str.length()) {
                this.f8984o = i5;
                return false;
            }
            char charAt = str.charAt(i5);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f8984o = i5;
                return (charAt == ',' || charAt == ':' || charAt == ']' || charAt == '}') ? false : true;
            }
            i5++;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:108:0x0202. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:109:0x0205. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d0  */
    /* JADX WARN: Type inference failed for: r0v18, types: [w2.B] */
    /* JADX WARN: Type inference failed for: r0v25, types: [w2.B] */
    @Override // w2.InterfaceC1662A
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(x1.r r32) {
        /*
            Method dump skipped, instructions count: 974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c4.u.c(x1.r):void");
    }

    @Override // w2.InterfaceC1662A
    public void d(x1.w wVar, Q1.q qVar, C1668G c1668g) {
    }

    public void e(int i5, String str) {
        String str2 = (String) this.f8987r;
        if (str2.length() - i5 < str.length()) {
            q(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i6 = 0; i6 < length; i6++) {
            if (str.charAt(i6) != (str2.charAt(i5 + i6) | ' ')) {
                q(this, "Expected valid boolean literal prefix, but had '" + l() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.f8984o = str.length() + i5;
    }

    public String f() {
        i('\"');
        int i5 = this.f8984o;
        String str = (String) this.f8987r;
        int r02 = K3.o.r0(str, '\"', i5, false, 4);
        if (r02 == -1) {
            l();
            r((byte) 1, false);
            throw null;
        }
        int i6 = i5;
        while (i6 < r02) {
            if (str.charAt(i6) == '\\') {
                int i7 = this.f8984o;
                char charAt = str.charAt(i6);
                boolean z4 = false;
                while (charAt != '\"') {
                    if (charAt == '\\') {
                        ((StringBuilder) this.f8988s).append((CharSequence) str, i7, i6);
                        int w4 = w(i6 + 1);
                        if (w4 == -1) {
                            q(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                            throw null;
                        }
                        int i8 = w4 + 1;
                        char charAt2 = str.charAt(w4);
                        if (charAt2 == 'u') {
                            i8 = a(str, i8);
                        } else {
                            char c5 = charAt2 < 'u' ? d.f8937a[charAt2] : (char) 0;
                            if (c5 == 0) {
                                q(this, "Invalid escaped char '" + charAt2 + '\'', 0, null, 6);
                                throw null;
                            }
                            ((StringBuilder) this.f8988s).append(c5);
                        }
                        i7 = w(i8);
                        if (i7 == -1) {
                            q(this, "Unexpected EOF", i7, null, 4);
                            throw null;
                        }
                    } else {
                        i6++;
                        if (i6 >= str.length()) {
                            ((StringBuilder) this.f8988s).append((CharSequence) str, i7, i6);
                            i7 = w(i6);
                            if (i7 == -1) {
                                q(this, "Unexpected EOF", i7, null, 4);
                                throw null;
                            }
                        } else {
                            continue;
                            charAt = str.charAt(i6);
                        }
                    }
                    i6 = i7;
                    z4 = true;
                    charAt = str.charAt(i6);
                }
                String obj = !z4 ? str.subSequence(i7, i6).toString() : o(i7, i6);
                this.f8984o = i6 + 1;
                return obj;
            }
            i6++;
        }
        this.f8984o = r02 + 1;
        String substring = str.substring(i5, r02);
        C3.l.e(substring, "substring(...)");
        return substring;
    }

    public byte g() {
        String str;
        int i5 = this.f8984o;
        while (true) {
            str = (String) this.f8987r;
            if (i5 == -1 || i5 >= str.length()) {
                break;
            }
            int i6 = i5 + 1;
            char charAt = str.charAt(i5);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f8984o = i6;
                return m.e(charAt);
            }
            i5 = i6;
        }
        this.f8984o = str.length();
        return (byte) 10;
    }

    public byte h(byte b5) {
        byte g5 = g();
        if (g5 == b5) {
            return g5;
        }
        r(b5, true);
        throw null;
    }

    public void i(char c5) {
        int i5 = this.f8984o;
        if (i5 == -1) {
            A(c5);
            throw null;
        }
        while (true) {
            String str = (String) this.f8987r;
            if (i5 >= str.length()) {
                this.f8984o = -1;
                A(c5);
                throw null;
            }
            int i6 = i5 + 1;
            char charAt = str.charAt(i5);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f8984o = i6;
                if (charAt == c5) {
                    return;
                }
                A(c5);
                throw null;
            }
            i5 = i6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f9, code lost:
    
        q(r19, "Unexpected symbol '" + r5 + "' in numeric literal", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0112, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0119, code lost:
    
        if (r12 == r1) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011b, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x011e, code lost:
    
        if (r1 == r12) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0120, code lost:
    
        if (r14 == false) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0124, code lost:
    
        if (r1 == (r12 - 1)) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x012c, code lost:
    
        if (r3 == false) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x012e, code lost:
    
        if (r2 == false) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0138, code lost:
    
        if (r18.charAt(r12) != '\"') goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013a, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013d, code lost:
    
        q(r19, "Expected closing quotation mark", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0145, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0146, code lost:
    
        q(r19, r17, 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x014e, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x014f, code lost:
    
        r19.f8984o = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0151, code lost:
    
        if (r13 == false) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0153, code lost:
    
        r1 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0156, code lost:
    
        if (r16 != false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0158, code lost:
    
        r3 = java.lang.Math.pow(10.0d, -r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0169, code lost:
    
        r1 = r1 * r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x016e, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0174, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x017c, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x017e, code lost:
    
        r8 = (long) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0180, code lost:
    
        q(r19, "Can't convert " + r1 + " to Long", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0199, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x019a, code lost:
    
        q(r19, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01a0, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0162, code lost:
    
        if (r16 != true) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0164, code lost:
    
        r3 = java.lang.Math.pow(10.0d, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a6, code lost:
    
        throw new java.lang.RuntimeException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a7, code lost:
    
        if (r14 == false) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ae, code lost:
    
        if (r8 == Long.MIN_VALUE) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b1, code lost:
    
        return -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01b2, code lost:
    
        q(r19, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01b8, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01b9, code lost:
    
        q(r19, "Expected numeric literal", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01be, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x011d, code lost:
    
        r2 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long j() {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c4.u.j():long");
    }

    public String k() {
        String str = (String) this.f8986q;
        if (str == null) {
            return f();
        }
        C3.l.c(str);
        this.f8986q = null;
        return str;
    }

    public String l() {
        String str = (String) this.f8986q;
        if (str != null) {
            C3.l.c(str);
            this.f8986q = null;
            return str;
        }
        int x4 = x();
        String str2 = (String) this.f8987r;
        if (x4 >= str2.length() || x4 == -1) {
            q(this, "EOF", x4, null, 4);
            throw null;
        }
        byte e5 = m.e(str2.charAt(x4));
        if (e5 == 1) {
            return k();
        }
        if (e5 != 0) {
            q(this, "Expected beginning of the string, but got " + str2.charAt(x4), 0, null, 6);
            throw null;
        }
        boolean z4 = false;
        while (m.e(str2.charAt(x4)) == 0) {
            x4++;
            if (x4 >= str2.length()) {
                ((StringBuilder) this.f8988s).append((CharSequence) str2, this.f8984o, x4);
                int w4 = w(x4);
                if (w4 == -1) {
                    this.f8984o = x4;
                    return o(0, 0);
                }
                x4 = w4;
                z4 = true;
            }
        }
        String obj = !z4 ? str2.subSequence(this.f8984o, x4).toString() : o(this.f8984o, x4);
        this.f8984o = x4;
        return obj;
    }

    public String m() {
        String l5 = l();
        if (C3.l.a(l5, "null")) {
            if (((String) this.f8987r).charAt(this.f8984o - 1) != '\"') {
                q(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
                throw null;
            }
        }
        return l5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x01d3, code lost:
    
        if (r4 != 8) goto L227;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public I1.A n(z2.C1916u0 r21, c3.AbstractC0582K r22, I1.A r23, D1.D r24) {
        /*
            Method dump skipped, instructions count: 795
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c4.u.n(z2.u0, c3.K, I1.A, D1.D):I1.A");
    }

    public String o(int i5, int i6) {
        ((StringBuilder) this.f8988s).append((CharSequence) this.f8987r, i5, i6);
        StringBuilder sb = (StringBuilder) this.f8988s;
        String sb2 = sb.toString();
        C3.l.e(sb2, "toString(...)");
        sb.setLength(0);
        return sb2;
    }

    public void p(String str, int i5, String str2) {
        C3.l.f(str, "message");
        C3.l.f(str2, "hint");
        throw m.b(str + " at path: " + ((C0182k) this.f8985p).m() + (str2.length() == 0 ? "" : "\n".concat(str2)), (String) this.f8987r, i5);
    }

    public void r(byte b5, boolean z4) {
        String n5 = m.n(b5);
        int i5 = z4 ? this.f8984o - 1 : this.f8984o;
        int i6 = this.f8984o;
        String str = (String) this.f8987r;
        q(this, "Expected " + n5 + ", but had '" + ((i6 == str.length() || i5 < 0) ? "EOF" : String.valueOf(str.charAt(i5))) + "' instead", i5, null, 4);
        throw null;
    }

    public int s(CharSequence charSequence, int i5) {
        char charAt = charSequence.charAt(i5);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        q(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public String t(String str, boolean z4) {
        C3.l.f(str, "keyToMatch");
        int i5 = this.f8984o;
        try {
            if (g() != 6) {
                return null;
            }
            if (!C3.l.a(v(z4), str)) {
                return null;
            }
            this.f8986q = null;
            if (g() != 5) {
                return null;
            }
            return v(z4);
        } finally {
            this.f8984o = i5;
            this.f8986q = null;
        }
    }

    public String toString() {
        switch (this.f8983n) {
            case 0:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append(this.f8987r);
                sb.append("', currentPosition=");
                return B1.s.j(sb, this.f8984o, ')');
            default:
                return super.toString();
        }
    }

    public byte u() {
        int i5 = this.f8984o;
        while (true) {
            int w4 = w(i5);
            if (w4 == -1) {
                this.f8984o = w4;
                return (byte) 10;
            }
            char charAt = ((String) this.f8987r).charAt(w4);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                this.f8984o = w4;
                return m.e(charAt);
            }
            i5 = w4 + 1;
        }
    }

    public String v(boolean z4) {
        String k5;
        byte u4 = u();
        if (z4) {
            if (u4 != 1 && u4 != 0) {
                return null;
            }
            k5 = l();
        } else {
            if (u4 != 1) {
                return null;
            }
            k5 = k();
        }
        this.f8986q = k5;
        return k5;
    }

    public int w(int i5) {
        if (i5 < ((String) this.f8987r).length()) {
            return i5;
        }
        return -1;
    }

    public int x() {
        char charAt;
        int i5 = this.f8984o;
        if (i5 == -1) {
            return i5;
        }
        while (true) {
            String str = (String) this.f8987r;
            if (i5 >= str.length() || !((charAt = str.charAt(i5)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
                break;
            }
            i5++;
        }
        this.f8984o = i5;
        return i5;
    }

    public boolean y() {
        int x4 = x();
        String str = (String) this.f8987r;
        if (x4 >= str.length() || x4 == -1 || str.charAt(x4) != ',') {
            return false;
        }
        this.f8984o++;
        return true;
    }

    public boolean z(boolean z4) {
        int w4 = w(x());
        String str = (String) this.f8987r;
        int length = str.length() - w4;
        if (length < 4 || w4 == -1) {
            return false;
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if ("null".charAt(i5) != str.charAt(w4 + i5)) {
                return false;
            }
        }
        if (length > 4 && m.e(str.charAt(w4 + 4)) == 0) {
            return false;
        }
        if (!z4) {
            return true;
        }
        this.f8984o = w4 + 4;
        return true;
    }

    public u(A a5, C0032v c0032v, byte[] bArr, e0[] e0VarArr, int i5) {
        this.f8983n = 1;
        this.f8985p = a5;
        this.f8986q = c0032v;
        this.f8987r = bArr;
        this.f8988s = e0VarArr;
        this.f8984o = i5;
    }

    public u(C0042f c0042f) {
        this.f8983n = 3;
        Context context = (Context) c0042f.f582p;
        this.f8985p = context;
        this.f8986q = (C1528o) c0042f.f583q;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        x1.c.j(notificationManager);
        this.f8987r = notificationManager;
        this.f8984o = R.drawable.media3_notification_small_icon;
    }

    public u(C1666E c1666e, int i5) {
        this.f8983n = 2;
        this.f8988s = c1666e;
        this.f8985p = new K(new byte[5], 5);
        this.f8986q = new SparseArray();
        this.f8987r = new SparseIntArray();
        this.f8984o = i5;
    }
}
