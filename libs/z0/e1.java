package z0;

import Q3.InterfaceC0445f;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class e1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public P3.c f17519n;

    /* renamed from: o, reason: collision with root package name */
    public int f17520o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f17521p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ ContentResolver f17522q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Uri f17523r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ f1 f17524s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ P3.k f17525t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Context f17526u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(ContentResolver contentResolver, Uri uri, f1 f1Var, P3.g gVar, Context context, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f17522q = contentResolver;
        this.f17523r = uri;
        this.f17524s = f1Var;
        this.f17525t = gVar;
        this.f17526u = context;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        e1 e1Var = new e1(this.f17522q, this.f17523r, this.f17524s, (P3.g) this.f17525t, this.f17526u, interfaceC1488d);
        e1Var.f17521p = obj;
        return e1Var;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e1) create((InterfaceC0445f) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:9:0x0042, B:14:0x0052, B:16:0x005a, B:25:0x002b, B:27:0x003c), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007a -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            t3.a r0 = t3.a.f14864n
            int r1 = r10.f17520o
            r2 = 2
            r3 = 1
            z0.f1 r4 = r10.f17524s
            android.content.ContentResolver r5 = r10.f17522q
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1d
            P3.c r1 = r10.f17519n
            java.lang.Object r6 = r10.f17521p
            Q3.f r6 = (Q3.InterfaceC0445f) r6
            e3.d.a0(r11)     // Catch: java.lang.Throwable -> L1b
        L19:
            r11 = r6
            goto L42
        L1b:
            r11 = move-exception
            goto L83
        L1d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L25:
            P3.c r1 = r10.f17519n
            java.lang.Object r6 = r10.f17521p
            Q3.f r6 = (Q3.InterfaceC0445f) r6
            e3.d.a0(r11)     // Catch: java.lang.Throwable -> L1b
            goto L52
        L2f:
            e3.d.a0(r11)
            java.lang.Object r11 = r10.f17521p
            Q3.f r11 = (Q3.InterfaceC0445f) r11
            android.net.Uri r1 = r10.f17523r
            r6 = 0
            r5.registerContentObserver(r1, r6, r4)
            P3.k r1 = r10.f17525t     // Catch: java.lang.Throwable -> L1b
            P3.c r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1b
        L42:
            r10.f17521p = r11     // Catch: java.lang.Throwable -> L1b
            r10.f17519n = r1     // Catch: java.lang.Throwable -> L1b
            r10.f17520o = r3     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r6 = r1.b(r10)     // Catch: java.lang.Throwable -> L1b
            if (r6 != r0) goto L4f
            return r0
        L4f:
            r9 = r6
            r6 = r11
            r11 = r9
        L52:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1b
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1b
            if (r11 == 0) goto L7d
            r1.c()     // Catch: java.lang.Throwable -> L1b
            android.content.Context r11 = r10.f17526u     // Catch: java.lang.Throwable -> L1b
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1b
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1b
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1b
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1b
            r10.f17521p = r6     // Catch: java.lang.Throwable -> L1b
            r10.f17519n = r1     // Catch: java.lang.Throwable -> L1b
            r10.f17520o = r2     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r11 = r6.g(r7, r10)     // Catch: java.lang.Throwable -> L1b
            if (r11 != r0) goto L19
            return r0
        L7d:
            r5.unregisterContentObserver(r4)
            o3.z r11 = o3.z.f13166a
            return r11
        L83:
            r5.unregisterContentObserver(r4)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.e1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
