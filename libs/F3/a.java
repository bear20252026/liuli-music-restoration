package F3;

import java.util.Random;

/* loaded from: classes.dex */
public abstract class a extends e {
    @Override // F3.e
    public final int a(int i5) {
        return ((-i5) >> 31) & (g().nextInt() >>> (32 - i5));
    }

    @Override // F3.e
    public final int b() {
        return g().nextInt();
    }

    @Override // F3.e
    public final int c(int i5) {
        return g().nextInt(i5);
    }

    @Override // F3.e
    public final long e() {
        return g().nextLong();
    }

    public abstract Random g();
}
