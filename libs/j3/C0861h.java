package j3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import v1.C1581b;

/* renamed from: j3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0861h extends v1.e {

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f10426i;

    /* renamed from: j, reason: collision with root package name */
    public volatile float[] f10427j;

    /* renamed from: k, reason: collision with root package name */
    public volatile float f10428k;

    /* renamed from: l, reason: collision with root package name */
    public volatile boolean f10429l;

    /* renamed from: m, reason: collision with root package name */
    public double[] f10430m;

    /* renamed from: n, reason: collision with root package name */
    public boolean[] f10431n;

    /* renamed from: o, reason: collision with root package name */
    public double[] f10432o;

    /* renamed from: p, reason: collision with root package name */
    public int f10433p;

    /* renamed from: q, reason: collision with root package name */
    public double f10434q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f10435r;

    @Override // v1.d
    public final void f(ByteBuffer byteBuffer) {
        boolean z4;
        double d5;
        int i5;
        double d6;
        double d7;
        double d8;
        double d9;
        double d10;
        double d11;
        int remaining = byteBuffer.remaining();
        if (remaining == 0) {
            return;
        }
        int i6 = 2;
        boolean z5 = true;
        int i7 = 0;
        if (this.f10429l) {
            this.f10429l = false;
            double d12 = this.f15733b.f15728a;
            Double valueOf = Double.valueOf(d12);
            if (d12 <= 0.0d) {
                valueOf = null;
            }
            double doubleValue = valueOf != null ? valueOf.doubleValue() : 44100.0d;
            float[] fArr = this.f10427j;
            if (this.f10426i) {
                for (float f5 : fArr) {
                    if (Math.abs(f5) > 0.05f) {
                        z4 = true;
                        break;
                    }
                }
            }
            z4 = false;
            this.f10435r = z4;
            this.f10434q = Math.pow(10.0d, this.f10428k / 20.0d);
            int i8 = 0;
            for (int i9 = 10; i8 < i9; i9 = 10) {
                double d13 = fArr[i8];
                double d14 = AbstractC0865l.f10449a[i8];
                if (Math.abs(d13) < 0.05d || d14 >= doubleValue / 2.2d) {
                    d5 = doubleValue;
                    i5 = 0;
                    this.f10431n[i8] = false;
                } else {
                    this.f10431n[i8] = z5;
                    if (i8 == 0) {
                        d14 = 40.0d;
                    }
                    if (i8 == 9) {
                        d14 = doubleValue / 2.5d;
                        if (12000.0d <= d14) {
                            d14 = 12000.0d;
                        }
                    }
                    double pow = Math.pow(10.0d, d13 / 40.0d);
                    double d15 = (d14 * 6.283185307179586d) / doubleValue;
                    double cos = Math.cos(d15);
                    double sin = Math.sin(d15);
                    if (i8 == 0) {
                        d5 = doubleValue;
                        double d16 = i6;
                        double sqrt = Math.sqrt(pow) * d16 * Math.sqrt(2.0d) * (sin / d16);
                        double d17 = 1;
                        double d18 = pow + d17;
                        double d19 = pow - d17;
                        double d20 = d19 * cos;
                        double d21 = d18 - d20;
                        double d22 = (d21 + sqrt) * pow;
                        double d23 = cos * d18;
                        double d24 = d16 * pow * (d19 - d23);
                        double d25 = d18 + d20;
                        double d26 = d25 + sqrt;
                        double d27 = d19 + d23;
                        d6 = pow * (d21 - sqrt);
                        d7 = d25 - sqrt;
                        d8 = d26;
                        d9 = d22;
                        d10 = d27 * (-2);
                        d11 = d24;
                    } else if (i8 != 9) {
                        d5 = doubleValue;
                        double d28 = sin / (i6 * 1.2d);
                        double d29 = 1;
                        double d30 = d28 * pow;
                        d9 = d29 + d30;
                        d11 = (-2) * cos;
                        d6 = d29 - d30;
                        double d31 = d28 / pow;
                        d8 = d29 + d31;
                        d7 = d29 - d31;
                        d10 = d11;
                    } else {
                        d5 = doubleValue;
                        double d32 = i6;
                        double sqrt2 = Math.sqrt(pow) * d32 * Math.sqrt(2.0d) * (sin / d32);
                        double d33 = 1;
                        double d34 = pow + d33;
                        double d35 = pow - d33;
                        double d36 = d35 * cos;
                        double d37 = d34 + d36;
                        double d38 = (d37 + sqrt2) * pow;
                        double d39 = cos * d34;
                        d11 = (-2) * pow * (d35 + d39);
                        double d40 = pow * (d37 - sqrt2);
                        double d41 = d34 - d36;
                        double d42 = d41 + sqrt2;
                        d10 = (d35 - d39) * d32;
                        d7 = d41 - sqrt2;
                        d6 = d40;
                        d8 = d42;
                        d9 = d38;
                    }
                    int i10 = i8 * 5;
                    double[] dArr = this.f10430m;
                    dArr[i10] = d9 / d8;
                    dArr[i10 + 1] = d11 / d8;
                    dArr[i10 + 2] = d6 / d8;
                    dArr[i10 + 3] = d10 / d8;
                    dArr[i10 + 4] = d7 / d8;
                    i5 = 0;
                }
                i8++;
                i7 = i5;
                doubleValue = d5;
                i6 = 2;
                z5 = true;
            }
        }
        int i11 = i7;
        ByteBuffer l5 = l(remaining);
        C3.l.e(l5, "replaceOutputBuffer(...)");
        if (!this.f10435r) {
            l5.put(byteBuffer);
            l5.flip();
            return;
        }
        byteBuffer.order(ByteOrder.nativeOrder());
        int i12 = this.f10433p;
        double d43 = this.f10434q;
        loop2: while (true) {
            int i13 = i11;
            while (byteBuffer.remaining() >= 2) {
                double d44 = (byteBuffer.getShort() / 32768.0d) * d43;
                for (int i14 = i11; i14 < 10; i14++) {
                    if (this.f10431n[i14]) {
                        int i15 = i14 * 5;
                        int i16 = ((i14 * i12) + i13) * 4;
                        double[] dArr2 = this.f10430m;
                        double d45 = dArr2[i15] * d44;
                        double d46 = dArr2[i15 + 1];
                        double[] dArr3 = this.f10432o;
                        double d47 = dArr3[i16];
                        int i17 = i16 + 1;
                        int i18 = i16 + 2;
                        double d48 = ((dArr2[i15 + 2] * dArr3[i17]) + ((d46 * d47) + d45)) - (dArr2[i15 + 3] * dArr3[i18]);
                        double d49 = dArr2[i15 + 4];
                        int i19 = i16 + 3;
                        double d50 = d48 - (d49 * dArr3[i19]);
                        dArr3[i17] = d47;
                        dArr3[i16] = d44;
                        dArr3[i19] = dArr3[i18];
                        dArr3[i18] = d50;
                        d44 = d50;
                    }
                }
                double abs = Math.abs(d44);
                if (abs > 0.9d) {
                    d44 = (d44 > 0.0d ? 1 : -1) * ((Math.tanh((abs - 0.9d) / 0.1d) * 0.1d) + 0.9d);
                }
                l5.putShort((short) m4.d.q((int) (d44 * 32767.0d), -32768, 32767));
                i13++;
                if (i13 == i12) {
                    break;
                }
            }
        }
        if (byteBuffer.hasRemaining()) {
            byteBuffer.position(byteBuffer.limit());
        }
        l5.flip();
    }

    @Override // v1.e
    public final C1581b h(C1581b c1581b) {
        if (c1581b.f15730c != 2) {
            C1581b c1581b2 = C1581b.f15727e;
            C3.l.e(c1581b2, "NOT_SET");
            return c1581b2;
        }
        int i5 = c1581b.f15729b;
        this.f10433p = i5;
        this.f10432o = new double[i5 * 40];
        this.f10429l = true;
        return c1581b;
    }

    @Override // v1.e
    public final void i() {
        double[] dArr = this.f10432o;
        int length = dArr.length;
        C3.l.f(dArr, "<this>");
        Arrays.fill(dArr, 0, length, 0.0d);
    }

    @Override // v1.e
    public final void k() {
        this.f10432o = new double[0];
        this.f10429l = true;
    }
}
