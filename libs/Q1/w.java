package Q1;

import e2.C0679e;
import e2.C0686l;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import u1.L;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f6654c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a, reason: collision with root package name */
    public int f6655a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f6656b = -1;

    public final boolean a(String str) {
        Matcher matcher = f6654c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String group = matcher.group(1);
            int i5 = x1.y.f16720a;
            int parseInt = Integer.parseInt(group, 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.f6655a = parseInt;
            this.f6656b = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final void b(L l5) {
        int i5 = 0;
        while (true) {
            u1.K[] kArr = l5.f15072n;
            if (i5 >= kArr.length) {
                return;
            }
            u1.K k5 = kArr[i5];
            if (k5 instanceof C0679e) {
                C0679e c0679e = (C0679e) k5;
                if ("iTunSMPB".equals(c0679e.f9262p) && a(c0679e.f9263q)) {
                    return;
                }
            } else if (k5 instanceof C0686l) {
                C0686l c0686l = (C0686l) k5;
                if ("com.apple.iTunes".equals(c0686l.f9276o) && "iTunSMPB".equals(c0686l.f9277p) && a(c0686l.f9278q)) {
                    return;
                }
            } else {
                continue;
            }
            i5++;
        }
    }
}
