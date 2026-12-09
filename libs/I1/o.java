package I1;

/* loaded from: classes.dex */
public abstract class o {
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007c, code lost:
    
        r6 = ((I1.n) r4.get(r5)).f3157d.getVideoCapabilities().getSupportedPerformancePoints();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0094, code lost:
    
        A2.M.h();
        r4 = A2.M.b();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a0, code lost:
    
        if (r5 >= r6.size()) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a2, code lost:
    
        r2 = A2.M.d(r6.get(r5)).covers(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ae, code lost:
    
        if (r2 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b1, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b5, code lost:
    
        if (r7 != 1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b4, code lost:
    
        r7 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c3 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(android.media.MediaCodecInfo.VideoCapabilities r3, int r4, int r5, double r6) {
        /*
            java.util.List r3 = A2.M.g(r3)
            r0 = 0
            if (r3 == 0) goto Lc5
            boolean r1 = r3.isEmpty()
            if (r1 == 0) goto Lf
            goto Lc5
        Lf:
            A2.M.h()
            int r6 = (int) r6
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r4 = A2.M.c(r4, r5, r6)
            r5 = r0
        L18:
            int r6 = r3.size()
            r7 = 2
            r1 = 1
            if (r5 >= r6) goto L33
            java.lang.Object r6 = r3.get(r5)
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r6 = A2.M.d(r6)
            boolean r6 = A2.M.y(r6, r4)
            if (r6 == 0) goto L30
            r3 = r7
            goto L34
        L30:
            int r5 = r5 + 1
            goto L18
        L33:
            r3 = r1
        L34:
            if (r3 != r1) goto Lc4
            java.lang.Boolean r4 = m4.l.f12698l
            if (r4 != 0) goto Lc4
            int r4 = x1.y.f16720a
            r5 = 35
            if (r4 < r5) goto L43
        L40:
            r1 = r0
            goto Lbb
        L43:
            u1.p r4 = new u1.p     // Catch: I1.y -> Lbb
            r4.<init>()     // Catch: I1.y -> Lbb
            java.lang.String r5 = "video/avc"
            java.lang.String r5 = u1.M.i(r5)     // Catch: I1.y -> Lbb
            r4.f15406m = r5     // Catch: I1.y -> Lbb
            u1.q r5 = new u1.q     // Catch: I1.y -> Lbb
            r5.<init>(r4)     // Catch: I1.y -> Lbb
            java.lang.String r4 = r5.f15478n     // Catch: I1.y -> Lbb
            if (r4 == 0) goto Lbb
            I1.v r4 = I1.v.f3234o     // Catch: I1.y -> Lbb
            c3.f0 r4 = I1.C.g(r4, r5, r0, r0)     // Catch: I1.y -> Lbb
            r5 = r0
        L60:
            int r6 = r4.f8861q     // Catch: I1.y -> Lbb
            if (r5 >= r6) goto Lbb
            java.lang.Object r6 = r4.get(r5)     // Catch: I1.y -> Lbb
            I1.n r6 = (I1.n) r6     // Catch: I1.y -> Lbb
            android.media.MediaCodecInfo$CodecCapabilities r6 = r6.f3157d     // Catch: I1.y -> Lbb
            if (r6 == 0) goto Lb8
            java.lang.Object r6 = r4.get(r5)     // Catch: I1.y -> Lbb
            I1.n r6 = (I1.n) r6     // Catch: I1.y -> Lbb
            android.media.MediaCodecInfo$CodecCapabilities r6 = r6.f3157d     // Catch: I1.y -> Lbb
            android.media.MediaCodecInfo$VideoCapabilities r6 = r6.getVideoCapabilities()     // Catch: I1.y -> Lbb
            if (r6 == 0) goto Lb8
            java.lang.Object r6 = r4.get(r5)     // Catch: I1.y -> Lbb
            I1.n r6 = (I1.n) r6     // Catch: I1.y -> Lbb
            android.media.MediaCodecInfo$CodecCapabilities r6 = r6.f3157d     // Catch: I1.y -> Lbb
            android.media.MediaCodecInfo$VideoCapabilities r6 = r6.getVideoCapabilities()     // Catch: I1.y -> Lbb
            java.util.List r6 = A2.M.g(r6)     // Catch: I1.y -> Lbb
            if (r6 == 0) goto Lb8
            boolean r2 = r6.isEmpty()     // Catch: I1.y -> Lbb
            if (r2 != 0) goto Lb8
            A2.M.h()     // Catch: I1.y -> Lbb
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r4 = A2.M.b()     // Catch: I1.y -> Lbb
            r5 = r0
        L9c:
            int r2 = r6.size()     // Catch: I1.y -> Lbb
            if (r5 >= r2) goto Lb4
            java.lang.Object r2 = r6.get(r5)     // Catch: I1.y -> Lbb
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r2 = A2.M.d(r2)     // Catch: I1.y -> Lbb
            boolean r2 = A2.M.y(r2, r4)     // Catch: I1.y -> Lbb
            if (r2 == 0) goto Lb1
            goto Lb5
        Lb1:
            int r5 = r5 + 1
            goto L9c
        Lb4:
            r7 = r1
        Lb5:
            if (r7 != r1) goto L40
            goto Lbb
        Lb8:
            int r5 = r5 + 1
            goto L60
        Lbb:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            m4.l.f12698l = r4
            if (r1 == 0) goto Lc4
            return r0
        Lc4:
            return r3
        Lc5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.o.a(android.media.MediaCodecInfo$VideoCapabilities, int, int, double):int");
    }
}
