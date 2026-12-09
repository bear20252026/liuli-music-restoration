package F2;

import C3.l;
import C3.m;
import android.view.View;
import com.liuli.music.R;

/* loaded from: classes.dex */
public final class g extends m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final g f2492p = new g(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final g f2493q = new g(1, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2494o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i5, int i6) {
        super(i5);
        this.f2494o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f2494o) {
            case 0:
                View view = (View) obj;
                l.f(view, "view");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                l.f(view2, "view");
                Object tag = view2.getTag(R.id.view_tree_saved_state_registry_owner);
                if (tag instanceof f) {
                    return (f) tag;
                }
                return null;
        }
    }
}
