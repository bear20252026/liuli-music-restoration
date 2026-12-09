package z2;

import f1.AbstractC0703a;

/* renamed from: z2.a1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1874a1 implements h1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17979n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ h1 f17980o;

    public /* synthetic */ C1874a1(h1 h1Var, int i5) {
        this.f17979n = i5;
        this.f17980o = h1Var;
    }

    @Override // z2.h1
    public final Object f(B0 b02, final C1912s0 c1912s0, final int i5) {
        switch (this.f17979n) {
            case 0:
                AbstractC0703a.p(b02);
                final int i6 = 0;
                i1.r1(null, c1912s0, i5, this.f17980o, new x1.e() { // from class: z2.b1
                    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
                    @Override // x1.e
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void b(java.lang.Object r15) {
                        /*
                            r14 = this;
                            int r0 = r2
                            z2.s0 r1 = r1
                            r2 = 1
                            r3 = -1
                            java.lang.String r4 = "MediaSessionStub"
                            int r5 = r3
                            switch(r5) {
                                case 0: goto L44;
                                default: goto Ld;
                            }
                        Ld:
                            g3.w r15 = (g3.w) r15
                            java.lang.Object r15 = r15.get()     // Catch: java.lang.InterruptedException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L1f
                            z2.z1 r15 = (z2.z1) r15     // Catch: java.lang.InterruptedException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L1f
                            java.lang.String r5 = "SessionResult must not be null"
                            x1.c.g(r15, r5)     // Catch: java.lang.InterruptedException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L1f
                            goto L40
                        L1b:
                            r15 = move-exception
                            goto L21
                        L1d:
                            r15 = move-exception
                            goto L21
                        L1f:
                            r15 = move-exception
                            goto L36
                        L21:
                            java.lang.String r2 = "Session operation failed"
                            x1.c.y(r4, r2, r15)
                            z2.z1 r2 = new z2.z1
                            java.lang.Throwable r15 = r15.getCause()
                            boolean r15 = r15 instanceof java.lang.UnsupportedOperationException
                            if (r15 == 0) goto L31
                            r3 = -6
                        L31:
                            r2.<init>(r3)
                            r15 = r2
                            goto L40
                        L36:
                            java.lang.String r3 = "Session operation cancelled"
                            x1.c.y(r4, r3, r15)
                            z2.z1 r15 = new z2.z1
                            r15.<init>(r2)
                        L40:
                            z2.i1.v1(r1, r0, r15)
                            return
                        L44:
                            java.lang.String r5 = "no error message provided"
                            g3.w r15 = (g3.w) r15
                            java.lang.Object r15 = r15.get()     // Catch: java.lang.InterruptedException -> L54 java.util.concurrent.ExecutionException -> L56 java.util.concurrent.CancellationException -> L58
                            z2.u r15 = (z2.C1915u) r15     // Catch: java.lang.InterruptedException -> L54 java.util.concurrent.ExecutionException -> L56 java.util.concurrent.CancellationException -> L58
                            java.lang.String r6 = "LibraryResult must not be null"
                            x1.c.g(r15, r6)     // Catch: java.lang.InterruptedException -> L54 java.util.concurrent.ExecutionException -> L56 java.util.concurrent.CancellationException -> L58
                            goto L95
                        L54:
                            r15 = move-exception
                            goto L5a
                        L56:
                            r15 = move-exception
                            goto L5a
                        L58:
                            r15 = move-exception
                            goto L78
                        L5a:
                            java.lang.String r2 = "Library operation failed"
                            x1.c.y(r4, r2, r15)
                            java.lang.String r15 = z2.C1915u.f18246g
                            z2.x1 r11 = new z2.x1
                            android.os.Bundle r15 = android.os.Bundle.EMPTY
                            r11.<init>(r5, r3, r15)
                            z2.u r15 = new z2.u
                            int r7 = r11.f18286a
                            long r8 = android.os.SystemClock.elapsedRealtime()
                            r12 = 0
                            r13 = 4
                            r10 = 0
                            r6 = r15
                            r6.<init>(r7, r8, r10, r11, r12, r13)
                            goto L95
                        L78:
                            java.lang.String r3 = "Library operation cancelled"
                            x1.c.y(r4, r3, r15)
                            java.lang.String r15 = z2.C1915u.f18246g
                            z2.x1 r11 = new z2.x1
                            android.os.Bundle r15 = android.os.Bundle.EMPTY
                            r11.<init>(r5, r2, r15)
                            z2.u r15 = new z2.u
                            int r7 = r11.f18286a
                            long r8 = android.os.SystemClock.elapsedRealtime()
                            r12 = 0
                            r13 = 4
                            r10 = 0
                            r6 = r15
                            r6.<init>(r7, r8, r10, r11, r12, r13)
                        L95:
                            z2.r0 r2 = r1.f18233d     // Catch: android.os.RemoteException -> L9e
                            x1.c.j(r2)     // Catch: android.os.RemoteException -> L9e
                            r2.d(r0, r15)     // Catch: android.os.RemoteException -> L9e
                            goto Lb0
                        L9e:
                            r15 = move-exception
                            java.lang.StringBuilder r0 = new java.lang.StringBuilder
                            java.lang.String r2 = "Failed to send result to browser "
                            r0.<init>(r2)
                            r0.append(r1)
                            java.lang.String r0 = r0.toString()
                            x1.c.y(r4, r0, r15)
                        Lb0:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: z2.C1877b1.b(java.lang.Object):void");
                    }
                });
                throw null;
            default:
                final int i7 = 1;
                return i1.r1(b02, c1912s0, i5, this.f17980o, new x1.e() { // from class: z2.b1
                    @Override // x1.e
                    public final void b(Object obj) {
                        /*  JADX ERROR: Method code generation error
                            java.lang.NullPointerException
                            	at jadx.core.codegen.RegionGen.declareVars(RegionGen.java:70)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                            */
                        /*
                            this = this;
                            int r0 = r2
                            z2.s0 r1 = r1
                            r2 = 1
                            r3 = -1
                            java.lang.String r4 = "MediaSessionStub"
                            int r5 = r3
                            switch(r5) {
                                case 0: goto L44;
                                default: goto Ld;
                            }
                        Ld:
                            g3.w r15 = (g3.w) r15
                            java.lang.Object r15 = r15.get()     // Catch: java.lang.InterruptedException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L1f
                            z2.z1 r15 = (z2.z1) r15     // Catch: java.lang.InterruptedException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L1f
                            java.lang.String r5 = "SessionResult must not be null"
                            x1.c.g(r15, r5)     // Catch: java.lang.InterruptedException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L1f
                            goto L40
                        L1b:
                            r15 = move-exception
                            goto L21
                        L1d:
                            r15 = move-exception
                            goto L21
                        L1f:
                            r15 = move-exception
                            goto L36
                        L21:
                            java.lang.String r2 = "Session operation failed"
                            x1.c.y(r4, r2, r15)
                            z2.z1 r2 = new z2.z1
                            java.lang.Throwable r15 = r15.getCause()
                            boolean r15 = r15 instanceof java.lang.UnsupportedOperationException
                            if (r15 == 0) goto L31
                            r3 = -6
                        L31:
                            r2.<init>(r3)
                            r15 = r2
                            goto L40
                        L36:
                            java.lang.String r3 = "Session operation cancelled"
                            x1.c.y(r4, r3, r15)
                            z2.z1 r15 = new z2.z1
                            r15.<init>(r2)
                        L40:
                            z2.i1.v1(r1, r0, r15)
                            return
                        L44:
                            java.lang.String r5 = "no error message provided"
                            g3.w r15 = (g3.w) r15
                            java.lang.Object r15 = r15.get()     // Catch: java.lang.InterruptedException -> L54 java.util.concurrent.ExecutionException -> L56 java.util.concurrent.CancellationException -> L58
                            z2.u r15 = (z2.C1915u) r15     // Catch: java.lang.InterruptedException -> L54 java.util.concurrent.ExecutionException -> L56 java.util.concurrent.CancellationException -> L58
                            java.lang.String r6 = "LibraryResult must not be null"
                            x1.c.g(r15, r6)     // Catch: java.lang.InterruptedException -> L54 java.util.concurrent.ExecutionException -> L56 java.util.concurrent.CancellationException -> L58
                            goto L95
                        L54:
                            r15 = move-exception
                            goto L5a
                        L56:
                            r15 = move-exception
                            goto L5a
                        L58:
                            r15 = move-exception
                            goto L78
                        L5a:
                            java.lang.String r2 = "Library operation failed"
                            x1.c.y(r4, r2, r15)
                            java.lang.String r15 = z2.C1915u.f18246g
                            z2.x1 r11 = new z2.x1
                            android.os.Bundle r15 = android.os.Bundle.EMPTY
                            r11.<init>(r5, r3, r15)
                            z2.u r15 = new z2.u
                            int r7 = r11.f18286a
                            long r8 = android.os.SystemClock.elapsedRealtime()
                            r12 = 0
                            r13 = 4
                            r10 = 0
                            r6 = r15
                            r6.<init>(r7, r8, r10, r11, r12, r13)
                            goto L95
                        L78:
                            java.lang.String r3 = "Library operation cancelled"
                            x1.c.y(r4, r3, r15)
                            java.lang.String r15 = z2.C1915u.f18246g
                            z2.x1 r11 = new z2.x1
                            android.os.Bundle r15 = android.os.Bundle.EMPTY
                            r11.<init>(r5, r2, r15)
                            z2.u r15 = new z2.u
                            int r7 = r11.f18286a
                            long r8 = android.os.SystemClock.elapsedRealtime()
                            r12 = 0
                            r13 = 4
                            r10 = 0
                            r6 = r15
                            r6.<init>(r7, r8, r10, r11, r12, r13)
                        L95:
                            z2.r0 r2 = r1.f18233d     // Catch: android.os.RemoteException -> L9e
                            x1.c.j(r2)     // Catch: android.os.RemoteException -> L9e
                            r2.d(r0, r15)     // Catch: android.os.RemoteException -> L9e
                            goto Lb0
                        L9e:
                            r15 = move-exception
                            java.lang.StringBuilder r0 = new java.lang.StringBuilder
                            java.lang.String r2 = "Failed to send result to browser "
                            r0.<init>(r2)
                            r0.append(r1)
                            java.lang.String r0 = r0.toString()
                            x1.c.y(r4, r0, r15)
                        Lb0:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: z2.C1877b1.b(java.lang.Object):void");
                    }
                });
        }
    }
}
