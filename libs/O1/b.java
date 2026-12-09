package O1;

import u1.p0;
import u1.q0;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final q0 f6188a;

    public b(a aVar) {
        this.f6188a = aVar;
    }

    public final void a() {
        try {
            ((b) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(q0.class).newInstance(this.f6188a)).a();
        } catch (Exception e5) {
            int i5 = p0.f15420n;
            if (!(e5 instanceof p0)) {
                throw new Exception(e5);
            }
        }
    }
}
