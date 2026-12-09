package A2;

import android.os.Messenger;
import java.util.ArrayList;

/* renamed from: A2.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0027p {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f268a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public r f269b;

    /* renamed from: c, reason: collision with root package name */
    public Messenger f270c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C f271d;

    public AbstractC0027p(C c5) {
        this.f271d = c5;
    }

    public k0 a() {
        C0026o c0026o = this.f271d.f144s;
        if (c0026o != null) {
            return c0026o.f264d;
        }
        throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
    }
}
