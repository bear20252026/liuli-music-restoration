package A2;

/* loaded from: classes.dex */
public final class N extends L {
    @Override // A2.L
    public final void U(float f5) {
        if (f5 == 0.0f) {
            throw new IllegalArgumentException("speed must not be zero");
        }
        this.f166m.setPlaybackSpeed(f5);
    }
}
