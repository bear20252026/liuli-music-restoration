package e4;

import f1.AbstractC0703a;
import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f9403j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f9404k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f9405l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: m, reason: collision with root package name */
    public static final Pattern f9406m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a, reason: collision with root package name */
    public final String f9407a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9408b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9409c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9410d;

    /* renamed from: e, reason: collision with root package name */
    public final String f9411e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f9412f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f9413g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f9414h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f9415i;

    public m(String str, String str2, long j5, String str3, String str4, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f9407a = str;
        this.f9408b = str2;
        this.f9409c = j5;
        this.f9410d = str3;
        this.f9411e = str4;
        this.f9412f = z4;
        this.f9413g = z5;
        this.f9414h = z6;
        this.f9415i = z7;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (C3.l.a(mVar.f9407a, this.f9407a) && C3.l.a(mVar.f9408b, this.f9408b) && mVar.f9409c == this.f9409c && C3.l.a(mVar.f9410d, this.f9410d) && C3.l.a(mVar.f9411e, this.f9411e) && mVar.f9412f == this.f9412f && mVar.f9413g == this.f9413g && mVar.f9414h == this.f9414h && mVar.f9415i == this.f9415i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f9415i) + AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.d(B1.s.a(B1.s.a(AbstractC0703a.b(B1.s.a(B1.s.a(527, 31, this.f9407a), 31, this.f9408b), 31, this.f9409c), 31, this.f9410d), 31, this.f9411e), 31, this.f9412f), 31, this.f9413g), 31, this.f9414h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9407a);
        sb.append('=');
        sb.append(this.f9408b);
        if (this.f9414h) {
            long j5 = this.f9409c;
            if (j5 == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                String format = ((DateFormat) j4.c.f10525a.get()).format(new Date(j5));
                C3.l.e(format, "STANDARD_DATE_FORMAT.get().format(this)");
                sb.append(format);
            }
        }
        if (!this.f9415i) {
            sb.append("; domain=");
            sb.append(this.f9410d);
        }
        sb.append("; path=");
        sb.append(this.f9411e);
        if (this.f9412f) {
            sb.append("; secure");
        }
        if (this.f9413g) {
            sb.append("; httponly");
        }
        String sb2 = sb.toString();
        C3.l.e(sb2, "toString()");
        return sb2;
    }
}
