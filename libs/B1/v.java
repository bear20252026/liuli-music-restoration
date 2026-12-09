package B1;

import java.io.File;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class v extends i {

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f430t = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* renamed from: u, reason: collision with root package name */
    public static final Pattern f431u = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* renamed from: v, reason: collision with root package name */
    public static final Pattern f432v = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00cf, code lost:
    
        if (r16.renameTo(r1) == false) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a2  */
    /* JADX WARN: Type inference failed for: r0v8, types: [B1.i, B1.v] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static B1.v b(java.io.File r16, long r17, long r19, B0.b r21) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B1.v.b(java.io.File, long, long, B0.b):B1.v");
    }

    public static File c(File file, int i5, long j5, long j6) {
        StringBuilder sb = new StringBuilder();
        sb.append(i5);
        sb.append(".");
        sb.append(j5);
        sb.append(".");
        return new File(file, s.f(j6, ".v3.exo", sb));
    }
}
