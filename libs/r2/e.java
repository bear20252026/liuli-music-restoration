package r2;

import B1.s;
import android.graphics.Color;
import e4.l;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f14096a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14097b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f14098c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f14099d;

    /* renamed from: e, reason: collision with root package name */
    public final float f14100e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14101f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f14102g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f14103h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f14104i;

    /* renamed from: j, reason: collision with root package name */
    public final int f14105j;

    public e(String str, int i5, Integer num, Integer num2, float f5, boolean z4, boolean z5, boolean z6, boolean z7, int i6) {
        this.f14096a = str;
        this.f14097b = i5;
        this.f14098c = num;
        this.f14099d = num2;
        this.f14100e = f5;
        this.f14101f = z4;
        this.f14102g = z5;
        this.f14103h = z6;
        this.f14104i = z7;
        this.f14105j = i6;
    }

    public static int a(String str) {
        boolean z4;
        try {
            int parseInt = Integer.parseInt(str.trim());
            switch (parseInt) {
                case 1:
                case 2:
                case 3:
                case 4:
                case AbstractC1557c.f15657f /* 5 */:
                case AbstractC1557c.f15655d /* 6 */:
                case 7:
                case 8:
                case AbstractC1557c.f15654c /* 9 */:
                    z4 = true;
                    break;
                default:
                    z4 = false;
                    break;
            }
            if (z4) {
                return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        s.r("Ignoring unknown alignment: ", str, "SsaStyle");
        return -1;
    }

    public static boolean b(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            return parseInt == 1 || parseInt == -1;
        } catch (NumberFormatException e5) {
            x1.c.y("SsaStyle", "Failed to parse boolean value: '" + str + "'", e5);
            return false;
        }
    }

    public static Integer c(String str) {
        try {
            long parseLong = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            x1.c.d(parseLong <= 4294967295L);
            return Integer.valueOf(Color.argb(l.r(((parseLong >> 24) & 255) ^ 255), l.r(parseLong & 255), l.r((parseLong >> 8) & 255), l.r((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e5) {
            x1.c.y("SsaStyle", "Failed to parse color expression: '" + str + "'", e5);
            return null;
        }
    }
}
