package K3;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f4666a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile Charset f4667b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile Charset f4668c;

    static {
        Charset forName = Charset.forName("UTF-8");
        C3.l.e(forName, "forName(...)");
        f4666a = forName;
        C3.l.e(Charset.forName("UTF-16"), "forName(...)");
        C3.l.e(Charset.forName("UTF-16BE"), "forName(...)");
        C3.l.e(Charset.forName("UTF-16LE"), "forName(...)");
        C3.l.e(Charset.forName("US-ASCII"), "forName(...)");
        C3.l.e(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
