package D1;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class Q {

    /* renamed from: a, reason: collision with root package name */
    public int f1411a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1412b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1413c;

    /* renamed from: d, reason: collision with root package name */
    public int f1414d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1415e;

    public Q(int i5) {
        this.f1411a = i5;
        byte[] bArr = new byte[131];
        this.f1415e = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i5, int i6) {
        if (this.f1412b) {
            int i7 = i6 - i5;
            byte[] bArr2 = (byte[]) this.f1415e;
            int length = bArr2.length;
            int i8 = this.f1414d;
            if (length < i8 + i7) {
                this.f1415e = Arrays.copyOf(bArr2, (i8 + i7) * 2);
            }
            System.arraycopy(bArr, i5, (byte[]) this.f1415e, this.f1414d, i7);
            this.f1414d += i7;
        }
    }

    public boolean b(int i5) {
        if (!this.f1412b) {
            return false;
        }
        this.f1414d -= i5;
        this.f1412b = false;
        this.f1413c = true;
        return true;
    }

    public void c(int i5) {
        this.f1412b |= i5 > 0;
        this.f1411a += i5;
    }

    public void d() {
        this.f1412b = false;
        this.f1413c = false;
    }

    public void e(int i5) {
        x1.c.i(!this.f1412b);
        boolean z4 = i5 == this.f1411a;
        this.f1412b = z4;
        if (z4) {
            this.f1414d = 3;
            this.f1413c = false;
        }
    }

    public Q(n0 n0Var) {
        this.f1415e = n0Var;
    }
}
