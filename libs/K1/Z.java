package K1;

import java.util.Arrays;
import java.util.Random;

/* loaded from: classes.dex */
public final class Z {

    /* renamed from: a, reason: collision with root package name */
    public final Random f4480a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f4481b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f4482c;

    public Z() {
        this(new Random());
    }

    public final Z a(int i5, int i6) {
        int[] iArr;
        Random random;
        int[] iArr2 = new int[i6];
        int[] iArr3 = new int[i6];
        int i7 = 0;
        while (true) {
            iArr = this.f4481b;
            random = this.f4480a;
            if (i7 >= i6) {
                break;
            }
            iArr2[i7] = random.nextInt(iArr.length + 1);
            int i8 = i7 + 1;
            int nextInt = random.nextInt(i8);
            iArr3[i7] = iArr3[nextInt];
            iArr3[nextInt] = i7 + i5;
            i7 = i8;
        }
        Arrays.sort(iArr2);
        int[] iArr4 = new int[iArr.length + i6];
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < iArr.length + i6; i11++) {
            if (i9 >= i6 || i10 != iArr2[i9]) {
                int i12 = i10 + 1;
                int i13 = iArr[i10];
                iArr4[i11] = i13;
                if (i13 >= i5) {
                    iArr4[i11] = i13 + i6;
                }
                i10 = i12;
            } else {
                iArr4[i11] = iArr3[i9];
                i9++;
            }
        }
        return new Z(iArr4, new Random(random.nextLong()));
    }

    public Z(int[] iArr, Random random) {
        this.f4481b = iArr;
        this.f4480a = random;
        this.f4482c = new int[iArr.length];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            this.f4482c[iArr[i5]] = i5;
        }
    }

    public Z(Random random) {
        this(new int[0], random);
    }
}
