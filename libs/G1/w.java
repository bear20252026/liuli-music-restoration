package G1;

import java.util.UUID;

/* loaded from: classes.dex */
public final class w implements C1.b {

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f2768c;

    /* renamed from: a, reason: collision with root package name */
    public final UUID f2769a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f2770b;

    static {
        boolean z4;
        if ("Amazon".equals(x1.y.f16722c)) {
            String str = x1.y.f16723d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z4 = true;
                f2768c = z4;
            }
        }
        z4 = false;
        f2768c = z4;
    }

    public w(UUID uuid, byte[] bArr) {
        this.f2769a = uuid;
        this.f2770b = bArr;
    }
}
