package B2;

import android.app.Activity;
import android.content.Context;
import java.util.Iterator;

@a0("activity")
/* renamed from: B2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0039c extends c0 {

    /* renamed from: c, reason: collision with root package name */
    public final Activity f572c;

    public C0039c(Context context) {
        Object obj;
        C3.l.f(context, "context");
        Iterator it = J3.m.v0(context, C0038b.f562p).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((Context) obj) instanceof Activity) {
                    break;
                }
            }
        }
        this.f572c = (Activity) obj;
    }

    @Override // B2.c0
    public final F a() {
        return new F(this);
    }

    @Override // B2.c0
    public final F c(F f5) {
        throw new IllegalStateException(("Destination " + ((C0037a) f5).f467t + " does not have an Intent set.").toString());
    }

    @Override // B2.c0
    public final boolean f() {
        Activity activity = this.f572c;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
