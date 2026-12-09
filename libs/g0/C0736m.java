package g0;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import v.AbstractC1557c;

/* renamed from: g0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0736m {

    /* renamed from: a, reason: collision with root package name */
    public static final C0736m f9674a = new Object();

    public final BlendModeColorFilter a(long j5, int i5) {
        AbstractC0724a.k();
        return AbstractC0724a.f(L.G(j5), L.B(i5));
    }

    public final C0735l b(BlendModeColorFilter blendModeColorFilter) {
        int color;
        BlendMode mode;
        int ordinal;
        int i5;
        color = blendModeColorFilter.getColor();
        long c5 = L.c(color);
        mode = blendModeColorFilter.getMode();
        int[] iArr = AbstractC0725b.f9655a;
        ordinal = mode.ordinal();
        switch (iArr[ordinal]) {
            case 1:
                i5 = 0;
                break;
            case 2:
                i5 = 1;
                break;
            case 3:
                i5 = 2;
                break;
            case 4:
            default:
                i5 = 3;
                break;
            case AbstractC1557c.f15657f /* 5 */:
                i5 = 4;
                break;
            case AbstractC1557c.f15655d /* 6 */:
                i5 = 5;
                break;
            case 7:
                i5 = 6;
                break;
            case 8:
                i5 = 7;
                break;
            case AbstractC1557c.f15654c /* 9 */:
                i5 = 8;
                break;
            case AbstractC1557c.f15656e /* 10 */:
                i5 = 9;
                break;
            case 11:
                i5 = 10;
                break;
            case 12:
                i5 = 11;
                break;
            case 13:
                i5 = 12;
                break;
            case 14:
                i5 = 13;
                break;
            case 15:
                i5 = 14;
                break;
            case 16:
                i5 = 15;
                break;
            case 17:
                i5 = 16;
                break;
            case 18:
                i5 = 17;
                break;
            case 19:
                i5 = 18;
                break;
            case 20:
                i5 = 19;
                break;
            case 21:
                i5 = 20;
                break;
            case 22:
                i5 = 21;
                break;
            case 23:
                i5 = 22;
                break;
            case 24:
                i5 = 23;
                break;
            case 25:
                i5 = 24;
                break;
            case 26:
                i5 = 25;
                break;
            case 27:
                i5 = 26;
                break;
            case 28:
                i5 = 27;
                break;
            case 29:
                i5 = 28;
                break;
        }
        return new C0735l(c5, i5, blendModeColorFilter);
    }
}
