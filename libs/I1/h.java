package I1;

import B2.C0042f;
import B2.C0045i;
import D1.b0;
import android.content.Context;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import m1.InterfaceC1048i;
import m1.ThreadFactoryC1040a;
import u1.M;

/* loaded from: classes.dex */
public final class h implements j, InterfaceC1048i {

    /* renamed from: n, reason: collision with root package name */
    public final Context f3147n;

    public h(Context context, int i5) {
        switch (i5) {
            case 1:
                this.f3147n = context.getApplicationContext();
                return;
            default:
                this.f3147n = context;
                return;
        }
    }

    @Override // m1.InterfaceC1048i
    public void a(e4.l lVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC1040a("EmojiCompatInitializer", 0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new b0(this, lVar, threadPoolExecutor, 7));
    }

    @Override // I1.j
    public k w(i iVar) {
        Context context;
        int i5 = x1.y.f16720a;
        if (i5 < 23 || (i5 < 31 && ((context = this.f3147n) == null || i5 < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")))) {
            return new C0045i(7).w(iVar);
        }
        int e5 = M.e(iVar.f3150c.f15478n);
        x1.c.r("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + x1.y.y(e5));
        C0042f c0042f = new C0042f(e5);
        c0042f.f581o = true;
        return c0042f.w(iVar);
    }
}
