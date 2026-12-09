package d;

import android.content.res.Resources;
import android.view.View;
import com.liuli.music.R;

/* renamed from: d.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0627E extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final C0627E f9064p = new C0627E(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C0627E f9065q = new C0627E(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final C0627E f9066r = new C0627E(1, 2);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f9067o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0627E(int i5, int i6) {
        super(i5);
        this.f9067o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f9067o) {
            case 0:
                Resources resources = (Resources) obj;
                C3.l.f(resources, "resources");
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case 1:
                View view = (View) obj;
                C3.l.f(view, "it");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                C3.l.f(view2, "it");
                Object tag = view2.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                if (tag instanceof InterfaceC0626D) {
                    return (InterfaceC0626D) tag;
                }
                return null;
        }
    }
}
