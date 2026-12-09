package v2;

import b3.AbstractC0545d;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import u1.N;
import x1.r;
import x1.y;

/* renamed from: v2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1590i {
    static {
        Pattern.compile("^NOTE([ \t].*)?$");
    }

    public static float a(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long b(String str) {
        int i5 = y.f16720a;
        String[] split = str.split("\\.", 2);
        long j5 = 0;
        for (String str2 : split[0].split(":", -1)) {
            j5 = (j5 * 60) + Long.parseLong(str2);
        }
        long j6 = j5 * 1000;
        if (split.length == 2) {
            j6 += Long.parseLong(split[1]);
        }
        return j6 * 1000;
    }

    public static void c(r rVar) {
        int i5 = rVar.f16707b;
        Charset charset = AbstractC0545d.f8670c;
        String h5 = rVar.h(charset);
        if (h5 == null || !h5.startsWith("WEBVTT")) {
            rVar.G(i5);
            throw N.a(null, "Expected WEBVTT. Got " + rVar.h(charset));
        }
    }
}
