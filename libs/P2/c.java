package P2;

import M2.p;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import java.nio.ByteBuffer;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class c implements g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6419a;

    /* renamed from: b, reason: collision with root package name */
    public final V2.m f6420b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f6421c;

    public /* synthetic */ c(Object obj, V2.m mVar, int i5) {
        this.f6419a = i5;
        this.f6421c = obj;
        this.f6420b = mVar;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [r4.h, java.lang.Object, r4.j] */
    @Override // P2.g
    public final Object a(InterfaceC1488d interfaceC1488d) {
        V2.m mVar = this.f6420b;
        Object obj = this.f6421c;
        switch (this.f6419a) {
            case 0:
                return new d(new BitmapDrawable(mVar.f7468a.getResources(), (Bitmap) obj), false, M2.f.f5430o);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                try {
                    ?? obj2 = new Object();
                    obj2.write(byteBuffer);
                    byteBuffer.position(0);
                    Context context = mVar.f7468a;
                    return new m(new p(obj2, null), null, M2.f.f5430o);
                } catch (Throwable th) {
                    byteBuffer.position(0);
                    throw th;
                }
            default:
                Bitmap.Config[] configArr = Z2.e.f8010a;
                Drawable drawable = (Drawable) obj;
                boolean z4 = (drawable instanceof VectorDrawable) || (drawable instanceof I2.a);
                if (z4) {
                    drawable = new BitmapDrawable(mVar.f7468a.getResources(), q0.c.o(drawable, mVar.f7469b, mVar.f7471d, mVar.f7472e, mVar.f7473f));
                }
                return new d(drawable, z4, M2.f.f5430o);
        }
    }
}
