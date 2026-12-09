package G3;

import C3.l;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* loaded from: classes.dex */
public final class a extends F3.a {
    @Override // F3.e
    public final int d(int i5) {
        return ThreadLocalRandom.current().nextInt(0, i5);
    }

    @Override // F3.e
    public final long f() {
        return ThreadLocalRandom.current().nextLong(1000000000L, 9999999999L);
    }

    @Override // F3.a
    public final Random g() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        l.e(current, "current(...)");
        return current;
    }
}
