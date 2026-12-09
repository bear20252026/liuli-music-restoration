package F1;

import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class W {

    /* renamed from: a, reason: collision with root package name */
    public static final W f2379a = new Object();

    public static int a(int i5) {
        if (i5 == 20) {
            return 63750;
        }
        if (i5 == 30) {
            return 2250000;
        }
        switch (i5) {
            case AbstractC1557c.f15657f /* 5 */:
                return 80000;
            case AbstractC1557c.f15655d /* 6 */:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case AbstractC1557c.f15654c /* 9 */:
                return 40000;
            case AbstractC1557c.f15656e /* 10 */:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i5) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }
}
