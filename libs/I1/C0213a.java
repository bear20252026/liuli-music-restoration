package I1;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.Message;

/* renamed from: I1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0213a implements MediaCodec.OnFrameRenderedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3105a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O1.k f3106b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f3107c;

    public /* synthetic */ C0213a(k kVar, O1.k kVar2, int i5) {
        this.f3105a = i5;
        this.f3107c = kVar;
        this.f3106b = kVar2;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j5, long j6) {
        switch (this.f3105a) {
            case 0:
                ((C0215c) this.f3107c).getClass();
                O1.k kVar = this.f3106b;
                kVar.getClass();
                if (x1.y.f16720a >= 30) {
                    kVar.a(j5);
                    return;
                } else {
                    Handler handler = kVar.f6233n;
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j5 >> 32), (int) j5));
                    return;
                }
            default:
                ((B2.C) this.f3107c).getClass();
                O1.k kVar2 = this.f3106b;
                kVar2.getClass();
                if (x1.y.f16720a >= 30) {
                    kVar2.a(j5);
                    return;
                } else {
                    Handler handler2 = kVar2.f6233n;
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j5 >> 32), (int) j5));
                    return;
                }
        }
    }
}
