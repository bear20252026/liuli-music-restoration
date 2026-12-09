package androidx.lifecycle;

import android.view.View;
import com.liuli.music.R;

/* loaded from: classes.dex */
public final class W extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final W f8560p = new W(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final W f8561q = new W(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final W f8562r = new W(1, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final W f8563s = new W(1, 3);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f8564o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W(int i5, int i6) {
        super(i5);
        this.f8564o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f8564o) {
            case 0:
                View view = (View) obj;
                C3.l.f(view, "currentView");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 1:
                View view2 = (View) obj;
                C3.l.f(view2, "viewParent");
                Object tag = view2.getTag(R.id.view_tree_lifecycle_owner);
                if (tag instanceof InterfaceC0524t) {
                    return (InterfaceC0524t) tag;
                }
                return null;
            case 2:
                View view3 = (View) obj;
                C3.l.f(view3, "view");
                Object parent2 = view3.getParent();
                if (parent2 instanceof View) {
                    return (View) parent2;
                }
                return null;
            default:
                View view4 = (View) obj;
                C3.l.f(view4, "view");
                Object tag2 = view4.getTag(R.id.view_tree_view_model_store_owner);
                if (tag2 instanceof V) {
                    return (V) tag2;
                }
                return null;
        }
    }
}
