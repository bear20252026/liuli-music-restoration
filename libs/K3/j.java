package K3;

import java.util.List;
import java.util.regex.Matcher;

/* loaded from: classes.dex */
public final class j implements h {

    /* renamed from: a, reason: collision with root package name */
    public final Matcher f4690a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f4691b;

    /* renamed from: c, reason: collision with root package name */
    public i f4692c;

    public j(Matcher matcher, CharSequence charSequence) {
        C3.l.f(charSequence, "input");
        this.f4690a = matcher;
        this.f4691b = charSequence;
    }

    public final List a() {
        if (this.f4692c == null) {
            this.f4692c = new i(this);
        }
        i iVar = this.f4692c;
        C3.l.c(iVar);
        return iVar;
    }

    public final H3.d b() {
        Matcher matcher = this.f4690a;
        return m4.d.S(matcher.start(), matcher.end());
    }

    public final j c() {
        Matcher matcher = this.f4690a;
        int end = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f4691b;
        if (end > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        C3.l.e(matcher2, "matcher(...)");
        return m4.l.f(matcher2, end, charSequence);
    }
}
