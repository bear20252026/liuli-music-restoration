package A2;

import android.media.VolumeProvider;
import z2.o1;
import z2.p1;

/* loaded from: classes.dex */
public final class t0 extends VolumeProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p1 f308a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(p1 p1Var, int i5, int i6, int i7, String str) {
        super(i5, i6, i7, str);
        this.f308a = p1Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i5) {
        p1 p1Var = this.f308a;
        p1Var.getClass();
        x1.y.I(p1Var.f18211f, new o1(p1Var, i5, 1, 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i5) {
        p1 p1Var = this.f308a;
        p1Var.getClass();
        x1.y.I(p1Var.f18211f, new o1(p1Var, i5, 1, 0));
    }
}
