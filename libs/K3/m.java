package K3;

import f1.AbstractC0703a;
import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class m implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final Pattern f4697n;

    public m(String str) {
        Pattern compile = Pattern.compile(str);
        C3.l.e(compile, "compile(...)");
        this.f4697n = compile;
    }

    public static J3.j c(m mVar, CharSequence charSequence) {
        mVar.getClass();
        C3.l.f(charSequence, "input");
        if (charSequence.length() >= 0) {
            return new J3.j(new k(mVar, charSequence, 0), l.f4696v);
        }
        StringBuilder j5 = AbstractC0703a.j("Start index out of bounds: ", 0, ", input length: ");
        j5.append(charSequence.length());
        throw new IndexOutOfBoundsException(j5.toString());
    }

    public final boolean a(CharSequence charSequence) {
        C3.l.f(charSequence, "input");
        return this.f4697n.matcher(charSequence).find();
    }

    public final j b(CharSequence charSequence, int i5) {
        C3.l.f(charSequence, "input");
        Matcher matcher = this.f4697n.matcher(charSequence);
        C3.l.e(matcher, "matcher(...)");
        return m4.l.f(matcher, i5, charSequence);
    }

    public final String d(String str, B3.c cVar) {
        C3.l.f(str, "input");
        int i5 = 0;
        j b5 = b(str, 0);
        if (b5 == null) {
            return str.toString();
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append((CharSequence) str, i5, b5.b().f3024n);
            sb.append((CharSequence) cVar.invoke(b5));
            i5 = b5.b().f3025o + 1;
            b5 = b5.c();
            if (i5 >= length) {
                break;
            }
        } while (b5 != null);
        if (i5 < length) {
            sb.append((CharSequence) str, i5, length);
        }
        String sb2 = sb.toString();
        C3.l.e(sb2, "toString(...)");
        return sb2;
    }

    public final String toString() {
        String pattern = this.f4697n.toString();
        C3.l.e(pattern, "toString(...)");
        return pattern;
    }
}
