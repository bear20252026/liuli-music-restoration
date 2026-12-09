package u1;

import java.io.IOException;

/* loaded from: classes.dex */
public class N extends IOException {

    /* renamed from: n, reason: collision with root package name */
    public final boolean f15076n;

    /* renamed from: o, reason: collision with root package name */
    public final int f15077o;

    public N(String str, RuntimeException runtimeException, boolean z4, int i5) {
        super(str, runtimeException);
        this.f15076n = z4;
        this.f15077o = i5;
    }

    public static N a(RuntimeException runtimeException, String str) {
        return new N(str, runtimeException, true, 1);
    }

    public static N b(String str) {
        return new N(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return super.getMessage() + "{contentIsMalformed=" + this.f15076n + ", dataType=" + this.f15077o + "}";
    }
}
